package com.office.ex.member;

public class MemberDto {
	
	private String m_id;
	private String m_pw;
	private String m_mail;
	private String m_phone;
	
	public String getM_id() {
		return m_id;
	}
	public void setM_id(String m_id) {
		this.m_id = m_id;
	}
	public String getM_pw() {
		return m_pw;
	}
	public void setM_pw(String m_pw) {
		this.m_pw = m_pw;
	}
	public String getM_mail() {
		return m_mail;
	}
	public void setM_mail(String m_mail) {
		this.m_mail = m_mail;
	}
	public String getM_phone() {
		return m_phone;
	}
	public void setM_phone(String m_phone) {
		this.m_phone = m_phone;
	}
	
	
	public void insertNewMember(MemberDto memberDto) {
		System.out.println(m_id);
		System.out.println(m_pw);
		System.out.println(m_mail);
		System.out.println(m_phone);
		
	}
	
	
	
	
	
	
	
	
}
