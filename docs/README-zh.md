# AgentScope Java 文档 · Mintlify

本目录包含 AgentScope Java 网站的完整 Mintlify 源文件，包括 v1 和 v2 的中英文文档、
落地页、SDK 指南、Service、集成、博客文章和社区页面。预览或发布文档不需要 Java/Maven。

## 本地开发

使用 Node.js 22 LTS，并在 `docs/` 目录下运行以下命令：

```bash
npm ci
npm run dev
```

打开 <http://localhost:3000>。请将 `package-lock.json` 纳入版本控制，确保本地开发和 CI
使用相同版本的 CLI 和解析器。目前锁定的 CLI 是 `mint`，而不是旧的 `mintlify` npm 包。

提交文档变更前，请运行：

```bash
npm test
npm run validate
npm run broken-links
```

`npm run check` 会检查所有 v1/v2 页面是否都能通过导航访问、每个页面是否都有标题、
本地图片、链接和锚点是否存在，以及重定向目标是否有效。
`npm run validate` 还会执行 Mintlify 的严格构建验证。GitHub Actions 工作流会在涉及文档的
PR 以及向 `main` 或 `Mintlify` 分支推送时执行这些检查。

## 更新 Service 截图

Agent 和任务管理指南（包括资源页面）共用 `imgs/service/` 下的截图。这些截图来自当前的
React 控制台，使用模拟 API 数据生成；其中的名称、任务结果、通道状态和凭据元数据均为
示例，不代表真实部署或端到端执行结果。请在各页面的图片说明中保留这一区分。

安装 Node.js 22 后，从仓库根目录执行：

```bash
cd agentscope-service/frontend
npm ci
npx playwright install chromium
npm run docs:screenshots
```

脚本会在 `127.0.0.1:5188` 启动 Vite，创建全新的 Chromium 浏览器上下文，以 1440 像素宽度
为 12 个页面截取 13 张图片（高度根据页面不同为 960 或 1120 像素），随后停止两个进程。
请确保端口 5188 可用。
脚本会拦截后端 API 调用并返回固定的文档测试数据，因此不需要 PostgreSQL、Java 服务、
模型凭据或已有的控制台登录状态，也不会读写正在运行的 Service 数据库。截图中的文字保留
当前控制台的英文控件标签；中英文文档共用这些图片，并分别提供翻译后的说明和替代文本。

截图步骤和就绪状态断言位于 `agentscope-service/frontend/scripts/docs/capture.mjs`；
示例 API 响应位于同目录下的 `fixtures.mjs`。UI 或 API 发生变化时，请同步更新这些文件。
出现非预期的 API 调用、页面异常或可见的警告提示时，截图流程会失败。图片先保存到临时目录，
只有全部截图成功后才会复制到文档目录。提交前，请逐张检查图片是否仍处于加载状态、是否有
内容被裁切，以及文字是否清晰可读；绝不能用包含真实凭据或私有工作内容的截图替换它们。
Playwright/Chromium 和平台字体的更新可能导致渲染结果发生像素级变化。

截图完成后，运行上述文档检查，并在 `docs/` 目录下执行 `npm run dev`，检查中英文指南。
请将 PNG 文件与对应指南、脚本的变更一起提交；不要提交浏览器跟踪记录或缓存。

## 文档编写

### Service 内容与场景规范

Service 的主要使用流程为：**自托管部署 → 第一个 Managed Agent → 能力配置 →
通过 Session API 集成应用 → 协作与运维**。Managed Agent 使用 AgentScope HarnessAgent 内核。
请分别说明整个平台的自托管部署、self_hosted 工具 Worker 和 Hosted Runtime Host，避免混淆。
已有部署可以跳过安装步骤。保留 External/Hosted 的独立接入流程，并将它们作为协作扩展来介绍。

统一使用 Session、Turn 和 Events 作为 Agent、Team 和 Workflow 的应用执行模型。
入门部分保留三个页面：概览、部署和第一个 Managed Agent。核心概念在概览中说明。
应用凭据归属于 Application，并明确授权可访问的目标资源。不要重新引入独立的 Endpoint
发布流程。请用连贯的段落解释含义、原因和下一步操作，不要仅罗列简短的功能或名词。
每项用户任务对应一篇指南：工具权限放在工具指南中，Skills 放在 Workspaces 指南中，
预算放在会话指南中，Webhooks 放在事件指南中。控制台操作统一放在一篇指南中；
SDK 和运行时参数保留在各自专门的参考文档中。不要为每种 Agent 类型恢复独立的概览、
能力和执行页面。移动章节时，必须保留其原有路由和锚点，并添加指向新指南的链接。
保持中英文内容和导航一致。五个接入引导页面应直接显示在导航中，高级主题则放入可折叠的
导航分组。请说明当前限制，不要暗示已经具备所引用托管产品的全部能力。

