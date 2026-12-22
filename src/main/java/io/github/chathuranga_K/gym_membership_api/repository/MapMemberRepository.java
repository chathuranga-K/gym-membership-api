package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.Member;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class MapMemberRepository implements MemberRepository{
    private final Map<Long, Member> members = new HashMap<>();

    // saves or updates a member
    @Override
    public void save(Member member) {
        members.put(member.getMemberID(), member);
    }

    // Returns a member by given ID
    @Override
    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(members.get(id));
    }

    // Returns all members
    @Override
    public List<Member> findAll() {
        return members.values()
                .stream()
                .toList();
    }

    // Deletes a member by given ID
    @Override
    public void deleteById(Long id) {
        members.remove(id);
    }

}
