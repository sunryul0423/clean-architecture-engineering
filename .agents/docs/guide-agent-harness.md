# Agent Harness Guide

## Purpose

이 문서는 이 저장소에서 Codex/Claude 같은 에이전트가 일관되게 작업하도록 하는 하네스 구조를 설명한다. 목표는 규칙을 많이 만드는 것이 아니라, 작업 전 읽을 것과 완료 전 검증할 것을 명확히 하는 것이다.

## Harness Layout

```text
.agents/
├── docs/
│   ├── folder-structure.md
│   ├── guide-agent-harness.md
│   ├── plans/
│   │   └── asset-transaction-app-plan.md
│   └── decisions/
│       └── 0001-agent-harness-structure.md
├── rules/
│   ├── project-principles.md
│   ├── android-architecture.md
│   ├── workflow.md
│   └── figma.md
└── skills/
    └── android-toss-app/
        ├── SKILL.md
        ├── scripts/
        ├── references/
        └── assets/
```

## Document Roles

- `AGENTS.md`: Codex가 작업을 시작할 때 따르는 최상위 실행 지침이다.
- `CLAUDE.md`: Claude 계열 도구를 위한 얇은 어댑터이며, 중복 규칙을 만들지 않고 `AGENTS.md`를 참조한다.
- `.agents/rules/project-principles.md`: 모든 작업에 적용되는 언어, 범위, 문서 원칙이다.
- `.agents/rules/android-architecture.md`: Android 코드 변경 시 적용되는 계층, 상태, Compose 규칙이다.
- `.agents/rules/workflow.md`: 작업 시작, 테스트, 검증, 커밋 전 절차다.
- `.agents/rules/figma.md`: Figma 기반 UI 작업에만 적용되는 보조 규칙이다.
- `.agents/docs/plans/*.md`: 기능 구현 계획과 진행 상태를 기록한다.
- `.agents/docs/decisions/*.md`: 구조적 의사결정과 이유를 기록한다.
- `.agents/skills/*/SKILL.md`: 반복 작업을 위한 에이전트 전용 실행 가이드다.

## Plan Lifecycle

1. 요구사항을 받으면 현재 코드와 문서를 먼저 읽는다.
2. 구현 범위가 여러 파일에 걸치면 `.agents/docs/plans/<feature>-plan.md`를 만든다.
3. plan에는 목표, 대상 구조, 파일별 책임, Task, 검증 명령을 포함한다.
4. 구현 중 완료한 항목은 체크박스로 반영한다.
5. 구현 완료 후 검증 결과와 남은 위험을 plan에 남긴다.
6. 구조적 결정이 남으면 `.agents/docs/decisions/<number>-<topic>.md`에 별도로 기록한다.

## Execution Commands

전체 plan 실행:

```text
.agents/docs/plans/asset-transaction-app-plan.md 기준으로 전체 앱을 구현해줘. Task 순서대로 진행하고 마지막에 ./gradlew test와 ./gradlew assembleDebug로 검증해줘.
```

단일 Task 실행:

```text
.agents/docs/plans/asset-transaction-app-plan.md 기준으로 Task 3만 구현해줘. 테스트를 먼저 작성하고 결과를 알려줘.
```

검증 중심 실행:

```text
현재 코드가 .agents/docs/plans/asset-transaction-app-plan.md 요구사항을 모두 만족하는지 체크리스트로 검증해줘. 부족한 부분은 수정해줘.
```

규칙 정비:

```text
.agents/rules를 현재 Android 코드 구조 기준으로 검토하고, 중복 규칙은 합치고 필요한 규칙만 남겨줘.
```

## Quality Bar

- 규칙은 적고 강해야 한다.
- 문서는 실제 파일 경로와 일치해야 한다.
- Android 계층 규칙은 코드 구조와 충돌하지 않아야 한다.
- 계획은 실행 가능한 파일 단위로 작성해야 한다.
- 완료 보고는 검증 명령 결과를 근거로 해야 한다.
