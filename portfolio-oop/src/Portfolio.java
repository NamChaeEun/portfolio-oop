import java.util.ArrayList;
import java.util.List;

public class Portfolio {
     // 1. Filed: Project 객체의 참조를 저장하는 목록
    private final List<Project> projects;

    // 2. Constructor
    public Portfolio() {
        projects = new ArrayList<>();
    }

    // 3. 프로젝트 등록
    public void addProject(Project project) {

        // null 검사
        if (project == null) {
            throw new IllegalArgumentException(
                "null 프로젝트는 등록할 수 없습니다."
            );
        }

        // 중복 제목 검사
        for (Project existing : projects) {
            if (existing.getTitle().equals(project.getTitle())) {
                throw new IllegalArgumentException(
                    "이미 등록된 프로젝트입니다."
                );
            }
        }

        // 모든 검증을 통과한 경우에만 등록
        projects.add(project);
    }

    // 4. 프로젝트 목록 반환
    public List<Project> getProjects() {
        return List.copyOf(projects);
    }

    // 5. 프로젝트 개수 반환
    public int getProjectCount() {
        return projects.size();
    }
}
