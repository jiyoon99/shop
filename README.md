# Shop

Spring Boot와 Thymeleaf로 만든 쇼핑몰 웹 애플리케이션입니다.

## 기술 스택

- Java 17
- Spring Boot 2.7.3
- Spring Web
- Spring Security
- Spring Data JPA
- Thymeleaf
- QueryDSL
- MySQL
- H2 Database
- Maven

## 주요 기능

- 회원가입, 로그인, 로그아웃
- 회원 정보 수정
- 상품 목록 조회
- 상품 상세 조회
- 관리자 상품 등록/수정/관리
- 상품 이미지 업로드
- 장바구니 추가/조회/삭제
- 장바구니 상품 주문
- 주문 내역 조회
- 주문 취소

## 프로젝트 구조

```text
src/main/java/com/shop
├── config        # Spring Security, MVC, JPA Auditing 설정
├── constant      # enum 상수
├── controller    # 화면 및 API 요청 처리
├── dto           # 요청/응답 및 화면 전달 객체
├── entity        # JPA 엔티티
├── exception     # 커스텀 예외
├── repository    # JPA Repository, QueryDSL
└── service       # 비즈니스 로직
```

```text
src/main/resources
├── static        # CSS, favicon 등 정적 리소스
├── templates     # Thymeleaf 화면
├── application.properties
└── application-test.properties
```

## 실행 방법

### 1. 데이터베이스 준비

MySQL에 `shop` 데이터베이스를 생성합니다.

```sql
CREATE DATABASE shop;
```

`src/main/resources/application.properties`에서 로컬 MySQL 계정 정보를 확인합니다.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shop?serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=1234
```

### 2. 업로드 경로 준비

상품 이미지 업로드 경로가 아래처럼 설정되어 있습니다.

```properties
itemImgLocation=D:/shop1/item
uploadPath=file:///D:/shop1/
```

로컬 PC에 `D:/shop1/item` 폴더를 생성한 뒤 실행합니다.

### 3. 애플리케이션 실행

```bash
./mvnw spring-boot:run
```

Windows PowerShell 또는 CMD에서는 다음 명령을 사용할 수 있습니다.

```cmd
mvnw.cmd spring-boot:run
```

기본 실행 포트는 `80`입니다.

```text
http://localhost/
```

## 테스트

```bash
./mvnw test
```

테스트 환경은 `application-test.properties`의 H2 인메모리 데이터베이스 설정을 사용합니다.

## 참고

- `target/`은 Maven 빌드 결과물이므로 GitHub에 올리지 않습니다.
- `.idea/`는 IntelliJ 개인 설정 폴더이므로 GitHub에 올리지 않습니다.
