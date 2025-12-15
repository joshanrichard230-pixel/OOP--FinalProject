package service;

import repository.MemberRep;
import model.Member;

import java.util.List;

public class MemberService {
    private final MemberRep memberRep;

    public MemberService(MemberRep memberRep) {
        this.memberRep = memberRep;
    }

    public void addMember(Member member) {
        memberRep.save(member);
    }

    public List<Member> listMembers() {
        return memberRep.findAll();
    }
}