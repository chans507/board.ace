package com.ezen.control;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ezen.service.*;
import com.ezen.vo.*;

@Controller
public class TestControl 
{
	@Autowired
	UserService userService;
	
	@Autowired
	BoardService boardService;
	
	@RequestMapping(value = "/test.do")
	@ResponseBody
	public String Test()
	{
		SearchVO vo = new SearchVO();
		vo.setPageno(2);
		vo.setKind("J");
		vo.setKeyword("100");
		
		int total = boardService.GetTotal(vo);
		System.out.println(total);
		
		List<BoardVO> list = boardService.GetList(vo);
		for(BoardVO v : list)
		{
			System.out.println("no:" + v.getNo());
			System.out.println("title" + v.getTitle());
			System.out.println("-----------------------");
		}
		
		return "OK";
	}
	


}
