package interview;
import java.util.ArrayList;
import java.util.List;

public final class ImmutableStudent {
/*
	 class make ad final so can not be override
	 variables must be private and final
	 variable only getter method if we provides setter mean value may be changes
	 so that class no more immutable
*/
    private final int id;
    private final String name;
    private final List<String> skills;

    public ImmutableStudent(int id, String name, List<String> skills) {
        this.id = id;
        this.name = name;
        this.skills = new ArrayList<>(skills);// Defensive copy
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getSkills() {
        return new ArrayList<>(skills);
    }
}