# clean-architecture-engineering

하네스 엔지니어링을 적용한 clean architecture 앱 샘플

## Toss Test Android App

자산 계좌 목록과 계좌별 거래내역을 보여주는 Compose 기반 테스트 앱입니다.

## 실행 방법

- Android Studio 최신 버전
- JDK 17
- Gradle Sync 후 Run

## 기술 스택

- Kotlin
- Jetpack Compose
- Material 3
- Coroutine / StateFlow
- Hilt
- Retrofit
- MVVM
- UseCase / Repository

## 설계 의도

앱 코드는 `core`, `data`, `di`, `domain`, `ui` 계층으로 나눴습니다.

- `core`: 공통 결과 타입, 네트워크 설정, OkHttp/Retrofit 생성 factory를 담당합니다.
- `data`: Retrofit API 경계, fake remote data source, DTO, Repository 구현을 담당합니다.
- `di`: Hilt 모듈에서 core factory를 호출해 Retrofit, remote data source, Repository 의존성을 조립합니다.
- `domain`: 화면과 데이터 소스가 공유하는 도메인 모델, Repository 인터페이스, UseCase를 담당합니다.
- `ui`: Compose 화면, UiState, ViewModel을 담당합니다.

UI는 ViewModel의 `UiState`를 구독하고, ViewModel은 UseCase만 호출합니다. Repository 구현체는 DTO를 도메인 모델로 변환해서 UI가 데이터 소스 세부사항을 알지 않게 했습니다. 현재 데이터는 fake API 구현체로 제공하지만, `TossApiService`는 Retrofit 인터페이스 형태로 정의해 실제 API로 교체하기 쉽게 구성했습니다.

## 주요 요구사항 처리

- 계좌 목록 화면에서 계좌를 누르면 거래내역 화면으로 이동합니다.
- 거래내역은 `GetTransactionsUseCase`에서 `occurredAt` 기준 최신순으로 정렬합니다.
- 입금은 `+`와 파란색, 출금은 `-`와 빨간색으로 구분합니다.
- 계좌 목록과 거래내역 화면 모두 로딩, 에러, 빈 화면을 처리합니다.
- 각 화면의 상단 새로고침 버튼으로 데이터를 다시 조회합니다.

## 문서

- 폴더 구조: `.agents/docs/folder-structure.md`
- 구현 계획: `.agents/docs/plans/asset-transaction-app-plan.md`
# clean-architecture-engineering
