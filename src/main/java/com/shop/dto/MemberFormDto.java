package com.shop.dto;

import com.shop.entity.Member;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;
import org.modelmapper.ModelMapper;
import org.springframework.ui.Model;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

@Getter
@Setter
public class MemberFormDto {
    @NotBlank(message = "이름은 필수 입력 값입니다.")
    private String name;
    @NotEmpty(message = "아이디를 입력해주세요")
    private String userid;
    @NotEmpty(message = "이메일은 필수 입력 값입니다.")
    @Email(message = "이메일 형식으로 입력해주세요.")
    private String email;
    @NotEmpty(message = "비밀번호는 필수 입력 값입니다.")
    @Length(min = 8, max = 16, message = "비밀전호는 8자 이상, 16자 이하로 입력해주세요.")
    private String password;
    @NotEmpty(message = "주소는 필수 입력 값입니다.")
    private String address1;
    @NotEmpty(message = "주소는 필수 입력 값입니다.")
    private String address2;
    @NotEmpty(message = "주소는 필수 입력 값입니다.")
    private String address3;
    private String address4;
    @NotEmpty(message = "전화번호는 필수 입력 값입니다.")
    @Length(min = 3, max = 20, message = "전화번호는 3자 이상, 20자 이하로 입력해주세요.")
    private String telNumber;
    private static ModelMapper modelMapper = new ModelMapper();
    public static MemberFormDto of(Member member){
        return modelMapper.map(member, MemberFormDto.class);
    }
}
