package com.example.basic.chap02;

import com.example.basic.chap01.command.ReqVO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Date;

@Controller
@RequestMapping("/chap02")
public class ResponseController {

    @GetMapping("/ex01")
    public String ex01(){
        //ex01화면을 띄워주는
        return "chap02/ex01";
    }

    //ex02페이지로 넘어가게되는 화면 구성
    @GetMapping("ex02")
    public String ex02(Model model){
        //(키,값)
        model.addAttribute("msg","hello world");
        model.addAttribute("date", new Date());
        model.addAttribute("name", "홍길동");
        
        return "chap02/ex02";
    }

    //ex03에 대한 요청란
    //데이터를 넘기는 방법 중 하나 : modelandview 사용.
    @GetMapping("/ex03")
    public ModelAndView ex03(){
        ModelAndView mv = new ModelAndView();
        mv.setViewName("chap02/ex03");//뷰의 정보지정
        mv.addObject("msg","안녕하세요!");// (키,value) 데이터에 대한 정보

        return  mv;

    }

    //ex04
    @GetMapping("/ex04")
    public String ex04(@ModelAttribute("id") String id){
        //id를 받아서, 다음 화면에 id를 전달
        return "chap02/ex04";

    }

    //ex05
    @PostMapping("/ex05")
    public String ex05(@ModelAttribute("info") ReqVO vo ){

        //화면에서 넘어온 값은 vo받아서 맵핑하고 info라는 이름으로 다음 화면으로 전달해준다.
        return "chap02/ex05";
    }

    //리다이렉트 어트리뷰트
    //로그인 화면처리 먼저 해줌
    @GetMapping("/login")
    public String login(){
        return "chap02/login";
    }

    @PostMapping("loginForm")
    public String loginForm(ReqVO vo , RedirectAttributes ra ){

        //id와 pw가 같으면 로그인 성공이라고 가정
        String id = vo.getId();
        String pw = vo.getPw();
        if(id.equals(pw)) {
            return "chap02/login_ok";
        }else{
            //실패시에 메세지를 보내고 싶으면? (Model활용)
            //리다이렉트 시에는 데이터를 보내지 못함
            //근데!, 스프링에서는 라이렉트시 1회성 데이터를 보내는 방법을 제공함.
           ra.addFlashAttribute("msg" , "아이디와 비밀번호를 확인하세요.");

            return "redirect:/chap02/login";
        }
    }







    






}
