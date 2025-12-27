package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Override
    public List<Member> getMembers(Pageable pageable) {
        Page<Member> page = memberRepository.findAll(pageable);
        return page.getContent();
    }
    
    @Override
    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }
    
    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElse(null);
    }
}
