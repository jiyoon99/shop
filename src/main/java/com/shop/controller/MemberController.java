package com.shop.controller;

import com.shop.dto.MemberFormDto;
import com.shop.entity.Member;
import com.shop.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.security.Principal;

@RequestMapping("/members")
@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;
    private final PasswordEncoder passwordEncoder;

    @GetMapping(value = "/new") // /members/new
    public String memberForm(Model model){
        model.addAttribute("memberFormDto",new MemberFormDto());
        return "member/memberForm";
    }
    @PostMapping(value= "/new")
    public String memberForm(@Valid MemberFormDto memberFormDto, BindingResult bindingResult, Model model){
        //유효성 문제 발생시 실행
        if(bindingResult.hasErrors()){
            return "member/memberForm";
        }
        try{
            Member member = Member.createMember(memberFormDto,passwordEncoder);
            memberService.saveMember(member);
        }catch (IllegalStateException e){ //이미 가입된 회원입니다.
            model.addAttribute("errorMessage", e.getMessage());
            return "member/memberForm";
        }
        return "redirect:/"; //메인화면 출력
    }

    @GetMapping(value = "/login")
    public String loginMember(){
        return "/member/memberLoginForm";
    }

    @GetMapping(value = "login/error")
    public String loginError(Model model){
        model.addAttribute("loginErrorMsg","아이디 또는 비밀번호를 확인해주세요");
        return "/member/memberLoginForm";
    }
    @PostMapping(value = "/idCheck/{userid}")
    @ResponseBody
    public int checkDuplicateId(@PathVariable("userid") String userid){
        System.out.println(userid);
        int result = memberService.findByUserid(userid);
        return result;
    }
    @GetMapping(value = "/memberupdate")
    public String memberupdate(Model model , Principal principal){
        MemberFormDto memberFormDto= memberService.getmember(principal.getName());
        model.addAttribute("memberupdate",memberFormDto);
        return "member/memberupdate";
    }
    @PostMapping(value = "/memberupdate")
    public String memberupdate(MemberFormDto memberupdate){
        memberService.memberupdate(memberupdate,passwordEncoder);
        return "redirect:/";
    }
}
