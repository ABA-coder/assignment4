package org.example;
import java.util.Objects;

public abstract class Human {
    protected String name;
    protected String surname;

    public Human(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }

    // Каждая роль будет иметь свое уникальное строковое представление
    public abstract String getRole();

    @Override
    public String toString() {
        return String.format("%s: %s %s", getRole(), name, surname);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Human human = (Human) o;
        return Objects.equals(name, human.name) &&
                Objects.equals(surname, human.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname);
    }
}