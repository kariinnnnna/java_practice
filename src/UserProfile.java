public class UserProfile {
    @JsonField(name = "id")
    private int id;
    @JsonField(name = "full_name")
    private String name;
    @JsonField(name = "age_years")
    private final int age;
    @JsonField(name = "active")
    private boolean active;
    @JsonField(name = "role")
    private Role role;
    public enum Role {ADMIN, USER}
    public UserProfile(int id, String name, int age, boolean active, Role role){
        this.id = id;
        this.name = name;
        this.age = age;
        this.active = active;
        this.role = role;
    }
}