#Requires -Version 7.0
$ErrorActionPreference = 'Stop'
Push-Location $PSScriptRoot
try {
    $classes = Join-Path 'build' ([guid]::NewGuid().ToString())
    $main = Join-Path $classes 'main'
    $test = Join-Path $classes 'test'
    New-Item -ItemType Directory -Path $main, $test | Out-Null
    $sources = (Get-ChildItem src/main/java -Recurse -Filter *.java).FullName
    $tests = (Get-ChildItem src/test/java -Recurse -Filter *.java).FullName
    javac --release 21 -encoding UTF-8 -d $main $sources
    if ($LASTEXITCODE) { throw 'Compilation failed' }
    javac --release 21 -encoding UTF-8 -cp $main -d $test $tests
    if ($LASTEXITCODE) { throw 'Test compilation failed' }
    java -ea -cp "$main$([IO.Path]::PathSeparator)$test" lab.ShippingTest
    if ($LASTEXITCODE) { throw 'Tests failed' }
    jar --create --file build/shipping.jar --main-class lab.ShippingCli -C $main .
    if ($LASTEXITCODE) { throw 'Packaging failed' }
    $output = java -jar build/shipping.jar 9899
    if ($LASTEXITCODE -or $output -ne 'Shipping (CNY): 8.00') { throw 'JAR smoke test failed' }
    Write-Output $output
} finally {
    Pop-Location
}
