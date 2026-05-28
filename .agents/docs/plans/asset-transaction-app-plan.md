# Asset Transaction App Implementation Plan

**Status:** Implemented

**Goal:** 자산 계좌 목록과 계좌별 거래내역을 보여주는 Compose 기반 Android 앱을 구현한다.

**Architecture:** `core`, `data`, `di`, `domain`, `ui` 경계를 두고 UI는 ViewModel 상태를 관찰한다. 비즈니스 로직은 UseCase, 데이터 조회와 매핑은 Repository가 담당한다.

**Tech Stack:** Kotlin, Jetpack Compose, Material 3, ViewModel, Coroutine/Flow, Hilt, Retrofit, Repository pattern

---

## Target Structure

```text
app/
 └─ src/main/java/com/toss/test/
    ├─ data/
    │   ├─ remote/
    │   ├─ repository/
    │   └─ model/
    ├─ di/
    ├─ domain/
    │   ├─ repository/
    │   ├─ usecase/
    │   └─ model/
    ├─ ui/
    │   ├─ account/
    │   ├─ transaction/
    │   ├─ component/
    │   └─ theme/
    └─ core/
        ├─ network/
        └─ result/
```

## Requirements

- 계좌 목록을 보여준다.
- 계좌를 누르면 거래내역 상세 화면으로 이동한다.
- 거래내역은 최신순으로 보여준다.
- 입금/출금 금액 색상 또는 표시를 구분한다.
- 로딩, 에러, 빈 화면을 처리한다.
- 새로고침을 지원한다.
- `README.md`에 설계 의도를 설명한다.

## Implementation Tasks

### Task 1: Core Result And Domain Models

**Files:**
- `app/src/main/java/com/toss/test/core/result/AppResult.kt`
- `app/src/main/java/com/toss/test/core/network/NetworkConfig.kt`
- `app/src/main/java/com/toss/test/core/network/OkHttpClientFactory.kt`
- `app/src/main/java/com/toss/test/core/network/RetrofitFactory.kt`
- `app/src/main/java/com/toss/test/domain/model/Account.kt`
- `app/src/main/java/com/toss/test/domain/model/Transaction.kt`

- [x] `AppResult`를 `Loading`, `Success`, `Error` 상태로 정의한다.
- [x] 공통 네트워크 설정과 OkHttp/Retrofit 생성 factory를 `core/network`에 둔다.
- [x] 계좌 목록에 필요한 `Account` 도메인 모델을 정의한다.
- [x] 거래내역에 필요한 `Transaction`, `TransactionType` 도메인 모델을 정의한다.
- [x] 거래 금액 표시는 입금과 출금을 구분할 수 있도록 타입을 분리한다.

### Task 2: Mock Remote Data Source

**Files:**
- `app/src/main/java/com/toss/test/data/model/AccountDto.kt`
- `app/src/main/java/com/toss/test/data/model/TransactionDto.kt`
- `app/src/main/java/com/toss/test/data/remote/TossApiService.kt`
- `app/src/main/java/com/toss/test/data/remote/FakeTossApiService.kt`
- `app/src/main/java/com/toss/test/data/remote/TossRemoteDataSource.kt`
- `app/src/main/java/com/toss/test/data/remote/FakeTossRemoteDataSource.kt`

- [x] 계좌 응답 DTO와 거래내역 응답 DTO를 만든다.
- [x] Retrofit API 인터페이스를 만든다.
- [x] 테스트 앱에서 사용할 fake remote data source를 만든다.
- [x] 계좌가 없는 상태와 거래내역이 없는 상태를 검증할 수 있도록 데이터 생성을 분리한다.
- [x] 거래내역 데이터는 UseCase에서 최신순으로 정렬한다.

### Task 3: Repository Layer

**Files:**
- `app/src/main/java/com/toss/test/data/repository/AccountRepositoryImpl.kt`
- `app/src/main/java/com/toss/test/domain/repository/AccountRepository.kt`

