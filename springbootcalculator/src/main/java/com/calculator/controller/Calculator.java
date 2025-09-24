package com.calculator.controller;

import com.calculator.SpringbootcalculatorApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class Calculator 
{

	@RequestMapping("/")
	public String homePage()
	{
		return "home";
	}
	@RequestMapping("/savediv")
	public String div(@RequestParam("firstnumber")int firstnumber,
			@RequestParam("secondnumber")int secondnumber,Model m) 
	{
		int div=firstnumber/secondnumber;
		
		System.out.println("Division: " +div);
		m.addAttribute("result", div);
		
		return "success";
	}
	
	@RequestMapping("/div")
	public String division()
	{
		return "div";
	}
	
	@RequestMapping("/saveadd")
	public String add(@RequestParam("firstnumber")int firstnumber,
			@RequestParam("secondnumber")int secondnumber,Model m)
	{
		int add=firstnumber+secondnumber;
		
		System.out.println("Addition: " +add);
		
		m.addAttribute("Addition", add);
		
		return "success";
		
	}
	
	@RequestMapping("/add")
	public String addition()
	{
		return "add";
	}
	
	@RequestMapping("/savesub")
	public String sub(@RequestParam("firstnumber")int firstnumber,
			@RequestParam("secondnumber")int secondnumber,Model m)
	{
		int sub = firstnumber - secondnumber;
		
		System.out.println("Subtraction: " +sub);
		
		m.addAttribute("Subtraction", sub);
		
		return "success";
	}
	@RequestMapping("/sub")
	public String subtraction()
	{	
		return "sub";
	}
	
	@RequestMapping("/savemul")
	public String mul(@RequestParam("firstnumber")int firstnumber,
			@RequestParam("secondnumber")int secondnumber,Model m)
	{
		int mul = firstnumber + secondnumber;
		
		System.out.println("Multiplication: " +mul);
		
		m.addAttribute("Multiplication", mul);
		
		return "success";
	}
	@RequestMapping("/mul")
	public String multiplication()
	{	
		return "mul";
	}
}
