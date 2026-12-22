package io.github.chathuranga_K.gym_membership_api.repository;

import io.github.chathuranga_K.gym_membership_api.model.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {
    // saves a member or updates an exisiting member
    void save(Member member);

    // Returns members by given ID
    Optional<Member> findById(Long id);

    // Returns all members
    List<Member> findAll();

    // Deletes a member by given ID
    void deleteById(Long id);
}