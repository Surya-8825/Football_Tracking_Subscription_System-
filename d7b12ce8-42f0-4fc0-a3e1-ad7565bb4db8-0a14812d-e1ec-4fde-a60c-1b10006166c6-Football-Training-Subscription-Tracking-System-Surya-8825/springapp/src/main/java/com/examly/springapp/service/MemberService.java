package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Member;

public interface MemberService {
    Member createMember(Member member);

    Member updateMember(Long id, Member member);

    Member getMemberById(Long id);

    List<Member> getAllMembers(int page, int size);
}
