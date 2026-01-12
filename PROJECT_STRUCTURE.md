# Qualibank 프로젝트 구조

## 📁 패키지 구조

```
com.project.qualibank
├── config/              # 설정 클래스
│   ├── SecurityConfig.java          # Spring Security 설정
│   ├── RedisConfig.java             # Redis 설정
│   ├── OAuth2Config.java            # OAuth2 클라이언트 설정
│   └── JpaConfig.java               # JPA 추가 설정 (필요시)
│
├── domain/             # 도메인 엔티티
│   ├── user/
│   │   ├── User.java                # 사용자 엔티티
│   │   ├── UserRole.java            # 사용자 권한 (Enum)
│   │   └── OAuth2Provider.java      # OAuth2 제공자 (Enum: GOOGLE, KAKAO, NAVER 등)
│   │
│   ├── problem/
│   │   ├── Problem.java             # 문제 엔티티
│   │   ├── ProblemCategory.java    # 문제 카테고리 (Enum)
│   │   ├── ProblemSource.java      # 문제 출처 (Enum)
│   │   └── ProblemDifficulty.java  # 난이도 (Enum)
│   │
│   ├── userproblem/
│   │   ├── UserProblem.java        # 사용자-문제 관계 (정답 여부, 시도 횟수 등)
│   │   └── UserProblemStatus.java  # 문제 상태 (Enum: NOT_ATTEMPTED, CORRECT, INCORRECT 등)
│   │
│   └── dashboard/
│       └── UserStatistics.java     # 사용자 통계 (해결한 문제 수, 정답률 등)
│
├── repository/         # JPA 리포지토리
│   ├── UserRepository.java
│   ├── ProblemRepository.java
│   └── UserProblemRepository.java
│
├── service/            # 비즈니스 로직
│   ├── auth/
│   │   ├── OAuth2Service.java       # OAuth2 인증 처리
│   │   └── UserService.java         # 사용자 관련 서비스
│   │
│   ├── problem/
│   │   ├── ProblemService.java      # 문제 CRUD
│   │   └── ProblemSearchService.java # 문제 검색
│   │
│   ├── crawler/
│   │   ├── CrawlerService.java      # 크롤링 서비스 인터페이스
│   │   ├── BaseCrawler.java         # 기본 크롤러 추상 클래스
│   │   ├── SiteACrawler.java        # 사이트별 크롤러 구현
│   │   └── CrawlerScheduler.java    # 크롤링 스케줄러
│   │
│   ├── dashboard/
│   │   └── DashboardService.java    # 대시보드 데이터 조회
│   │
│   └── userproblem/
│       └── UserProblemService.java  # 사용자 문제 풀이 관련 서비스
│
├── controller/         # REST API 컨트롤러
│   ├── AuthController.java          # 인증 관련 API
│   ├── ProblemController.java       # 문제 관련 API
│   ├── DashboardController.java     # 대시보드 API
│   └── UserProblemController.java   # 문제 풀이 API
│
├── dto/                # 데이터 전송 객체
│   ├── request/
│   │   ├── ProblemSearchRequest.java
│   │   └── SubmitAnswerRequest.java
│   │
│   └── response/
│       ├── UserResponse.java
│       ├── ProblemResponse.java
│       ├── DashboardResponse.java
│       └── OAuth2LoginResponse.java
│
├── security/           # 보안 관련
│   ├── CustomOAuth2UserService.java # OAuth2 사용자 정보 처리
│   ├── OAuth2SuccessHandler.java    # OAuth2 로그인 성공 핸들러
│   ├── OAuth2FailureHandler.java    # OAuth2 로그인 실패 핸들러
│   └── JwtTokenProvider.java        # JWT 토큰 생성/검증 (선택사항)
│
├── crawler/            # 크롤링 관련
│   ├── parser/
│   │   ├── ProblemParser.java       # 문제 파싱 인터페이스
│   │   └── SiteAParser.java         # 사이트별 파서 구현
│   │
│   └── scheduler/
│       └── CrawlerScheduler.java    # 크롤링 스케줄링
│
├── exception/          # 예외 처리
│   ├── GlobalExceptionHandler.java  # 전역 예외 처리
│   ├── CustomException.java         # 커스텀 예외
│   └── ErrorCode.java               # 에러 코드 (Enum)
│
├── util/               # 유틸리티
│   ├── RedisUtil.java               # Redis 유틸리티
│   └── DateUtil.java                # 날짜 유틸리티
│
└── QualibankApplication.java
```

