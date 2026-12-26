# docs/design —— 登录模块设计资产

本目录存放「用户登录验证」MVP 的设计资产，纳入 Git 版本控制，与 `src/` 代码、`pom.xml` 一同构成可追溯的交付基线。

| 文件 | 内容 | 对应需求 |
| --- | --- | --- |
| `登录模块接口契约.md` | `LoginService.login` 逻辑接口契约与等价 HTTP 契约、请求/响应字段 | FR-01、FR-02 |
| `核心处理流程与时序图.md` | 登录核心处理流程图、时序图、状态迁移说明 | FR-01、FR-02、AC-1~AC-4 |

设计资产随 PR 入库，评审记录见 GitHub Pull Request；后续 V1.1 变更（防爆破锁定）通过新增 Story `LOGIN-4` 与 `feature/login-brute-force-LOGIN-4` 分支实施，未直接修改已基线化的原 Story `LOGIN-1`。
