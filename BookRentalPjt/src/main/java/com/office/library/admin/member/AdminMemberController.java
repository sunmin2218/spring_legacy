package com.office.library.admin.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value="/admin/member")
public class AdminMemberController {
	
//	@Autowired
	final private AdminMemberService adminMemberService;
	
	@Autowired
	public AdminMemberController(AdminMemberService adminMemberService) {
		this.adminMemberService = adminMemberService;
	}
	
	final private String CLASS_NAME = "[AdminMemberController] ";
	
	/*
	 * 회원가입양식
	 */ // 이거 GET 은 생략 가능, 밸류값만 남은 상태에선 밸류도 생략 가능, 
//	@RequestMapping(value="/createAccountForm", method=RequestMethod.GET)
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		System.out.println(CLASS_NAME.concat("createAccountForm()"));
		
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
	}
	
	// 회원가입확인
	// 포스트에선 밸류와 메서드 모두 명시 해야 한다
	// 그리고 이걸 압축한 어노테이션이 포스트맵핑 과 겟매핑 이다
	// 그래서 이젠 리퀘스트맵핑은 컨트롤러 맨 위에 공통된 것들 명시할 때 말곤 잘 안쓰인다
//	@RequestMapping(value="/createAccountConfirm", method=RequestMethod.POST)
	@PostMapping("/createAccountConfirm")
	public String createAccountConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		String nextPage = "admin/member/create_account_ok";
		
		int result = adminMemberService.createAccountConfirm(adminMemberDto);
		if (result <= AdminMemberService.ADMIN_ACCOUNT_ALREADY_EXIST) {
			nextPage = "admin/member/create_account_ng";
		}
		
		return nextPage;
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