- [x] Repository 인터페이스를 domain 경계에 둔다.
- [x] Repository 구현체는 remote DTO를 domain model로 매핑한다.
- [x] 원격 예외를 `AppResult.Error`로 변환한다.

### Task 4: UseCase Layer

**Files:**
- `app/src/main/java/com/toss/test/domain/usecase/GetAccountsUseCase.kt`
- `app/src/main/java/com/toss/test/domain/usecase/GetTransactionsUseCase.kt`

- [x] 계좌 목록 조회 UseCase를 만든다.
- [x] 계좌별 거래내역 조회 UseCase를 만든다.
- [x] 거래내역 UseCase에서 최신순 정렬 정책을 적용한다.
- [x] ViewModel은 UseCase만 참조한다.

### Task 5: Account List UI

**Files:**
- `app/src/main/java/com/toss/test/ui/account/AccountListViewModel.kt`
- `app/src/main/java/com/toss/test/ui/account/AccountListUiState.kt`
- `app/src/main/java/com/toss/test/ui/account/AccountListScreen.kt`
- `app/src/main/java/com/toss/test/ui/component/StateContent.kt`

- [x] 계좌 목록 화면 상태를 `Loading`, `Content`, `Empty`, `Error`로 표현한다.
- [x] 계좌 목록을 리스트 형태로 보여준다.
- [x] 계좌 항목 클릭 시 선택한 계좌 ID를 상위 navigation 상태로 전달한다.
- [x] 새로고침 액션을 제공한다.

### Task 6: Transaction Detail UI

**Files:**
- `app/src/main/java/com/toss/test/ui/transaction/TransactionViewModel.kt`
- `app/src/main/java/com/toss/test/ui/transaction/TransactionUiState.kt`
- `app/src/main/java/com/toss/test/ui/transaction/TransactionScreen.kt`

- [x] 선택한 계좌의 거래내역을 조회한다.
- [x] 거래내역을 최신순으로 표시한다.
- [x] 입금은 `+`와 파란색, 출금은 `-`와 빨간색으로 구분한다.
- [x] 거래내역이 없으면 빈 화면을 보여준다.
- [x] 에러 화면에는 재시도 버튼을 제공한다.
- [x] 새로고침 액션으로 거래내역을 다시 조회한다.

### Task 7: App Navigation And Composition Root

**Files:**
- `app/src/main/java/com/toss/test/MainActivity.kt`

- [x] 템플릿 `Greeting` 화면을 제거한다.
- [x] 앱 시작 화면을 계좌 목록으로 변경한다.
- [x] 계좌 클릭 시 거래내역 화면으로 전환한다.
- [x] 뒤로가기 또는 상단 내비게이션으로 계좌 목록에 돌아갈 수 있게 한다.
- [x] Hilt로 ViewModel, UseCase, Repository, Remote 의존성을 주입한다.
- [x] Retrofit, OkHttp, fake API 구현체를 DI 모듈에서 제공한다.

### Task 8: README Design Notes

**Files:**
- `README.md`

- [x] 앱의 목적을 자산/거래내역 조회 앱으로 설명한다.
- [x] `core`, `data`, `di`, `domain`, `ui` 계층의 책임을 설명한다.
- [x] 거래내역 최신순 정렬 위치와 입금/출금 표시 정책을 설명한다.
- [x] 로딩, 에러, 빈 화면, 새로고침 처리 방식을 설명한다.

## Verification

- [x] `./gradlew test`
- [x] `./gradlew assembleDebug`
- [ ] 패키지명/앱명 변경 후 최종 Gradle 검증은 로컬 `~/.gradle` 접근 권한 승인 필요

## Notes

- 실제 API 연동 전까지는 `FakeTossApiService`와 `FakeTossRemoteDataSource`로 화면과 상태 처리를 완성한다.
- `TossApiService`는 Retrofit 인터페이스로 정의해 실제 API 교체 지점을 유지한다.
- 새 기능 문서는 `.agents/docs/plans/*.md` 형식으로 두고, 앱 코드는 `app/` 아래에만 둔다.
