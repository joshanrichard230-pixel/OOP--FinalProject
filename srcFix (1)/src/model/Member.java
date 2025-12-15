package model;

import java.time.LocalDate;
import java.util.Objects;

public class Member {
    private final String id;
    private String name;
    private final LocalDate joinDate;

    public Member(String id, String name, LocalDate joinDate) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Member ID cannot be empty");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");

        this.id = id;
        this.name = name;
        this.joinDate = (joinDate != null) ? joinDate : LocalDate.now();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public LocalDate getJoinDate() { return joinDate; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format("[Member] ID: %-5s | Name: %-20s | Joined: %s", id, name, joinDate);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member member = (Member) o;
        return Objects.equals(id, member.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}