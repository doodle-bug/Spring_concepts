package com.fr3nzy.SpringBootWeb1;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
//telling the spring that this is the controller
// it expects you to return your view technology

public class HomeController {

    @RequestMapping("/")
//    mapping a url for the home to be called
    public String home(){
        return "index";
    }

    @RequestMapping("add")
//    public String add(HttpServletRequest req, HttpSession session){

//        int num1 = Integer.parseInt(req.getParameter("num1"));
//        int num2 = Integer.parseInt(req.getParameter("num2"));

//    public String add(@RequestParam("num1") int num, int num2, HttpSession session){
    public ModelAndView add(@RequestParam("num1") int num1,@RequestParam("num2") int num2, ModelAndView mv){
        int result = num1+num2;

//        session.setAttribute("result", result);
        mv.addObject("result", result);
        mv.setViewName("result");

        return mv;
    }

    @RequestMapping("addAlien")
    public String addAlien(Alien alien) {
//        Alien alien = new Alien();
//        alien.setAid(aid);
//        alien.setAname(aname);

//        session.setAttribute("result", result);
//        mv.addObject("alien", alien);
        return "result";

//        return mv;
    }

    @ModelAttribute("course")
    public String courseName(){
        return "Java";
    }
}
