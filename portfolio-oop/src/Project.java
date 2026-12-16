public class Project {
    // 1. Project 의 필드 정의
    private final String title; 
    private final String description;
    private final String technology; 
    private final String url;

    // 2. COnstructor
    public Project(String title, String description, String technology, String url) {

        // Project의 title 검사: 비어있으면 안됨. 
        if (title == null || title.isBlank()) { 
            throw new IllegalArgumentException("프로젝트 title은 비어있을 수 없습니다.");
        }

        // description 검사: 비어있으면 안됨.
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("프로젝트 description은 비어있을 수 없습니다.");
        }

        // technology 검사: 비어있으면 안됨.
        if (technology == null || technology.isBlank()) {
            throw new IllegalArgumentException("사용기술은 비어있을 수 없습니다.");
        }

        // url 검사: 비어있으면 안됨.
        if (url == null || !url.startsWith("https://github.com/")) {
            throw new IllegalArgumentException("GitHub 저장소 주소를 입력해야 합니다.");
        }

        this.title = title.strip();
        this.description = description;
        this.technology = technology;
        this.url = url;
    }

    // 3. Getter 메서드
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getTechnology() {
        return technology;
    }

    public String getUrl() {
        return url;
    }


}
