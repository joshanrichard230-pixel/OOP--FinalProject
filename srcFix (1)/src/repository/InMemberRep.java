package repository;

import model.Member;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemberRep implements MemberRep {
    private final List<Member> members = new ArrayList<>();

    @Override
    public void save(Member member) {
        if (member == null) {
            System.out.println("Error: Cannot save null member.");
            return;
        }
        members.add(member);
        System.out.println("Member saved: " + member.getId());
    }

    @Override
    public Optional<Member> findById(String id) {
        return members.stream()
                .filter(m -> m.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    @Override
    public List<Member> findAll() {
        return new ArrayList<>(members);
    }

    @Override
    public void update(Member newMemberData) {
        findById(newMemberData.getId()).ifPresentOrElse(
            m -> {
                m.setName(newMemberData.getName());
                System.out.println("Member updated: " + m.getId());
            },
            () -> System.out.println("Member not found: " + newMemberData.getId())
        );
    }

    @Override
    public void delete(String id) {
        Optional<Member> member = findById(id);
        if (member.isPresent()) {
            members.remove(member.get());
            System.out.println("Member deleted: " + id);
        } else {
            System.out.println("Member not found: " + id);
        }
    }
}