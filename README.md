# JavaCICDLab

用运费计算器验证 Assignment 多 Agent 的 GitHub PR 审查。JDK 21 和 PowerShell 7 即可运行。

```powershell
./build.ps1
java -jar build/shipping.jar 9899
java -jar build/shipping.jar 9900
```

参数是以分为单位的订单金额。满 99 元免标准运费，否则收取 8 元。上面两次分别输出 8.00 和 0.00。加上 `--express` 参数后加收 12 元，例如 `java -jar build/shipping.jar 9900 --express` 输出 12.00。

## 工作流

- `Java CI and delivery` 在推送和 PR 时编译、测试、运行 JAR 并保留产物 7 天。推送 `v*` 标签会从通过验证的产物创建私有 Release。
- `Assignment Agents` 在仓库所有者对 main 创建或更新同仓库 PR 时触发。使用基准分支的工作流、私有 Release `reviewer-de9a801` 和固定 SHA-256。只向模型提交变更的 Java 文件及其差异。审查任务不检出或执行 PR 代码。
- Actions 变量 `REVIEW_MODEL` 指定模型，Secret `DEEPSEEK_API_KEY` 提供凭据。请勿将密钥写入仓库。
- 为便于演示，实验仓库将阻断阈值设为 MEDIUM。检查 PR 的 Files changed、Review 总结以及提交上的 `java-review` 状态。阻断会使审查任务变红。若需强制禁止合并，还须在 GitHub 分支规则中将该状态设为必需检查。
- 继续向同一 PR 推送修复会自动复审。每次只以最新提交的状态为准，历史行评可用于对比。

## 查看审查结果

打开 Actions → Assignment Agents，选择对应的运行，在 Summary 中查看是否阻断、具体原因和修复建议。点击文件行号可打开被审提交的代码。Annotations 提供优先级最高的前 10 条代码标注，PR 页面保留行评。

在运行页的 Artifacts 下载 java-review-pr 开头的压缩包，内含 review.md 与 review.json，保留 7 天。门禁阻断后也会上传。若审查服务未生成报告，摘要会提示应检查的步骤。
