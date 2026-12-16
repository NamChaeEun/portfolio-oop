# Portfolio Improvement

객체지향프로그래밍 2차 과제  
남채은

## 1. 개선 목적

1차 과제에서는 HTML과 CSS를 사용하여 개인 포트폴리오를 제작했다. 프로젝트의 제목, 설명, 사용 기술, GitHub 저장소 주소 등을 HTML에 직접 작성하는 것이었다.

기존 코드에서 ETF 투자자 분석과 보험 고객 데이터 분석은 다른 프로젝트인데 화면에 표시하는 정보와 HTML 구조는 동일했다. 새로운 프로젝트를 추가할 때마다 동일한 HTML 구조를 반복 작성해야했고 필수 정보가 누락되거나 동일한 프로젝트가 중복으로 등록되어도 검사하는 과정이 없었다.

이번 과제에서는 프로젝트 정보를 Java 객체로 관리하고 등록된 프로젝트를 기반으로 HTML을 자동 생성하도록 개선했다. Java와 Html을 다루는 것에 미숙해서 새로운 디자인과 기능을 추가하진 않고 기존 포트폴리오의 콘텐츠 관리 및 페이지 생성 방식을 개선하는 데 집중했다.

## 2. 개선 전후 비교

| 구분 | 개선 전 | 개선 후 |
|---|---|---|
| 프로젝트 정보 | HTML에 직접 작성 | Project 객체로 관리 |
| 프로젝트 목록 | 개별 HTML 요소 | Portfolio 객체로 관리 |
| 카드 생성 | 동일한 HTML 구조 반복 작성 | 공통 메서드로 자동 생성 |
| 입력값 검증 | 별도 검사 없음 | 생성자 및 등록 메서드에서 검사 |
| 프로젝트 추가 | HTML 카드 직접 작성 | 객체 생성 및 등록 |

기존 HTML은 수정하지 않고 따로 보관했고 기존 CSS와 프로젝트 정보를 유지한 상태에서 페이지 생성 방식을 변경했다.

