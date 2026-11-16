# firstproject

코딩 자율학습 스프링 부트 3 자바 백엔드 개발 입문 실습 코드 정리

- 교재: 코딩 자율학습 스프링 부트 3 자바 백엔드 개발 입문 (홍팍, 길벗)
- 환경: Spring Boot 3.1.0, Java 17 문법(JDK 21 로 실행), Gradle 8.14 (Groovy), Mustache, H2
- 본문 실습과 셀프체크 코드를 같이 넣음. 셀프체크 코드는 주석에 `셀프체크` 라고 표시함

## 진행

- [x] 1~2장 스프링 부트 시작하기, MVC 패턴 이해와 실습
- [ ] 3~5장 게시판 만들고 새 글 작성하기(Create), 롬복과 리팩터링, 게시글 읽기(Read)
- [ ] 6~8장 게시판 내 페이지 이동하기, 게시글 수정하기(Update), 게시글 삭제하기(Delete)
- [ ] 9~11장 CRUD와 SQL 쿼리 종합, REST API와 JSON, HTTP와 REST 컨트롤러
- [ ] 12~14장 서비스 계층과 트랜잭션, 테스트 코드 작성하기, 댓글 엔티티와 리파지터리 만들기
- [ ] 15~16장 댓글 컨트롤러와 서비스 만들기, 웹 페이지에서 댓글 목록 보기
- [ ] 17~19장 웹 페이지에서 댓글 등록하기, 수정하기, 삭제하기

## 폴더

- `src/main/java/com/example/firstproject` : 자바 코드. `FirstprojectApplication` 이 시작점
- `.../controller` : 뷰 페이지를 반환하는 컨트롤러
- `src/main/resources/static` : 정적 파일. 파일 그대로 내려감
- `src/main/resources/templates` : 머스테치 뷰 템플릿. `layouts` 에 헤더, 푸터
- `src/main/resources/application.properties` : 설정

## 실행

`FirstprojectApplication` 의 main 메서드를 실행하거나 터미널에서 실행함.

```bash
./gradlew bootRun
```

| 장 | 주소 | 파일 | 결과 |
| --- | --- | --- | --- |
| 1장 | `localhost:8080/hello.html` | `static/hello.html` | 헬로 월드! |
| 1장 셀프체크 | `localhost:8080/hellworld.html` | `static/hellworld.html` | Hell로 월드! |
| 2장 | `localhost:8080/hi` | `FirstController.niceToMeetYou`, `greetings.mustache` | hongpark님, 반갑습니다! |
| 2장 | `localhost:8080/bye` | `FirstController.seeYouNext`, `goodbye.mustache` | 홍길동님, 다음에 또 만나요! |
| 2장 셀프체크 | `localhost:8080/random-quote` | `SecondController.randomQuote`, `quote.mustache` | 명언 5개 중 하나 |

## 정리

- 1장: start.spring.io 에서 Gradle - Groovy, Java, Spring Boot 3.1.0, Jar, Java 17 로 프로젝트 생성. 의존성은 Spring Web, H2 Database, Mustache, Spring Data JPA. `static` 에 넣은 html 은 `localhost:8080/파일이름` 으로 바로 열림
- 2장: MVC 패턴. 컨트롤러(`@Controller`, `@GetMapping`)가 요청을 받고 `Model` 에 데이터를 담아 뷰 템플릿 이름을 반환함. 머스테치에서 `{{변수}}` 로 꺼냄. 부트스트랩으로 꾸민 뒤 반복되는 부분을 `layouts/header`, `layouts/footer` 로 빼고 `{{>layouts/header}}` 로 삽입함

## 책과 다른 부분

- 책은 Gradle 7.6.1 을 쓰지만 7.6.1 은 JDK 21 에서 돌아가지 않아서 hello-spring 과 같은 8.14 를 씀. 스프링 부트 버전은 책과 같은 3.1.0
- 맨 위에 `sourceCompatibility = '17'` 만 쓰는 방식은 Gradle 8 에서 지원 중단 예정이라 `java { sourceCompatibility = '17' }` 블록 안에 넣음. 뜻은 같음
