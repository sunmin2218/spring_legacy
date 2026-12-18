package com.office.library.admin.member;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping(value="/admin/member")
public class AdminMemberController {
	
//	@Autowired
	final private IAdminMemberService adminMemberService;
	
	@Autowired
	public AdminMemberController(IAdminMemberService iAdminMemberService) {
		this.adminMemberService = iAdminMemberService;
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
	
	
	/*
	 * 로그인 양식
	 */
	@GetMapping("/loginForm")
	public String loginForm() {
		System.out.println(CLASS_NAME.concat("loginForm()"));
		
		String nextPage = "/admin/member/login_form";
		
		return nextPage;
	}
	
	/*
	 * 로그인 확인
	 */
	@PostMapping("/loginConfirm")
	public String loginConfirm(AdminMemberDto adminMemberDto, HttpSession session) {
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		String nextPage = "/admin/member/login_ok";
		
		String a_m_id = adminMemberService.loginConfirm(adminMemberDto);
		
		if (a_m_id == null) {
			nextPage = "/admin/member/login_ng";
		} else {
			session.setAttribute("signInedAdminMemberID", a_m_id);
			session.setMaxInactiveInterval(60 * 30);
			
		}
		
		return nextPage;
	}
	
	/*
	 * 로그아웃
	 */
	@GetMapping("/logoutConfirm")
	public String logoutConfirm(HttpSession session) {
		System.out.println(CLASS_NAME.concat("logoutConfirm()"));
		
		String nextPage = "redirect:/admin";
		
		session.invalidate();
		
		return nextPage;
	}
	
	/*
	 * 관리자목록
	 */
//	@GetMapping("/listupAdmin")
//	public String listuipAdmin(Model model) {
//		System.out.println(CLASS_NAME.concat("listupAdmin()"));
//		
//		String nextPage = "admin/member/listup_admins";
//		
//		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
//		
//		model.addAttribute("adminMemberDtos", adminMemberDtos);
//		
//		return nextPage;
//	}  
	// 이건 모델을 이용하는 방식
	// 아래는 ModelAndView 를 이용하는 방식
	// Model : 서버에서 클라이언트로 데이터만 전송할 때
	// ModelAndView : 서버에서 클라이언트로 데이터랑 뷰까지 담당할 때
	
	@GetMapping("/listupAdmin")
	public ModelAndView listuipAdmin(HttpSession session) {
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		String nextPage = "admin/member/listup_admins";
		
		ModelAndView modelAndView = new ModelAndView();
		
		Object object = session.getAttribute("signInedAdminMemberID");
		if (object == null) {
			modelAndView.setViewName("redirect:/admin/member/loginForm");
			return modelAndView;
		}
		
		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
		
		modelAndView.setViewName(nextPage);
		modelAndView.addObject("adminMemberDtos", adminMemberDtos);
		
		return modelAndView;
	}
	
	@GetMapping("/setAdminApproval")
	public String setAdminApproval(@RequestParam("a_m_no") int a_m_no,
			HttpSession session) {
		System.out.println(CLASS_NAME.concat("setAdminApproval()"));
		
		String nextPage = "redirect:/admin/member/listupAdmin";
		
		Object obj = session.getAttribute("signInedAdminMemberID");
		if (obj == null) {
			nextPage = "redirect:/admin/member/loginForm";
			return nextPage;
		}
		
		adminMemberService.setAdminApproval(a_m_no);
				
		return nextPage;
	}
	
	
	/*
	 * 계정 수정 양식
	 */
	@GetMapping("/modifyAccountForm")
	public String modifyAccountForm(HttpSession session, Model model) {
		System.out.println(CLASS_NAME.concat("modifyAccountForm()"));
		
		String nextPage = "admin/member/modify_account_form";
		
		Object object = session.getAttribute("signInedAdminMemberID");
		if (object == null) {
			return "redirect:/admin/member/loginForm";
		}
		
		AdminMemberDto signInedAdminMemberDto = 
				adminMemberService.modifyAccountForm(String.valueOf(object));
		
		model.addAttribute("signInedAdminMemberDto", signInedAdminMemberDto);
		
		return nextPage;
	}
	
	/*
	 * 계정 수정 확인
	 */
	@PostMapping("/modifyAccountConfirm")
	public String modifyAccountConfirm(AdminMemberDto adminMemberDto) {
		
		System.out.println(CLASS_NAME.concat("modifyAccountConfirm()"));
		
		String nextPage = "admin/member/modify_account_ok";
		
		int result = adminMemberService.modifyAccountConfirm(adminMemberDto);
		
		if (result <= 0) {
			nextPage = "admin/member/modify_account_ng";
		}
		
		return nextPage;
		
	}
	
	
	/*
	 * 비밀번호 찾기
	 */
	@GetMapping("/findPasswordForm")
	public String findPasswordForm() {
		
		System.out.println(CLASS_NAME.concat("findPasswordForm()"));
		
		String nextPage = "admin/member/find_password_form";
		
		return nextPage;
	
	}
	
	/*
	 * 비밀번호 찾기 확인
	 */
	@PostMapping("/findPasswordConfirm")
	public String findPasswordConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("findPasswordConfirm()"));
		
		String nextPage = "admin/member/find_password_ok";
		
		int result = adminMemberService.findPasswordConfirm(adminMemberDto);
		
		if (result <= 0) {
			nextPage = "admin/member/find_password_ng";
		}
		
		return nextPage;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
