package study.data_jpa.dto;

public class MemberDto {
    private Long id;
    private String teamName;
    private String username;

    public MemberDto(Long id, String teamName, String username) {
        this.id = id;
        this.teamName = teamName;
        this.username = username;
    }
}
