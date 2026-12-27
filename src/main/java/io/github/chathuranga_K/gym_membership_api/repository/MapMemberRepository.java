package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.BasicMembership;
import io.github.chathuranga_K.gym_membership_api.model.Member;
import io.github.chathuranga_K.gym_membership_api.model.PremiumMembership;
import io.github.chathuranga_K.gym_membership_api.model.StudnetMembership;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class MapMemberRepository implements MemberRepository{
    private final Map<Long, Member> members = new HashMap<>();

    // Loads sample data for members
    public MapMemberRepository() {
        save(new Member(1001L, "Withange Diyaguarachchi", "withange.info@gmail.com", new BasicMembership(101L, "Basic")));
        save(new Member(1002L, "Vihanga Perera", "vihanga.perera@gmail.com", new BasicMembership(102L, "Basic")));
        save(new Member(1003L, "Nuwan Perera", "Nuwan.perera@gmail.com", new StudnetMembership(103L, "Student")));
        save(new Member(1004L, "Kasun Navod", "kasun.navod@gmail.com", new StudnetMembership(104L, "Student")));
        save(new Member(1005L, "Natasha Thanugi", "natasha.thanugi@gmail.com", new PremiumMembership(105L, "Premium")));

    }

    // saves or updates a member
    @Override
    public void save(Member member) {
        members.put(member.getMemberId(), member);
    }

    // Returns a member by given Id
    @Override
    public Optional<Member> findById(Long Id) {
        return Optional.ofNullable(members.get(Id));
    }

    // Returns all members
    @Override
    public List<Member> findAll() {
        return members.values()
                .stream()
                .toList();
    }

    // Deletes a member by given Id
    @Override
    public void deleteById(Long Id) {
        members.remove(Id);
    }

}