- [1차 과제 Repository](https://github.com/NamChaeEun/NamChaeEun.github.io)
- [개선 이전 HTML](portfolio-oop/before/index.html)
- [HTML 템플릿](portfolio-oop/template/index.html)
- [개선 이후 HTML](portfolio-oop/docs/index.html)

## 3. 객체 설계 및 협력

| 클래스 | 상태 및 역할 |
|---|---|
| [Project](portfolio-oop/src/Project.java) | 제목, 설명, 사용 기술, 저장소 주소 관리 및 유효성 검사 |
| [Portfolio](portfolio-oop/src/Portfolio.java) | Project 객체의 목록 관리, 중복 등록 방지 |
| [HtmlGenerator](portfolio-oop/src/HtmlGenerator.java) | HTML 템플릿 관리 및 프로젝트 카드 생성 |
| [Main](portfolio-oop/src/Main.java) | 객체 생성, 프로젝트 등록, HTML 생성 요청 및 파일 저장 |

Main에서 각각의 프로젝트를 Project 객체로 생성하고 Portfolio의 addProject() 메서드를 호출하여 등록한다.

이후 HtmlGenerator의 generatePage()에 Portfolio 객체를 전달한다. HtmlGenerator는 Portfolio에 프로젝트 목록을 요청하고 각 Project 객체의 getTitle(), getDescription(), getTechnology(), getUrl()을 호출하여 카드 생성에 필요한 정보를 가져온다.

생성된 카드들을 HTML 템플릿에 삽입하고 Main에서 최종 결과를 docs/index.html에 저장한다.

실제로 예를 들면 ETF 투자자 분석 프로젝트의 제목이 필요할 때 HtmlGenerator가 Project의 필드에 직접 접근하지 않고 getTitle()을 호출하여 값을 전달받는다. 필요한 정보를 다른 객체에 요청하는 방식으로 객체 간 협력을 구성했다.

## 4. 주요 설계 결정

### 4-1. 프로젝트 정보 관리와 HTML 생성의 분리

Project에서 프로젝트 정보 관리와 HTML 생성까지 담당하도록 구현할 수도 있었지만 프로젝트 정보가 변경되지 않더라도 화면의 카드 구조가 변경되면 Project 클래스까지 수정해야 한다.

따라서 Project는 자신의 정보와 유효성을 관리하고, HtmlGenerator는 HTML 생성만 담당하도록 책임을 분리했다.

HtmlGenerator의 generateCard()에서는 하나의 Project 객체를 HTML 카드로 변환하고 generatePage()에서는 반복문을 통해 등록된 모든 프로젝트에 동일한 메서드를 적용한다.

실제로 기존 두 프로젝트에 이번 객체지향 포트폴리오 개선 과제를 추가한 후 프로그램을 실행했다. Main에서 새로운 프로젝트를 생성하고 등록하는 방식으로 세 번째 카드를 생성할 수 있었다.

현재 프로젝트들은 동일한 정보 구조와 동작을 가지므로 별도의 상속 구조는 사용하지 않았다.

### 4-2. 캡슐화와 객체의 상태 유지

Project의 필드를 private final로 선언하고 생성자에서 입력값을 검사하도록 했다. 제목과 같은 필수 정보가 비어 있는 경우에는 예외를 발생시켜 유효하지 않은 객체가 생성되는 것을 방지했다.

Portfolio에서는 null 프로젝트와 동일한 제목을 가진 프로젝트의 등록을 거부하도록 했다. 중복 여부는 개별 프로젝트의 정보만으로 판단할 수 없고 전체 목록을 확인해야 하므로 Portfolio의 책임으로 두었다.

또한 처음에는 필드를 private으로 선언하면 외부에서 내부 목록을 변경할 수 없다고 생각할 수 있다. 하지만 getProjects()에서 원본 목록을 그대로 반환하면 외부에서도 해당 목록의 참조를 통해 clear()나 add()를 호출할 수 있다.

이를 방지하기 위해 List.copyOf()를 사용했다.

```java
public List<Project> getProjects() {
    return List.copyOf(projects);
}
```

반환된 목록은 수정할 수 없으므로 외부 코드가 Portfolio의 등록 규칙을 거치지 않고 목록을 변경하는 것을 막을 수 있다. Project 객체 자체를 깊은 복사하는 방식은 아니지만, Project의 필드 역시 생성 이후 변경되지 않도록 구성했다.

이를 통해 수업에서 배운 캡슐화, 객체 참조, 가드, 불변식, 메서드 계약을 적용하고자 했다.

## 5. 동작 확인

### 5-1. 프로젝트 관리 테스트

PortfolioTest.java를 실행하여 정상적인 요청과 잘못된 요청을 처리하는 과정을 확인했다.

| 테스트 | 입력 및 요청 조건 | 예상 결과 | 실제 결과 |
|---|---|---|---|
| 정상 등록 | ETF 분석, 보험 분석 등록 | 2개 등록 | 2개 등록 |
| 필수 정보 검사 | 빈 제목 입력 | 객체 생성 거부 | 거부 메시지 출력 |
| 중복 검사 | 기존 프로젝트 재등록 | 등록 거부 | 거부 메시지 출력 |
| 목록 보호 | getProjects().clear() 호출 | 목록 변경 거부 | 변경 거부 메시지 출력 |
| 상태 유지 | 잘못된 요청 이후 목록 조회 | 기존 목록 유지 | 기존 프로젝트 2개 유지 |

잘못된 요청에 대해 예외가 발생하는 것뿐만 아니라, 해당 요청 이후에도 기존 프로젝트의 정보와 등록 순서가 유지되는지 확인했다.

실행 결과, 빈 제목을 가진 프로젝트와 중복 프로젝트의 등록이 거부되었으며 외부에서 목록을 삭제하는 시도 역시 거부되었다. 이후 최종 프로젝트 수를 조회했을 때 기존 두 프로젝트가 그대로 유지되는 것을 확인했다.


- [테스트 코드](portfolio-oop/src/PortfolioTest.java)

### 프로젝트 관리 테스트 결과

![프로젝트 관리 테스트](portfolio-oop/evidence/portfolio_test.webp)

### HTML 자동 생성 결과

![HTML 생성 결과](portfolio-oop/evidence/html_generation.webp)

### 개선 전후 비교

| 개선 전 | 개선 후 |
|---|---|
| ![개선 전](portfolio-oop/evidence/index_before.webp) | ![개선 후](portfolio-oop/evidence/index_after.webp) |
| 기존 프로젝트 2개 | 프로젝트 3개 |
| HTML 직접 작성 | Java 객체를 활용한 HTML 자동 생성 |

### 5-2. HTML 생성 및 프로젝트 추가

기존 두 프로젝트에 이번 객체지향프로그래밍 과제를 새로운 프로젝트로 추가한 후 Main을 실행했다.

실행 결과는 다음과 같다.

```text
포트폴리오 생성 완료!
등록된 프로젝트 수: 3
생성 파일: docs/index.html
```

생성된 HTML을 브라우저에서 열어 기존 페이지와 비교했다.

기존 ETF 투자자 분석과 보험 고객 데이터 분석의 제목, 설명, 사용 기술이 유지되었으며 기존 디자인과 동일한 형태로 새로운 프로젝트 카드가 추가되었다. HTML에 카드를 직접 작성하는 대신 객체를 등록하여 실제 페이지의 콘텐츠를 생성할 수 있음을 확인했다.

## 6. 실행 및 게시 방법

개발 환경: macOS, Java 21, Visual Studio Code

프로젝트 최상위 폴더에서 다음 명령어를 실행한다.

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -cp out PortfolioTest
java -cp out Main
```

실행 후 생성된 HTML을 브라우저에서 확인한다.

```bash
open docs/index.html
```

프로젝트를 추가하거나 수정할 경우 Main.java에서 프로젝트 정보를 변경하고 프로그램을 다시 실행하면 된다.

GitHub Pages에 게시하려면 생성된 HTML을 저장소에 업로드한 뒤 Settings → Pages에서 main 브랜치의 /docs 폴더를 게시 대상으로 설정한다.

Java 프로그램은 로컬에서 실행하고, GitHub Pages에서는 생성된 HTML을 제공하는 방식이다. 기존 1차 과제 사이트는 변경하지 않았다.

## 7. 개선 효과 및 한계

기존 방식에서는 프로젝트 정보와 HTML 구조를 함께 작성해야 했지만, 개선 이후에는 프로젝트를 객체로 생성하여 등록하면 공통된 HTML 구조를 통해 카드가 생성된다.

또한 프로젝트의 필수 정보와 중복 여부를 검사할 수 있고, 잘못된 요청 이후에도 기존 목록이 유지되도록 했다.

다만 프로젝트 수가 적은 현재 규모에서는 HTML에 직접 작성하는 방식이 더 간단할 수 있다고 생각한다. 객체지향 구조를 적용하면서 관리할 클래스가 늘어났으며, 프로젝트를 추가할 때마다 Java 프로그램을 다시 실행해야 한다는 단점도 있다.

저장소 주소 역시 GitHub 주소로 시작하는지만 검사하기 때문에 실제 저장소가 존재하는지까지 확인하지는 못한다.

이번 과제를 통해 단순히 클래스를 여러 개 사용하는 것보다 어떤 객체가 정보를 관리하고 어떤 객체가 해당 정보를 사용하는지, 각 객체가 지켜야 할 규칙은 무엇인지를 구분하는 것이 중요하다는 것을 이해했다.

## 8. 참고 자료 및 AI 활용

- 객체지향프로그래밍 강의자료 Ch1~Ch4
- [기존 개인 포트폴리오](https://github.com/NamChaeEun/NamChaeEun.github.io)
- [우아한형제들 기술블로그 - 생각하라, 객체지향처럼](https://techblog.woowahan.com/2502/): 객체의 책임과 협력 관계에 대한 추가 학습 자료
- [코딩스토리 - 컬렉션의 방어적 복사](https://jerodis10.tistory.com/entry/컬렉션의-방어적-복사): List.copyOf()와 내부 목록 보호에 대한 추가 학습 자료

AI는 코드 작성 보조와 Java 문법 확인, 실행 중 발생한 오류 해결하고 문서를 깔끔히 정리하는 데 활용했다. 작성한 코드는 로컬 환경에서 직접 실행하여 정상 동작과 예외 처리 결과를 확인했다.
