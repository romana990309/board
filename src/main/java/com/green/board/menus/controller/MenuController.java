package com.green.board.menus.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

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
	@RequestMapping("/Menus/Delete")
	public String delete(String menu_id) {
		
		MenuDto menuDto =new MenuDto(menu_id,null,0);
		
		menuMapper.deleteMenu(menuDto);
		return "redirect:/Menus/List";
	}
	@RequestMapping("/Menus/UpdateForm")
	public ModelAndView updateform(String menu_id) {
		MenuDto menuDto =new MenuDto(menu_id,null,0);//넘겨줄 값
		MenuDto menu= menuMapper.getMenu(menuDto);// menu : 조회된 메뉴
		
		ModelAndView mv = new ModelAndView();
		mv.addObject("menu",menu);
		mv.setViewName("menus/update");
		
		return mv;
	}
	@RequestMapping("/Menus/Update")
	public ModelAndView update(MenuDto menuDto) {
		menuMapper.updateMenu(menuDto);
		
		ModelAndView mv =new ModelAndView();
		mv.setViewName("redirect:/Menus/List");
		return mv;
	}
	@RequestMapping("/Menus/WriteForm2")
	public ModelAndView writeForm2() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("menus/write2");
		return mv;
	}
	@RequestMapping("/Menus/Write2")
	public ModelAndView write2(String menu_name) {
		MenuDto menuDto = new MenuDto(null, menu_name, 0);
		menuMapper.insertMenu2( menuDto );
		
		ModelAndView mv =new ModelAndView();
		mv.setViewName("redirect:/Menus/List");
		return mv;
	}
}
