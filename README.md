# EAT US

> Spring Boot 기반 음식점/카페 정보 공유 웹사이트

<p align="center">
  <img src="docs/images/portfolio-food-22.jpg" alt="EAT US main page" width="850">
</p>

## Project Overview / 프로젝트 소개

`EAT US`는 카페와 음식점 정보를 등록하고, 사용자가 목록 조회와 상세 조회를 통해 원하는 장소를 찾아볼 수 있는 웹 애플리케이션입니다.  
회원 기능, 관리자 등록 기능, 이미지 업로드, 장바구니/주문 흐름을 포함해 Spring MVC 기반 쇼핑몰 구조를 음식 웹사이트 콘셉트로 확장했습니다.

이 저장소는 IntelliJ IDEA와 Java/Spring Boot 학습 과정에서 제작한 포트폴리오 프로젝트입니다.  
화면 구성과 이미지 자료는 `음식 웹사이트.pdf` 포트폴리오 자료를 참고해 README 미리보기 이미지로 정리했습니다.

## Key Features / 핵심 기능

| 구분 | 기능 |
| --- | --- |
| 회원 | 회원가입, 로그인, 로그아웃, 회원 정보 수정, 아이디 중복 확인 |
| 상품/카페 | 목록 조회, 상세 조회, 검색, 관리자 등록/수정/관리 |
| 이미지 | 상품 이미지 업로드, 대표 이미지 관리 |
| 장바구니 | 장바구니 추가, 목록 조회, 삭제, 선택 주문 |
| 주문 | 단일 주문, 장바구니 주문, 주문 내역 조회, 주문 취소 |
| 보안 | Spring Security 기반 인증/인가, 관리자 URL 권한 분리 |

## Tech Stack / 기술 스택

| 영역 | 사용 기술 |
| --- | --- |
| Language | Java 17 |
| Backend | Spring Boot 2.7.3, Spring MVC, Spring Security |
| Database | MySQL, H2 Test DB |
| ORM | Spring Data JPA, QueryDSL |
| View | Thymeleaf, Thymeleaf Layout Dialect |
| Build | Maven |
| Test | JUnit, Spring Security Test |
| Tool | IntelliJ IDEA, Git, GitHub |

## Database Design / DB 설계

<p align="center">
  <img src="docs/images/database-erd.svg" alt="EAT US database ERD" width="900">
</p>

### Main Tables / 주요 테이블

| 테이블 | 설명 |
| --- | --- |
| `member` | 회원 정보, 로그인 계정, 권한, 주소, 연락처를 저장합니다. |
| `item` | 카페/음식점 이름, 연락처, 운영 시간, 상세 설명, 위치 좌표를 저장합니다. |
| `item_img` | 카페/음식점 이미지 파일명, 원본명, URL, 대표 이미지 여부를 저장합니다. |
| `cart` | 회원별 장바구니를 관리합니다. |
| `cart_item` | 장바구니에 담긴 카페/상품 정보를 관리합니다. |
| `orders` | 회원의 주문 정보와 주문 상태를 관리합니다. |
| `order_item` | 주문에 포함된 상품 정보를 관리합니다. |
| `member_item` | 회원과 카페/음식점 사이의 즐겨찾기 관계를 관리하는 매핑 테이블입니다. |

### Relationship Design / 관계 설계

| 관계 | 설명 |
| --- | --- |
| `member` 1 : 1 `cart` | 한 회원은 하나의 장바구니를 가집니다. |
| `cart` 1 : N `cart_item` | 하나의 장바구니에는 여러 상품을 담을 수 있습니다. |
| `item` 1 : N `cart_item` | 하나의 상품은 여러 장바구니 항목에서 참조될 수 있습니다. |
| `member` 1 : N `orders` | 한 회원은 여러 주문 내역을 가질 수 있습니다. |
| `orders` 1 : N `order_item` | 하나의 주문에는 여러 주문 상품이 포함될 수 있습니다. |
| `item` 1 : N `item_img` | 하나의 카페/상품은 여러 이미지를 가질 수 있습니다. |
| `member` N : M `item` | 즐겨찾기 기능을 위해 회원과 상품을 매핑합니다. |

## Screen Preview / 화면 미리보기

### Main Screen / 메인 화면

