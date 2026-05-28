# Project Principles

## Purpose

이 문서는 이 저장소에서 에이전트가 항상 지켜야 하는 최상위 작업 원칙을 정의한다.

## Language And Scope

- 모든 답변과 설명은 한국어로 작성한다.
- 필요한 영어 기술 용어는 괄호로 병기할 수 있다.
- 앱 코드는 `app/`, Gradle 설정에 둔다.
- 에이전트 운영 문서와 계획은 `.agents/docs/`, `.agents/rules/`, `.agents/skills/`에 둔다.
- 새 기능 계획은 `.agents/docs/plans/<feature>-plan.md` 형식으로 작성한다.
- 구조적 결정은 `.agents/docs/decisions/<number>-<topic>.md` 형식으로 작성한다.

## Engineering Principles

- 먼저 맥락을 확인하고 추측으로 구현하지 않는다.
- 기존 코드 스타일, 패키지 경계, 네이밍을 우선한다.
- 필요한 범위만 수정하고 관련 없는 리팩터링을 섞지 않는다.
- 요청받지 않은 기능, 과한 추상화, 미리 대비하는 설정을 추가하지 않는다.
- 앱 코드와 개발 운영 문서를 분리해서 다룬다.
- 로컬 비밀값, 고객 비공개 자료, 개인 설정은 커밋하지 않는다.

## Documentation Rules

- 구조와 설명은 실제 파일 상태와 일치해야 한다.
- 없는 폴더나 artifact를 문서에서 있다고 쓰지 않는다.
- 문서는 짧고 실행 가능한 기준으로 작성한다.
- 계획 문서는 파일 경로, 책임, 검증 방법을 포함한다.
- 완료된 계획은 `Status`, 완료 체크박스, 검증 결과를 갱신한다.
- 새 규칙을 만들기 전에 기존 `project-principles`, `android-architecture`, `workflow`, `figma`에 합칠 수 있는지 먼저 판단한다.

## References

- 공식 폴더 구조: `.agents/docs/folder-structure.md`
- 하네스 운영 가이드: `.agents/docs/guide-agent-harness.md`
- 구현 계획 문서: `.agents/docs/plans/*.md`
- 의사결정 문서: `.agents/docs/decisions/*.md`
- Android 작업 규칙: `.agents/rules/android-architecture.md`
- 작업 운영 규칙: `.agents/rules/workflow.md`
