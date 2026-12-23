package com.green.board.menus.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.green.board.menus.dto.MenuDto;
import com.green.board.menus.mapper.MenuMapper;

@Controller
public class MenuController {
		@Autowired
	private MenuMapper menuMapper;
	
	
	@RequestMapping("/Menus/List")
	public String list(Model model) {
		//데이터 목록 조회
		List<MenuDto> menuList = menuMapper.getMenuList();
		//JSP 파일에 담을 자료를 만들어야함
		model.addAttribute("menuList",menuList);
		
		return "/menus/list";
	}
	
	@RequestMapping("/Menus/WriteForm")
	public String writeForm() {
		return "/menus/write";
	}
	@RequestMapping("/Menus/Write")
	public String write(MenuDto menuDto ) {
		System.out.println(menuDto);
		menuMapper.insertMenu(menuDto);
		return "redirect:/Menus/List";
	}
//	public String write(String menu_id,String menu_name, int menu_seq) {
//		System.out.println(menu_id);
//		System.out.println(menu_name);
//		System.out.println(menu_seq);
//		return "menus/list";
//	}
}
