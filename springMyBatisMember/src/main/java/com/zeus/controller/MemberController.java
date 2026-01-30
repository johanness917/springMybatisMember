package com.zeus.controller;

import java.util.List;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.zeus.domain.Member;
import com.zeus.service.MemberService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@MapperScan(basePackages = "com.zeus.mapper")
@RequestMapping("/member")
public class MemberController {
	@Autowired
	private MemberService memberService;

	@GetMapping("/insertForm")
	public String memberInsertForm(Model model) {
		return "member/insertForm";
	}

	@PostMapping("/insert")
	public String memberInsert(Member member, Model model) {
		log.info("insert member=" + member.toString());
		try {
			int count = memberService.register(member);
			if (count > 0) {
				model.addAttribute("message", "%s 님의 회원 등록 성공".formatted(member.getName()));
				return "member/success";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		model.addAttribute("message", "%s 님 등록 실패.".formatted(member.getName()));
		return "member/failed";
	}

	@GetMapping("/memberList") // 오타 수정
	public String memberList(Model model) {
		log.info("memberList");
		try {
			List<Member> memberList = memberService.list();
			model.addAttribute("memberList", memberList); // 이름 일치 시킴
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "member/memberList"; // 실제 파일명과 매칭
	}

	@GetMapping("/detail")
	public String memberDetail(Member member, Model model) {
		log.info("Detail request for member: " + member.toString());
		try {
			Member m = memberService.read(member);
			if (m == null) {
				model.addAttribute("message", "%d 님의 상세정보가 없습니다.".formatted(member.getNo()));
				return "member/failed";
			}
			model.addAttribute("member", m);
		} catch (Exception e) {
			log.error("Error fetching member detail: ", e);
			model.addAttribute("message", "데이터를 가져오는 중 오류가 발생했습니다.");
			return "member/failed";
		}
		return "member/detail";
	}

	@GetMapping("/updateForm") // 오타 수정
	public String memberUpdateForm(Member m, Model model) {
		log.info("UpdateForm =" + m.toString());
		try {
			Member member = memberService.read(m);
			if (member == null) {
				model.addAttribute("message", "%d 님의 정보가 없습니다.".formatted(member.getNo()));
				return "member/failed";
			}
			model.addAttribute("member", member);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "member/updateForm"; // 실제 파일명과 매칭
	}

	@PostMapping("/update")
	public String memberUpdate(Member m, Model model) {
		log.info("Update member=" + m.toString());
		try {
			int count = memberService.update(m);

			// count가 1이면 성공, 0이면 수정된 행이 없으므로 실패입니다.
			if (count > 0) {
				model.addAttribute("message", "%s님의 회원수정성공".formatted(m.getName()));
				return "member/success";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		model.addAttribute("message", "%s님의 회원수정실패".formatted(m.getName()));
		return "member/failed";
	}

	@GetMapping("/delete")
	public String memberDelete(Member member, Model model) {
		log.info("memberDelete member=" + member.toString());

		try {
			int count = memberService.delete(member);
			if (count > 0) {
				model.addAttribute("message", "%s님의 회원탈퇴".formatted(member.getName()));
				return "member/success";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		model.addAttribute("message", "%s님의 회원탈퇴실패".formatted(member.getName()));
		return "member/failed";
	}

	@GetMapping("/search")
	public String boardSearch(Member member, Model model) {
	    // 1. 객체 참조 수정: 클래스명(Member)이 아니라 파라미터 변수명(member)을 써야 합니다.
	    log.info("boardSearch member: " + member.toString());
	    
	    try {
	        // 2. 서비스 호출 및 결과 저장
	        List<Member> memberList = memberService.search(member);
	        
	        // 3. 모델에 결과 담기
	        model.addAttribute("memberList", memberList);
	    } catch (Exception e) {
	        log.error("검색 중 오류 발생: " + e.getMessage());
	        e.printStackTrace();
	    }
	    
	    // 4. 이동할 JSP 경로 (이미 스타일을 입힌 리스트 페이지로 반환)
	    return "member/memberList"; 
	}
}
