# Android Architecture Rules

## Purpose

이 문서는 토스 테스트 Android 앱의 코드 구조, 계층 책임, Compose 구현 기준을 정의한다.

## Package Boundaries

- `core`: 공통 결과 타입, 네트워크 설정, OkHttp/Retrofit 생성 factory, 공통 유틸리티를 둔다.
- `data`: DTO, remote data source, repository 구현체를 둔다.
- `di`: Hilt 모듈과 의존성 바인딩을 둔다.
- `domain`: domain model, repository interface, usecase를 둔다.
- `ui`: Compose screen, UiState, ViewModel, UI component를 둔다.
- 기능이 커지면 `ui/account`, `ui/transaction`처럼 화면 단위로 묶는다.

## Layer Rules

- UI는 data layer를 직접 참조하지 않는다.
- ViewModel은 UiState 조합과 UI 이벤트 처리를 담당한다.
- 비즈니스 규칙은 UseCase에 둔다.
- Repository interface는 domain에 두고, 구현체는 data에 둔다.
- Remote DTO와 Domain model은 분리한다.
- Retrofit API 인터페이스는 data remote 경계에 두고, 실제 API 교체 지점이 드러나게 한다.
- Hilt 모듈은 의존성을 조립하고, 공통 객체 생성 로직은 가능한 `core` factory에 둔다.
- DTO를 ViewModel, Activity, Fragment, Composable 내부에 선언하지 않는다.
- 네트워크 응답 모델과 화면 모델을 불필요하게 공유하지 않는다.

## Compose And State

- Activity는 앱 진입점과 composition root 역할에 집중한다.
- Composable은 렌더링과 콜백 전달에 집중한다.
- 화면 상태는 `StateFlow` 기반 UiState를 우선한다.
- Compose 상태는 가능한 한 hoisting한다.
- 로딩, 에러, 빈 화면, 성공 상태를 함께 검토한다.
- Preview 가능한 구조면 `@Preview`를 유지한다.
- 요청이 없으면 XML 화면을 Compose로 마이그레이션하지 않는다.

## Change Checklist

- 관련 ViewModel, UseCase, Repository, Compose 화면을 먼저 확인한다.
- 새 모델이 DTO인지 Domain model인지 구분한다.
- 새 데이터 흐름이 기존 Result/Error 처리와 중복되지 않는지 확인한다.
- 새 UI 상태가 로딩, 에러, 빈 화면을 빠뜨리지 않았는지 확인한다.
- DI를 추가하거나 바꿀 때 Hilt 모듈의 바인딩 책임과 테스트 가능성을 함께 확인한다.