## 🗄️ 데이터베이스 설계

### 주요 테이블

1. **users** - 사용자 정보
   - id (PK)
   - oauth2_provider (GOOGLE, KAKAO, NAVER 등)
   - oauth2_provider_id (OAuth2 제공자의 사용자 ID)
   - email
   - name
   - profile_image_url
   - role (USER, ADMIN)
   - created_at, updated_at

2. **problems** - 문제 정보
   - id (PK)
   - title
   - content (문제 내용)
   - category (카테고리)
   - source (출처)
   - difficulty (난이도)
   - correct_answer (정답)
   - explanation (해설)
   - source_url (원본 URL)
   - created_at, updated_at

3. **user_problems** - 사용자-문제 관계
   - id (PK)
   - user_id (FK)
   - problem_id (FK)
   - status (NOT_ATTEMPTED, CORRECT, INCORRECT)
   - attempt_count (시도 횟수)
   - last_attempted_at
   - created_at, updated_at

4. **user_statistics** - 사용자 통계 (뷰 또는 캐시)
   - user_id (PK)
   - total_problems_solved
   - correct_count
   - incorrect_count
   - accuracy_rate

## 🔐 OAuth2 인증 흐름

1. 사용자가 OAuth2 제공자(Google, Kakao 등)로 로그인
2. OAuth2 제공자에서 인증 후 리다이렉트
3. `CustomOAuth2UserService`에서 사용자 정보 처리
4. DB에 사용자 정보 저장/업데이트
5. 세션 생성 또는 JWT 토큰 발급
6. Redis에 세션 정보 저장

## 🕷️ 크롤링 구조

1. **CrawlerService**: 크롤링 작업 인터페이스
2. **BaseCrawler**: 공통 크롤링 로직 (JSoup 사용)
3. **SiteACrawler**: 각 사이트별 크롤러 구현
4. **CrawlerScheduler**: 주기적 크롤링 스케줄링
5. **ProblemParser**: 크롤링한 데이터를 Problem 엔티티로 변환

## 📊 대시보드 기능

- 사용자 통계 (해결한 문제 수, 정답률)
- 최근 풀이한 문제 목록
- 카테고리별 통계
- 난이도별 통계
- 학습 진행률

## 🔄 주요 워크플로우

### 1. 로그인
```
사용자 → OAuth2 제공자 → 인증 → CustomOAuth2UserService → DB 저장 → 세션 생성 → Redis 저장
```

### 2. 문제 풀이
```
사용자 → 문제 선택 → 답안 제출 → UserProblemService → 정답 확인 → 결과 저장 → 통계 업데이트
```

### 3. 크롤링
```
스케줄러 → CrawlerService → 사이트 크롤링 → ProblemParser → ProblemService → DB 저장
```

## 🚀 개발 순서 추천

1. **Phase 1: 기본 구조 설정**
   - 패키지 구조 생성
   - 기본 엔티티 생성
   - Repository 생성

2. **Phase 2: OAuth2 인증**
   - SecurityConfig 설정
   - OAuth2 클라이언트 설정
   - CustomOAuth2UserService 구현
   - 로그인/로그아웃 테스트

3. **Phase 3: 문제 관리**
   - Problem 엔티티 및 Repository
   - ProblemService 구현
   - ProblemController 구현

4. **Phase 4: 크롤링**
   - CrawlerService 구현
   - 사이트별 크롤러 구현
   - 스케줄러 설정

5. **Phase 5: 문제 풀이 기능**
   - UserProblem 엔티티 및 Repository
   - 문제 풀이 로직 구현
   - 정답 확인 로직

6. **Phase 6: 대시보드**
   - 통계 조회 로직
   - DashboardService 구현
   - DashboardController 구현

## 📝 추가 고려사항

1. **Redis 사용**
   - 세션 저장 (Spring Session)
   - 임시 문제 저장 (크롤링 중인 문제)
   - 캐싱 (자주 조회되는 통계 데이터)

2. **비동기 처리**
   - 크롤링 작업은 비동기로 처리
   - @Async 사용 고려

3. **에러 처리**
   - 전역 예외 처리
   - 커스텀 예외 정의

4. **로깅**
   - 크롤링 작업 로깅
   - 인증 실패 로깅

5. **테스트**
   - 단위 테스트 (Service, Repository)
   - 통합 테스트 (Controller)

