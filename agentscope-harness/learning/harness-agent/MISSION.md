# Mission: 沿一次调用读懂 HarnessAgent

## Why
用户正在阅读当前工作区的 HarnessAgent.java，希望能够独立追踪一次调用，从入口走到模型、工具与结果返回，减少阅读大型类时丢失主线的情况。

## Success looks like
- 能解释 HarnessAgent、ReActAgent delegate 和 Builder 的关系。
- 能从 call(String, RuntimeContext) 找到调用上下文补齐、资源包装和核心执行入口。
- 能说明模型何时运行，以及模型要求调用工具后流程如何继续。

## Constraints
- 用户已明确选择“看懂一次调用的完整流程”。
- 以当前本地源码为依据，逐段解释；每次只增加少量概念。
- 尚未评估用户的 Reactor 熟悉程度。

## Out of scope
本阶段暂缓完整架构评价、功能修改和全部可选分支。
