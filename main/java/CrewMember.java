package org.example;
import java.util.Objects;

public class CrewMember extends Human {
    private String position;

    public CrewMember(String name, String surname, String position) {
        super(name, surname);
        this.position = position;
    }

    public String getPosition() { return position; }

    @Override
    public String getRole() {
        return "Crew Member: " + position;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CrewMember)) return false;
        if (!super.equals(o)) return false;
        CrewMember that = (CrewMember) o;
        return Objects.equals(position, that.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), position);
    }
}