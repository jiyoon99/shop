package com.shop.entity;

import com.shop.constant.Role;
import com.shop.dto.MemberFormDto;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.persistence.*;

@Entity
@Table(name = "member")
@Getter
@Setter
@ToString
public class Member extends BaseEntity{
    @Id
    @Column(name = "member_id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    private String address1;
    private String address2;
    private String address3;
    private String address4;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String telNumber;
    private String userid;
    public static Member createMember(MemberFormDto memberFormDto,
                                      PasswordEncoder passwordEncoder){
        Member member = new Member();
        member.setName(memberFormDto.getName());
        member.setEmail(memberFormDto.getEmail());
        member.setAddress1(memberFormDto.getAddress1());
        member.setAddress2(memberFormDto.getAddress2());
        member.setAddress3(memberFormDto.getAddress3());
        member.setAddress4(memberFormDto.getAddress4());
        member.setUserid(memberFormDto.getUserid());
        //passwordEncoder.encode -> 암호화
        String password = passwordEncoder.encode(memberFormDto.getPassword());
        member.setPassword(password);
        member.setRole(Role.ADMIN);
        member.setTelNumber(memberFormDto.getTelNumber());
        return member;
    }
    public void  updatemember(MemberFormDto memberFormDto, PasswordEncoder passwordEncoder){
        this.name = memberFormDto.getName();
        this.address1=memberFormDto.getAddress1();
        this.address2=memberFormDto.getAddress2();
        this.address3=memberFormDto.getAddress3();
        this.address4=memberFormDto.getAddress4();
        String password = passwordEncoder.encode(memberFormDto.getPassword());
        this.password=password;
        this.telNumber=memberFormDto.getTelNumber();
    }
}
