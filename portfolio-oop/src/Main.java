
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {

        // 1. Portfolio 객체 생성
        Portfolio portfolio = new Portfolio();

        // 2. Project 객체 생성
        Project project1 = new Project(
            "ETF 투자자 분석",
            "투자자 특성별 ETF 매수 양상과 과거 반기 수익률에 따른 다음 반기 매수 변화를 SQL로 분석한 팀 프로젝트입니다.",
            "SQLite, SQL, Jupyter Notebook",
            "https://github.com/NamChaeEun/etc_investor_analysis"
        );

        Project project2 = new Project(
            "보험 고객 데이터 분석",
            "직업 위험등급별 보험료 부담과 보험 보유 구성, 해지·실효 기록을 Python으로 분석한 팀 프로젝트입니다.",
            "Python, pandas, NumPy, SciPy",
            "https://github.com/NamChaeEun/insurance_customer_analysis"
        );

        // 3. Portfolio에 프로젝트 등록
        portfolio.addProject(project1);
        portfolio.addProject(project2);
        
        // 확장성 검증을 위한 임시 프로젝트
        Project project3 = new Project(
            "객체지향 포트폴리오 자동 생성",
            "Java 객체지향 프로그래밍을 활용하여 포트폴리오의 프로젝트를 관리하고 HTML 생성 과정을 개선했습니다.",
            "Java, HTML, CSS",
            "https://github.com/NamChaeEun/portfolio-oop"
        );

        portfolio.addProject(project3);
        // 4. 기존 HTML 템플릿 읽기
        String template = Files.readString(
            Path.of("template/index.html"),
            StandardCharsets.UTF_8
        );

        // 5. HtmlGenerator 객체 생성
        HtmlGenerator generator = new HtmlGenerator(template);

        // 6. HTML 페이지 생성 요청
        String html = generator.generatePage(portfolio);

        // 7. 결과를 저장할 폴더 확인
        Files.createDirectories(Path.of("docs"));

        // 8. 생성된 HTML을 파일로 저장
        Files.writeString(
            Path.of("docs/index.html"),
            html,
            StandardCharsets.UTF_8
        );

        // 9. 실행 결과 출력
        System.out.println("포트폴리오 생성 완료!");
        System.out.println(
            "등록된 프로젝트 수: " + portfolio.getProjectCount()
        );
        System.out.println("생성 파일: docs/index.html");
    }
}