Service 指南应说明用户目标、前提条件、准确的控制台或 API 操作步骤、可观察的成功标准、
故障恢复方法，以及下一篇相关指南。参考文档应说明默认值、允许值、配置作用范围、
变更生效时机，以及影响所述操作的限制。请对照当前控制台、控制平面和运行时实现核实这些内容。
如果一个准确的交叉链接已经足够，就不要在每个页面重复添加相同章节。

请面向正在学习产品的读者撰写解释性文字。每个段落都应围绕一个清晰的观点展开，使用完整句子，
明确主语、条件和因果关系。引入术语时，要说明其用途以及它与当前任务的关系；解释某项操作
何时适用、为何必要，以及应如何理解结果。说明限制和失败状态时，要交代其后果和下一步操作，
让读者能够采取行动。不要将解释压缩成名词列表、用分号串联的结论，或需要了解实现细节才能
理解的注释。表格适合参数比较和检查清单；概念关系和运行逻辑则应通过连贯的文字说明。
遵循内容本身的自然结构，不要强迫每个章节套用同一模板，也不必要求每项解释都依赖示例。
中英文版本及后续修改均应遵循这一标准。

场景教程位于 `v2/{en,zh}/service/cases/`，可下载的输入文件位于 `examples/service/`。
代码和 JSON 输入文件以 `.txt` 作为最终扩展名，以便 Mintlify 将其作为静态文件提供下载；
指南中会说明保存后应使用的可执行文件名或 JSON 文件名。每个案例都必须提供固定输入、
明确的验收标准，并区分预期输出和实际观察到的执行结果。保持中英文内容以及指向功能指南的
链接一致。用例入口页围绕触发方式、API 调用、交付和验收组织应用模式，包括产品内文件生成、
代码修复、文档核验、对话、周期性工作，以及由其他 Agent 调用的专业服务。每种模式都有
详细的双语教程和固定请求数据。Managed、External、Hosted、Team 和 Workflow 仍然只是
实现方式的选择。请区分行业实践证据、测试数据的预期输出和 AgentScope 的实际执行记录。
已停用的团队导向教程 URL 应重定向到对应的新案例或用例索引；不要恢复这些教程，
形成另一套场景分类。

在 `docs/` 目录下，使用 Python 3 和 JDK 17+ 验证本地代码及 JSON 测试数据：

```bash
python3 scripts/check-service-examples.py
```

故障修复案例中的 Java 示例代码有意让五项验收检查中的三项失败。检查器会在临时目录中编译
该代码，验证初始状态，仅在该副本中应用参考修复，然后检查修复后的结果。它还会检查六份
API 请求测试数据、源文件版本、文档核验中的矛盾、对话归属数据，以及全部十二个案例页面中的
Bash 语法。它不会执行网络命令，也不会调用模型、GitHub、业务 API 或运行 Service。
不要修复已发布的起始代码，也不要提交生成的 class 文件和日志。

实际运行场景教程时，请记录 Service 和 SDK/提供商版本、配置选择、输入数据、Session/Turn
以及诊断 Issue/Run 的 ID、产物、观察到的结果、偏差和清理操作。应覆盖案例中描述的
幂等性、过滤逻辑或失败分支。保留真实执行日志；生成的文字和基于测试数据的截图不能证明
端到端执行成功。

### 站点约定

- `docs.json` 是导航、版本、语言、品牌和重定向配置的唯一事实来源。默认导航为英文 v2。
- `v1/{en,zh}/` 和 `v2/{en,zh}/` 存放现有页面。`.md` 文件支持 Mintlify 的 MDX 组件；
  保留该扩展名可以维持 GitHub 源文件链接不变。
- 保持中英文文档一致。将页面添加到 `docs.json` 中对应的语言、版本和标签页下。
- 每个页面都应以包含 `title` 的 YAML frontmatter 开头；必要时添加 `description`。
- 使用 `<Note>`、`<Tip>`、`<Warning>`、`<Tabs>`、`<Tab>`、`<CardGroup>`、`<Card>` 和
  `<Accordion>` 提供交互内容。组件内部的 Markdown 应单独成行，并在前后保留空行。
- 使用围栏式 `mermaid` 代码块绘制图表。不再支持 `:::{note}`、`{raw}` 和 `{mermaid}` 等
  MyST/Sphinx 指令。
- 内部链接使用相对于站点根目录的路径，不带文件扩展名，例如 `/v2/zh/service/quickstart`。
  图片放在 `imgs/` 目录下，并通过 `/imgs/...` 引用。
- 将原样展示的 Java 泛型、占位符和 shell 表达式放在行内代码或围栏代码块中，避免 MDX
  将其解释为 JSX 或 JavaScript。
- 落地页的样式和交互限定在 `style.css` 和 `landing.js` 中。Mintlify 会自动加载这些资源。
  不要恢复 Sphinx 的全局 CSS/JS。
- `.mintignore` 用于将构建缓存和文档编写工具排除在发布站点之外。

## 连接 Mintlify 托管服务

