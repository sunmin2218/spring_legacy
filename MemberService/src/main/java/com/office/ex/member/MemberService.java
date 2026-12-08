package com.office.ex.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

@Service
public class MemberService {
	
	@Autowired
	public void signUpConfirm(MemberDto memberDto) {
//		System.out.println(memberDto.getM_id());
//		System.out.println(memberDto.getM_pw());
//		System.out.println(memberDto.getM_mail());
//		System.out.println(memberDto.getM_phone());
		
		memberDto.insertNewMember(memberDto);
		
	}
	
	// 회원로그인
	@RequestMapping("/signin")
	public String signin() {
		
		return "sign_in";
		
	}

	public void signInConfirm() {
		
		
		
	}

	
	

}