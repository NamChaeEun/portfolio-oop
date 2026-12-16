
public class HtmlGenerator {

    // 1. 필드
    private final String template;

    private static final String PLACEHOLDER =
        "<!-- PROJECT_CARDS -->";

    // 2. 생성자
    public HtmlGenerator(String template) {

        if (template == null || template.isBlank()) {
            throw new IllegalArgumentException(
                "HTML 템플릿이 비어 있습니다."
            );
        }

        // 프로젝트 삽입 위치가 정확히 한 곳인지 확인
        int first = template.indexOf(PLACEHOLDER);

        if (first == -1 ||
            first != template.lastIndexOf(PLACEHOLDER)) {

            throw new IllegalArgumentException(
                "프로젝트 삽입 위치는 한 곳이어야 합니다."
            );
        }

        this.template = template;
    }

    // 3. 개별 프로젝트의 HTML 카드 생성
    private String generateCard(Project project) {

        return """
            <article class="project">
              <h3>%s</h3>
              <p>%s</p>
              <p><strong>사용 기술</strong> · %s</p>
              <a href="%s">프로젝트 저장소 보기 →</a>
            </article>
            """.formatted(
                escapeHtml(project.getTitle()),
                escapeHtml(project.getDescription()),
                escapeHtml(project.getTechnology()),
                escapeHtml(project.getUrl())
            );
    }

    // 4. 전체 HTML 페이지 생성
    public String generatePage(Portfolio portfolio) {

        if (portfolio == null) {
            throw new IllegalArgumentException(
                "Portfolio 객체가 필요합니다."
            );
        }

        StringBuilder cards = new StringBuilder();

        // 프로젝트가 없는 경우
        if (portfolio.getProjectCount() == 0) {
            cards.append("<p>등록된 프로젝트가 없습니다.</p>");
        }

        // 모든 프로젝트를 HTML 카드로 변환
        for (Project project : portfolio.getProjects()) {
            cards.append(generateCard(project));
        }

        // 템플릿에 생성된 HTML 카드 삽입
        return template.replace(
            PLACEHOLDER,
            cards.toString()
        );
    }

    // 5. HTML 특수문자 처리
    private String escapeHtml(String value) {

        return value
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }
}
