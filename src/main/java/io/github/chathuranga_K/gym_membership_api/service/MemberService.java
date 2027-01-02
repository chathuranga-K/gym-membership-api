package io.github.chathuranga_K.gym_membership_api.service;

import io.github.chathuranga_K.gym_membership_api.exception.NotFoundException;
import io.github.chathuranga_K.gym_membership_api.model.Member;
import io.github.chathuranga_K.gym_membership_api.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // Get all members
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // Get a member by given ID
    public Member getMemberById(Long memberId) {
        Optional<Member> memberOptional = memberRepository.findById(memberId);

        // Check if the member is exist, if not throw NotFoundException
        if (memberOptional.isEmpty()) {
            throw new NotFoundException("Member", memberId);
        }
        return memberOptional.get();
    }
}
