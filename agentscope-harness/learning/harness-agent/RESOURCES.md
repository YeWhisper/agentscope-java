# HarnessAgent Resources

## Knowledge

- [HarnessAgent.java](../../src/main/java/io/agentscope/harness/agent/HarnessAgent.java)：主要来源。先定位 delegate、call(List<Msg>, RuntimeContext)、wrappedCall、ensureSessionDefaults，再看 Builder.buildInstance。
- [ReActAgent.java](../../../agentscope-core/src/main/java/io/agentscope/core/ReActAgent.java)：定位 callInternal、buildAgentStream、buildIdentifiedAgentStream、doCall，以及 CallExecution 内的 coreAgent、reasoning、acting。
- [AgentBase.java](../../../agentscope-core/src/main/java/io/agentscope/core/agent/AgentBase.java)：需要深入调用生命周期时再看 runLifecycle。
- [Harness 架构](../../../docs/v2/zh/docs/harness/architecture.md)：项目自己的中文概览，用于建立模块职责；具体行为以当前源码为准。

## Gaps

- 用户尚未完成理解检查，不能把“已经讲过”记录成“已经掌握”。
- 本次为静态源码导读，未执行真实模型调用。行号依据 2026-10-24 工作区，后续编辑可能移动。
