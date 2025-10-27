public class UserProfile {
    @JsonField(name = "first_name")
    private final String firstName;
    @JsonField(name = "age_years")
    private final int age;
    @JsonField(name = "active")
    private final boolean active;
    private final String internalId;

    public UserProfile(String firstName, int age, boolean active, String internalId) {
        this.firstName = firstName;
        this.age = age;
        this.active = active;
        this.internalId = internalId;
    }
}
