package com.cdgn.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.cdgn.model.Employee;
import com.cdgn.service.EmployeeService;

import jakarta.servlet.http.HttpSession;
@Controller
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	
	@RequestMapping("/home")
	public String getIndex() {
		return "index";
	}
	@RequestMapping("/register")
	public String registerEmployee() {
		return "register";
	}
	
	@RequestMapping("/loginpage")
	public String loginPage() {
		return "login";
	}
	
	@RequestMapping("/updateemp")
	public String editEmployee() {
		return "editemp";
	}
	@RequestMapping("/aboutuspage")
	public String aboutUs(){
		return "aboutus";
	}
	@RequestMapping("/contactuspage")
	public String contactUs(){
		return "contactus";
	}
	@RequestMapping("/adminpage")
	public String adminPage() {
		return "admin";
	}
	
	@RequestMapping("/searchemployee")
	public String searchEmployee() {
		return "search";
	}
	
	
	@RequestMapping("/saveuser")
	public ModelAndView saveEmployee(@ModelAttribute Employee employee) {
		Employee emp = service.saveEmployee(employee);
		ModelAndView mav = new ModelAndView("register");
		if(emp != null) {
			mav.addObject("status","Employee registered successfully.....");
			return mav;
		}
		else {
			mav.addObject("status","Transaction failed");
			return mav;
		}
	}
	@RequestMapping("/emplogin")
	public ModelAndView login(@RequestParam String email,@RequestParam String password, HttpSession session) {
		if(email.equals("admin@cdgn.com")&&password.equals("admin@cg")) {
			session.setAttribute("email",email);
			ModelAndView mav = new ModelAndView("admin");
			return mav;
		}
		else {
			//boolean status = service.login(email,password);
		Employee employee=	service.findByEmailAndPassword(email,password);
			if(employee!=null) {
				session.setAttribute("email", email);
				ModelAndView mav = new ModelAndView("userprofile");
				mav.addObject("employee",employee);
				return mav;
			}
			else {
				ModelAndView mav = new ModelAndView("login");
				mav.addObject("status","Invalid Credentials..please try again");
				return mav;
			}
		}
	}
	@RequestMapping("/findAll")
	public ModelAndView viewAll() {
		java.util.List<Employee> list=service.findAll();
		ModelAndView mav=new ModelAndView("viewemps");
		mav.addObject("emplist",list);
		return mav;
		
		
	}
	@RequestMapping("/delete")
	public ModelAndView deleteById(@RequestParam int id) {
		service.deleteById(id);
		ModelAndView mav=new ModelAndView("redirect:/findAll");
		return mav;
		
	}
	
	@RequestMapping("/edituser")
	public ModelAndView updateEmployee(@ModelAttribute Employee employee) {
		Employee emp = service.saveEmployee(employee);
		ModelAndView mav = new ModelAndView("redirect:/findAll");
			return mav;
		}
		
	@RequestMapping("/search")
	public ModelAndView findEmployee(@RequestParam int id) {
		Employee employee=service.findEmployee(id);
		if(employee!=null) {
		ModelAndView mav=new ModelAndView("viewemp");
		mav.addObject("employee",employee);
		return mav;
		}
		else {
			ModelAndView mav=new ModelAndView("search");
			mav.addObject("status","Invalid Id");
			return mav;
		}
		
	}
	
	@RequestMapping("/emplogout")
	public  String logoutPage(HttpSession session) {
		session.invalidate();
		return "index" ;
		
	}
	
	
	
	
}