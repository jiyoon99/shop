package com.shop.service;

import com.shop.dto.MemberFormDto;
import com.shop.entity.Member;
import com.shop.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // 나 서비스다.
@Transactional // 트랜젝션설정 : 성공을하면 그대로 적용 실패하면 롤백
@RequiredArgsConstructor // final 또는 @NonNull 명령어가 붙으면 객체를 자동 붙혀줍니다.
public class MemberService implements UserDetailsService {
    private final MemberRepository memberRepository;

    public Member saveMember(Member member) {
        validateDuplicateMember(member);
        return memberRepository.save(member); // 데이터베이스에 저장을 하라는 명령
    }
    private void validateDuplicateMember(Member member) {
        Member findMember = memberRepository.findByUserid(member.getUserid());
        if (findMember != null) {
            throw new IllegalStateException("이미 가입된 회원입니다.");
        }
    }

    @Override
    public UserDetails loadUserByUsername(String userid) throws UsernameNotFoundException {
        Member member = memberRepository.findByUserid(userid);

        if(member == null){
            throw new UsernameNotFoundException(userid);
        }

        return User.builder().username(member.getUserid())
                .password(member.getPassword())
                .roles(member.getRole().toString())
                .build();
    }
    @Transactional
    public int findByUserid(String userid){
        Member member = memberRepository.findByUserid(userid);
        if (member == null){
            System.out.println("동일한 아이디 없음");
            return 1;
        }
        else {
            System.out.println("동일한 아이디 있음");
            return 0;
        }
    }

    public MemberFormDto getmember(String userid) {
        Member member=memberRepository.findByUserid(userid);
        MemberFormDto memberFormDto = MemberFormDto.of(member);
        return memberFormDto;
    }
    public void memberupdate(MemberFormDto memberFormDto, PasswordEncoder passwordEncoder){
        Member member = memberRepository.findByUserid(memberFormDto.getUserid());
        member.updatemember(memberFormDto,passwordEncoder);
    }
}
