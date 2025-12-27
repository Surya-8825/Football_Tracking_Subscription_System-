package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public Member createMember(Member member) {
        return memberRepository.save(member);
    }

    @Override
    public Member updateMember(Long id, Member member) {
        Member existing = memberRepository.findById(id).orElseThrow();
        existing.setName(member.getName());
        existing.setEmail(member.getEmail());
        return memberRepository.save(existing);
    }

    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Member> getAllMembers(int page, int size) {
        return memberRepository.findAll(PageRequest.of(page, size)).toList();
    }
}