<p align="center">
  <img src="docs/images/portfolio-food-33.jpg" alt="EAT US item list" width="760">
</p>

### Cafe Detail / 카페 상세 화면

<p align="center">
  <img src="docs/images/portfolio-food-35.jpg" alt="Cafe detail page" width="760">
</p>

### Cafe Registration / 카페 등록 화면

<p align="center">
  <img src="docs/images/portfolio-food-31.jpg" alt="Cafe registration page" width="760">
</p>

### Sign Up / 회원가입 화면

<p align="center">
  <img src="docs/images/portfolio-food-23.jpg" alt="Member sign up page" width="760">
</p>

## Project Structure / 프로젝트 구조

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

## Development / 개발 방식

- `Spring Security`를 사용해 로그인/로그아웃과 관리자 권한을 분리했습니다.
- `JPA Auditing`으로 생성자, 수정자, 생성일, 수정일을 공통 엔티티에서 관리합니다.
- `QueryDSL`을 사용해 상품/카페 검색 조건과 페이징 조회를 구현했습니다.
- `MultipartFile`을 사용해 이미지 업로드와 파일 저장 로직을 분리했습니다.
- 장바구니와 주문 기능은 서비스 계층에서 재고 검증, 권한 검증, 주문 생성 흐름을 처리합니다.
- 테스트 환경은 H2 인메모리 데이터베이스를 사용하도록 분리했습니다.

요청은 Controller에서 받고, 비즈니스 규칙과 transaction은 Service에 두며, JPA Repository와 QueryDSL 구현체가 데이터 조회를 담당하도록 계층을 나눴습니다. 화면 입력은 DTO로 전달하고 entity를 직접 form에 노출하지 않도록 구성했습니다.

```text
Thymeleaf form
    ↓
Controller + DTO validation
    ↓
Service transaction and authorization
    ↓
JPA Repository / QueryDSL
    ↓
MySQL or H2 test database
```

## Run / 실행 방법

### 1. Create the Database / 데이터베이스 생성

MySQL에서 `shop` 데이터베이스를 생성합니다.

```sql
CREATE DATABASE shop;
```

`src/main/resources/application.properties`에서 로컬 DB 정보를 확인합니다.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shop?serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=1234
```

### 2. Create the Image Upload Directory / 이미지 업로드 폴더 생성

현재 이미지 업로드 경로는 아래와 같이 설정되어 있습니다.

```properties
itemImgLocation=D:/shop1/item
uploadPath=file:///D:/shop1/
```

Windows 기준으로 `D:/shop1/item` 폴더를 만든 뒤 실행합니다.

### 3. Run the Application / 애플리케이션 실행

```bash
./mvnw spring-boot:run
```

Windows PowerShell 또는 CMD에서는 다음 명령을 사용할 수 있습니다.

```cmd
mvnw.cmd spring-boot:run
```

기본 실행 주소는 다음과 같습니다.

```text
http://localhost/
```

### 4. Kakao Map Key / 카카오 지도 키 (선택)

카페 위치 지도를 쓰려면 [Kakao Developers](https://developers.kakao.com/)에서 JavaScript 키를 발급받아 `src/main/resources/templates/layouts/layout1.html`의 `YOUR_KAKAO_JS_KEY`를 바꿉니다. 키는 저장소에 커밋하지 않습니다.

## Tests / 테스트

```bash
./mvnw test
```

테스트 설정은 `src/main/resources/application-test.properties`의 H2 인메모리 데이터베이스를 사용합니다.

## References / 참고

- `target/`은 Maven 빌드 결과물이므로 GitHub에 올리지 않습니다.
- `.idea/`는 IntelliJ 개인 설정 폴더이므로 GitHub에 올리지 않습니다.
- README 이미지는 포트폴리오 참고 PDF에서 추출한 화면 자료입니다.
- 발표 자료: [`docs/presentation/eat-us-portfolio.pptx`](docs/presentation/eat-us-portfolio.pptx)

## License / 라이선스

애플리케이션 소스 코드는 MIT License로 배포합니다. 자세한 내용은 [LICENSE](LICENSE)를 참고하세요. `docs/images/`의 이미지와 발표 자료는 포트폴리오 설명용이며 별도 허가 없이 재배포하지 않습니다.
