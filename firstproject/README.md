# firstproject

코딩 자율학습 스프링 부트 3 자바 백엔드 개발 입문 실습 코드 정리

- 교재: 코딩 자율학습 스프링 부트 3 자바 백엔드 개발 입문 (홍팍, 길벗)
- 환경: Spring Boot 3.1.0, Java 17 문법(JDK 21 로 실행), Gradle 8.14 (Groovy), Mustache, H2
- 본문 실습과 셀프체크 코드를 같이 넣음. 셀프체크 코드는 주석에 `셀프체크` 라고 표시함

## 진행

- [x] 1~2장 스프링 부트 시작하기, MVC 패턴 이해와 실습
- [x] 3~5장 게시판 만들고 새 글 작성하기(Create), 롬복과 리팩터링, 게시글 읽기(Read)
- [ ] 6~8장 게시판 내 페이지 이동하기, 게시글 수정하기(Update), 게시글 삭제하기(Delete)
- [ ] 9~11장 CRUD와 SQL 쿼리 종합, REST API와 JSON, HTTP와 REST 컨트롤러
- [ ] 12~14장 서비스 계층과 트랜잭션, 테스트 코드 작성하기, 댓글 엔티티와 리파지터리 만들기
- [ ] 15~16장 댓글 컨트롤러와 서비스 만들기, 웹 페이지에서 댓글 목록 보기
- [ ] 17~19장 웹 페이지에서 댓글 등록하기, 수정하기, 삭제하기

## 폴더

- `src/main/java/com/example/firstproject` : 자바 코드. `FirstprojectApplication` 이 시작점
- `.../controller` : 뷰 페이지를 반환하는 컨트롤러
- `.../dto` : 폼 데이터를 받는 DTO
- `.../entity` : DB 테이블과 연결되는 엔티티
- `.../repository` : 엔티티를 DB 에 저장, 조회하는 리파지터리 인터페이스
- `src/main/resources/static` : 정적 파일. 파일 그대로 내려감
- `src/main/resources/templates` : 머스테치 뷰 템플릿. `layouts` 에 헤더, 푸터, `articles` 게시판, `members` 회원(셀프체크)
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
| 3장 | `localhost:8080/articles/new` | `ArticleController.newArticleForm`, `articles/new.mustache` | 새 글 입력 폼. Submit 하면 `/articles/create` 로 POST |
| 3장 | `localhost:8080/h2-console` | `application.properties` | H2 콘솔. JDBC URL 은 실행 로그의 `jdbc:h2:mem:...` 를 복사해 넣음 |
| 5장 | `localhost:8080/articles/1` | `ArticleController.show`, `articles/show.mustache` | 1번 글 조회 |
| 5장 | `localhost:8080/articles` | `ArticleController.index`, `articles/index.mustache` | 글 목록 |
| 3장 셀프체크 | `localhost:8080/signup` | `MemberController.signUpPage`, `members/new.mustache` | 회원 가입 폼. `/join` 으로 POST |
| 5장 셀프체크 | `localhost:8080/members/1`, `/members` | `MemberController.show`, `index` | 회원 조회, 회원 목록 |

3~5장 시점에는 `createArticle()` 가 빈 문자열을 반환해서 Submit 후 화면은 에러 페이지가 나옴. 데이터는 저장되고 로그로 확인함. 6장에서 리다이렉트로 바꿈.
서버를 다시 켜면 H2 메모리 DB 가 비워져서 글을 새로 써야 함.

## 정리

- 1장: start.spring.io 에서 Gradle - Groovy, Java, Spring Boot 3.1.0, Jar, Java 17 로 프로젝트 생성. 의존성은 Spring Web, H2 Database, Mustache, Spring Data JPA. `static` 에 넣은 html 은 `localhost:8080/파일이름` 으로 바로 열림
- 2장: MVC 패턴. 컨트롤러(`@Controller`, `@GetMapping`)가 요청을 받고 `Model` 에 데이터를 담아 뷰 템플릿 이름을 반환함. 머스테치에서 `{{변수}}` 로 꺼냄. 부트스트랩으로 꾸민 뒤 반복되는 부분을 `layouts/header`, `layouts/footer` 로 빼고 `{{>layouts/header}}` 로 삽입함
- 3장: 폼 데이터를 DTO(`ArticleForm`)로 받고 `toEntity()` 로 엔티티(`Article`)로 바꾼 뒤 리파지터리(`CrudRepository<Article, Long>` 상속)의 `save()` 로 DB 에 저장함. 입력 태그의 `name` 이 DTO 필드 이름과 같아야 값이 들어감. `@Autowired` 로 리파지터리 객체를 주입받음
- 4장: 롬복으로 생성자는 `@AllArgsConstructor`, `toString()` 은 `@ToString` 으로 줄임. `println()` 대신 `@Slf4j` 를 붙이고 `log.info()` 로 로그를 남김
- 5장: `@GetMapping("/articles/{id}")` 와 `@PathVariable` 로 id 를 받아 `findById(id).orElse(null)` 로 조회함. 목록은 `findAll()` 의 반환형이 `Iterable` 이라서 리파지터리에서 `ArrayList` 로 오버라이딩함. 머스테치 `{{#article}}{{/article}}` 사이에서 필드를 꺼내고, 목록이면 그 사이가 반복됨. JPA 가 조회한 데이터로 객체를 만들 때 기본 생성자가 필요해서 `@NoArgsConstructor` 추가

## 책과 다른 부분

- 책은 Gradle 7.6.1 을 쓰지만 7.6.1 은 JDK 21 에서 돌아가지 않아서 hello-spring 과 같은 8.14 를 씀. 스프링 부트 버전은 책과 같은 3.1.0
- 부트 3.1.0 이 정해 주는 롬복 1.18.26 은 JDK 21 에서 `NoSuchFieldError ... JCImport ... qualid` 로 컴파일이 안 돼서 `ext['lombok.version'] = '1.18.30'` 으로 롬복만 올림
- 셀프체크의 `Member` 엔티티는 정답 노트에 생성자, `toString()` 이 직접 쓰여 있는데, `Article` 과 같이 롬복으로 바꾸고 조회를 위해 `@NoArgsConstructor` 를 붙임
- 맨 위에 `sourceCompatibility = '17'` 만 쓰는 방식은 Gradle 8 에서 지원 중단 예정이라 `java { sourceCompatibility = '17' }` 블록 안에 넣음. 뜻은 같음
