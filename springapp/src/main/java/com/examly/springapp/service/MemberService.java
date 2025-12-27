package com.examly.springapp.service;

import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.Member;
import java.util.List;

public interface MemberService {
    List<Member> getMembers(Pageable pageable);
    Member saveMember(Member member);
    Member getMemberById(Long id);
}