1. 在 https://www.mintlify.com/start 创建站点并连接 GitHub。
2. 在 `agentscope-ai` 组织中安装 Mintlify GitHub App，并授权其访问 `agentscope-java`。
   如果组织策略允许，仓库管理员即可完成此操作；否则必须由组织所有者批准安装。
3. 在 **Git Settings（Git 设置）** 中选择：

   | 字段 | 值 |
   | --- | --- |
   | Organization（组织） | `agentscope-ai` |
   | Repository（仓库） | `agentscope-java` |
   | Branch（分支） | 部署当前迁移分支时选择 `Mintlify`；合并后选择 `main` |
   | Documentation directory（文档目录） | `docs` |

4. 打开 **Overview（概览）** 提供的 URL，检查两种语言、两个版本、落地页交互、Service 页面、
   图表和链接。托管构建可能暴露本地预览无法验证的配置差异。
5. 准备替换现有站点时，在 **Custom domain setup（自定义域名设置）** 中添加
   `java.agentscope.io`。严格按照控制台显示的内容添加 TXT 验证记录；等待验证和 TLS
   配置完成后，再将 CNAME 改为 `cname.mintlify.builders`。使用 Cloudflare 代理的域名
   需要按照官方自定义域名指南中的替代流程操作。
6. 此后，向配置的部署分支推送代码会触发 Mintlify 发布。切换本地分支不会改变 Mintlify
   中选择的分支。

仓库工作流负责验证内容，Mintlify GitHub App 负责托管。此工作流中没有 GitHub Pages
部署、`_build/html` 产物或文档部署密钥。修改这些文件不会安装 GitHub App、创建 Mintlify
账户或修改 DNS。在单独更改托管设置或 DNS 之前，现有 GitHub Pages 内容会继续在线。

## 现有链接

`docs.json` 将原有的 `.html` 页面 URL 重定向到不带扩展名的路由。它还保留了旧重定向
生成器提供的 v1 之前的 `/en/...html` 和 `/zh/...html` 别名，并提供版本和语言的落地页路由。
添加新导航时，请保留这些重定向，确保发布记录和外部网站中的链接仍然有效。
精确映射规则之后还有十条通配符兜底规则：`/en/:slug*` 和 `/zh/:slug*` 会在 v1 下保留
原有路径，而 `harness`、`multi-agent`、`quickstart` 和 `task` 前缀会插入 v1 的 `docs`
目录。例如，`/zh/harness/memory` 会重定向到 `/v1/zh/docs/harness/memory`。
请将具体规则放在范围更广的兜底规则之前。
这些规则使用永久重定向（308）；如需临时重定向（307），请设置 `permanent: false`。
未知文章路径仍返回 404，不会跳转到首页。本地检查器支持 `/:slug*` 形式的前缀通配符，
并检查其目标页面、页面冲突和重定向循环。不要添加站点级的 `/:slug*` 兜底规则，
因为它也会匹配新路由。
生产域名仍为 `java.agentscope.io`。所有这些重定向都显式设置了 `permanent: true`。
请在 Mintlify 控制台中绑定 `java.agentscope.io`，并应用其提供的 DNS 记录，
使这些规则能够处理传入的链接。保持主机名不变，无需跨域重定向。仅在其他域名上部署，
并不会让旧域名自动重定向。
Mintlify 自带搜索功能和供 AI 读取的文档端点。

官方参考资料：

- https://www.mintlify.com/docs/quickstart
- https://www.mintlify.com/docs/deploy/github
- https://www.mintlify.com/docs/organize/navigation
- https://www.mintlify.com/docs/customize/custom-domain

## Helm 仓库路由

`chickenlj/helm-charts` 是用于存放已打包 Chart 的独立公共仓库。其 Pages 工作流在
`https://chickenlj.github.io/helm-charts` 提供 `index.yaml`、不可变的归档包和按版本保存的
部署示例。运行该仓库的 `publish.yml` 工作流并指定 Chart 版本，即可导入上游 GitHub Release
中对应的原始资源文件；发布过程会校验其 SHA256，并保留旧的索引条目。

`docs.json` 使用临时重定向（`permanent: false`），将 `/helm/index.yaml` 重定向到该索引，
将 `/helm` 重定向到其落地页。归档包 URL 使用绝对地址，因此预期的别名只需重定向索引请求。
合并后的生产验证发现，`/helm` 可以重定向，但 `/helm/index.yaml` 返回 404，因此安装指南
使用已经验证可用的 Pages 直连 URL：
`helm repo add agentscope https://chickenlj.github.io/helm-charts`。
在针对该网站别名执行的 `helm repo add` 和指定版本的 `helm pull` 均通过之前，
不要对外宣称该别名可用。仅通过本地 Mintlify 重定向检查，不能证明生产环境中的行为正确。
不要将 `java.agentscope.io` 设置为这个独立仓库的 Pages 自定义域名，否则会替换文档站点。
