# GitLab API Test Backend

GitLab API를 테스트하기 위한 Back-End 프로젝트입니다.

## 기술 스택

- **Java 17**
- **Spring Boot 3.2.0** - 웹 프레임워크
- **Spring WebFlux** - HTTP 클라이언트 (GitLab API 호출)
- **Lombok** - 보일러플레이트 코드 제거
- **Maven** - 빌드 도구

## 프로젝트 구조

전통적인 Back-End 아키텍처 패턴을 따릅니다: **Controller → Service → Repository → Model**

```
gl-test/
├── src/
│   ├── main/
│   │   ├── java/com/example/gltest/
│   │   │   ├── model/          # 모델/엔티티 (데이터 구조 정의)
│   │   │   │   ├── Project.java
│   │   │   │   ├── User.java
│   │   │   │   └── dto/         # DTO 클래스
│   │   │   │       ├── ProjectCreateDto.java
│   │   │   │       ├── ProjectUpdateDto.java
│   │   │   │       ├── UserCreateDto.java
│   │   │   │       └── UserUpdateDto.java
│   │   │   ├── repository/     # 레포지토리 레이어 (데이터 접근)
│   │   │   │   └── GitLabRepository.java
│   │   │   ├── service/        # 서비스 레이어 (비즈니스 로직)
│   │   │   │   ├── ProjectService.java
│   │   │   │   └── UserService.java
│   │   │   ├── controller/     # 컨트롤러 레이어 (HTTP 요청 처리)
│   │   │   │   ├── ProjectController.java
│   │   │   │   ├── UserController.java
│   │   │   │   └── HealthController.java
│   │   │   ├── config/         # 설정 클래스
│   │   │   │   ├── GitLabConfig.java
│   │   │   │   └── ApiConfig.java
│   │   │   ├── exception/      # 예외 처리
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── GlTestApplication.java  # 메인 애플리케이션
│   │   └── resources/
│   │       └── application.yml  # 설정 파일
│   └── test/                   # 테스트 파일
├── pom.xml                     # Maven 설정
└── README.md
```

### 레이어 설명

- **Model**: 데이터 구조와 DTO 정의
- **Repository**: 외부 API(GitLab)와의 데이터 접근 담당
- **Service**: 비즈니스 로직 및 유효성 검증
- **Controller**: HTTP 요청/응답 처리

## 설치 및 실행

### 1. 요구사항

- Java 17 이상
- Maven 3.6 이상

### 2. 환경 변수 설정

`src/main/resources/application.yml` 파일을 수정하거나 환경 변수를 설정하세요:

```yaml
gitlab:
  url: https://gitlab.com
  access-token: your_gitlab_access_token_here
```

또는 환경 변수로 설정:

```bash
export GITLAB_URL=https://gitlab.com
export GITLAB_ACCESS_TOKEN=your_gitlab_access_token_here
```

GitLab Access Token 생성 방법:
1. GitLab에 로그인
2. Settings > Access Tokens 이동
3. Personal Access Token 생성 (필요한 권한: `api`, `read_user`, `read_repository`)

### 3. 빌드 및 실행

#### Maven으로 빌드
```bash
mvn clean package
```

#### 애플리케이션 실행
```bash
mvn spring-boot:run
```

또는 빌드된 JAR 파일 실행:
```bash
java -jar target/gl-test-1.0.0.jar
```

서버가 `http://localhost:3000`에서 실행됩니다.

## API 엔드포인트

### Health Check
- `GET /health` - 서버 상태 확인

### GitLab API

#### 프로젝트
- `GET /api/v1/projects` - 모든 프로젝트 조회
- `GET /api/v1/projects?search={keyword}` - 프로젝트 검색
- `GET /api/v1/projects?per_page={number}&page={number}` - 페이지네이션
- `GET /api/v1/projects/{id}` - 특정 프로젝트 조회
- `POST /api/v1/projects` - 프로젝트 생성
- `PUT /api/v1/projects/{id}` - 프로젝트 수정
- `DELETE /api/v1/projects/{id}` - 프로젝트 삭제

#### 사용자
- `GET /api/v1/users/current` - 현재 사용자 정보 조회
- `GET /api/v1/users` - 모든 사용자 조회
- `GET /api/v1/users?search={keyword}` - 사용자 검색
- `GET /api/v1/users/{id}` - 특정 사용자 정보 조회
- `POST /api/v1/users` - 사용자 생성
- `PUT /api/v1/users/{id}` - 사용자 수정
- `DELETE /api/v1/users/{id}` - 사용자 삭제

## 사용 예시

### 프로젝트 목록 조회
```bash
curl http://localhost:3000/api/v1/projects
```

### 특정 프로젝트 조회
```bash
curl http://localhost:3000/api/v1/projects/123
```

### 프로젝트 생성
```bash
curl -X POST http://localhost:3000/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{"name": "my-project", "description": "My new project"}'
```

### 현재 사용자 정보 조회
```bash
curl http://localhost:3000/api/v1/users/current
```

## 개발 가이드

### 새로운 기능 추가 순서 (레이어별)

1. **Model** (`model/`): 데이터 구조와 DTO 정의
2. **Repository** (`repository/`): GitLab API 호출 메서드 추가
3. **Service** (`service/`): 비즈니스 로직 및 유효성 검증 추가
4. **Controller** (`controller/`): HTTP 요청/응답 처리 추가

### 예시: 새로운 엔드포인트 추가

예를 들어, "Issue" 기능을 추가한다면:

1. `model/Issue.java` - Issue 엔티티 정의
2. `model/dto/IssueCreateDto.java`, `IssueUpdateDto.java` - DTO 정의
3. `repository/GitLabRepository.java` - `findIssues()`, `createIssue()` 등 추가
4. `service/IssueService.java` - 비즈니스 로직 구현
5. `controller/IssueController.java` - HTTP 핸들러 구현

### 에러 처리

모든 에러는 `exception/GlobalExceptionHandler.java`에서 전역적으로 처리됩니다.

## 라이선스

ISC
