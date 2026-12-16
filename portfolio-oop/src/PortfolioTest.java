public class PortfolioTest {
    public static void main(String[] args) {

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

        // 3. 정상 등록
        portfolio.addProject(project1);
        portfolio.addProject(project2);

        System.out.println("[테스트 1] 정상 등록");
        System.out.println(
            "등록된 프로젝트 수: " + portfolio.getProjectCount()
        );

        for (Project project : portfolio.getProjects()) {
            System.out.println("- " + project.getTitle());
        }

        // 4. 잘못된 프로젝트 생성 요청
        System.out.println("\n[테스트 2] 빈 제목 등록 시도");

        try {
            Project invalid = new Project(
                "",
                "테스트 프로젝트",
                "Java",
                "https://github.com/example/test"
            );

            portfolio.addProject(invalid);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // 5. 중복 프로젝트 등록 요청
        System.out.println("\n[테스트 3] 중복 등록 시도");

        try {
            portfolio.addProject(project1);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // 6. 외부에서 목록 변경 시도
        System.out.println("\n[테스트 4] 외부 목록 변경 시도");

        try {
            portfolio.getProjects().clear();

        } catch (UnsupportedOperationException e) {
            System.out.println("외부에서 목록을 변경할 수 없습니다.");
        }

        // 7. 기존 상태 유지 확인
        System.out.println("\n[테스트 5] 상태 유지 확인");

        System.out.println(
            "최종 프로젝트 수: " + portfolio.getProjectCount()
        );

        for (Project project : portfolio.getProjects()) {
            System.out.println("- " + project.getTitle());
        }
    }
}
