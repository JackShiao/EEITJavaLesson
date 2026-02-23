package com.example.spring04.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.spring04.entity.Member;
import com.example.spring04.entity.Profile;
import com.example.spring04.repo.MemberRepo;
import com.example.spring04.repo.ProfileRepo;
import com.example.spring04.util.BCrypt;

@Service
public class MemberService {
    @Autowired
    private MemberRepo memberRepo;
    @Autowired
    private ProfileRepo profileRepo;

    @Transactional
    public Member save(Member member, Profile profile) {
        member.setPasswd(BCrypt.hashpw(member.getPasswd(), BCrypt.gensalt()));
        member.setPorfile(profile);
        return memberRepo.save(member);
    }

    @Transactional
    public Profile setProfile2Member(Profile profile, Long memberId) {
        Member member = memberRepo.findById(memberId).orElse(null);
        if (member != null) {
            Profile p = member.getProfile();
            if (p != null) {
                profile.setId(p.getId());
            }
            member.setPorfile(profile);
            Member save = memberRepo.save(member);
            return save.getProfile();
        }
        return null;
    }

    public Member findMemberById(Long memberId) {
        return memberRepo.findById(memberId).orElse(null);
    }

    public Member deleteMemberById(Long memberId) {
        Member member = memberRepo.findById(memberId).orElse(null);
        if (member != null) {
            memberRepo.deleteById(memberId);
        }
        return member;
    }
}
