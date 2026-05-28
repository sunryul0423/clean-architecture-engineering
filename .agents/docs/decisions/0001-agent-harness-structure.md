# Decision: Agent Harness Structure

## Status

Accepted

## Context

이 프로젝트는 Android 앱 코드와 에이전트 운영 문서를 함께 관리한다. 앱 코드와 운영 문서가 섞이면 Codex가 작업 범위를 오해하기 쉽고, 규칙 파일이 너무 많으면 실제 작업 시 중요한 규칙이 묻힌다.

## Decision

에이전트 하네스는 `.agents/` 아래에 모은다.

- `.agents/docs/`: 계획, 구조 문서, 의사결정 기록
- `.agents/rules/`: 항상 참조할 규칙 문서
- `.agents/skills/`: 반복 작업을 위한 스킬

규칙은 다음 4개로 유지한다.

- `project-principles.md`
- `android-architecture.md`
- `workflow.md`
- `figma.md`

`AGENTS.md`는 Codex용 최상위 실행 지침으로 유지하고, `CLAUDE.md`는 `AGENTS.md`를 참조하는 얇은 어댑터로 둔다.

## Rationale

- Android 앱 코드와 운영 문서를 명확히 분리할 수 있다.
- 규칙 파일 수를 줄여 실제 작업 시 읽히는 확률을 높인다.
- 계획 문서와 결정 문서를 분리해 구현 이력과 구조적 판단을 추적할 수 있다.
- 여러 에이전트 도구가 들어와도 `AGENTS.md`를 기준점으로 삼을 수 있다.

## Consequences

- 새 기능 계획은 `.agents/docs/plans/*.md` 형식으로 작성한다.
- 구조적 판단은 `.agents/docs/decisions/*.md` 형식으로 작성한다.
- 하위 폴더가 필요한 경우에도 권한 문제가 있으면 파일명 prefix로 구분한다.
- 규칙을 추가하기 전에 기존 4개 규칙에 합칠 수 있는지 먼저 판단한다.
