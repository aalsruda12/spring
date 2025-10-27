package com.example.basic.chap01;

import com.example.basic.chap01.command.ReqVO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@Controller//com.example.basic 패키지 아레에 있는 이 어노테이션이 붙어있는 파일들을 자동으로 객체로 생성해줌
@RequestMapping("/chap01")
public class RequestController {

//    @RequestMapping("/hello")
//    @RequestMapping("/chap01/ex01")
    @RequestMapping("/ex01")
    public String req_ex01(){
        System.out.println("컨트롤러 타고 나감");
        return "chap01/ex01";
    }

//    //basic01 요청 - 어노테이션에서 2개이상의 속성을 사용하려면, 키를 붙여주면 됩니다.
//    //메서드 방식을 지정하지 않으면 둘다 허용시킬 수 있음
//    //get요청만 허용됨.
//    @RequestMapping(value = "/basic01", method= RequestMethod.GET) //ctrl + p : 속성볼수있음.
    @GetMapping("/basic01")
    public String basic01(){
        System.out.println("basic01메서드 동작됨!");
        return null;
    }

    //post요청만 허용함
//    @RequestMapping(value ="/basic02" , method = RequestMethod.POST)
    @PostMapping("/basic02")
    public String basic02(){
        System.out.println("basic02메서드 동작됨");
        return null ;
    }
//

//    //각 요청을 집합으로 묶어서 사용할 수 있음
//    //두가지 요청 다 동시에 받는게 가능해짐
//    @RequestMapping({"/basic01","basic02","생략...."})
//    public void basic(){
//        System.out.println("basic~basic02 요청처리");
//
//    }

    //---------------------------------------------------------------

//    @GetMapping("/ex02") //void형으로 하게되면, 들어오는 경로가 즉 나가는 경로가 됨
//    public void ex02(){}

    @GetMapping("/ex02")
    public String ex02(){
        return "chap01/ex02";
    }

    @GetMapping("/redirect")
    public String redirect(){
//        return "chap01/ex01"; //기본이동은 forward방식을 따라가게된다
        return "redirect:/chap01/ex01"; //다시 컨트롤러를 태워나갈 때 사용 (ex- 게시글에서 데이터 들고 나갈 때)
    }
    @GetMapping("/redirect2")
    public String redirect2(){
        return "redirect:/";
    }

    //-------------------------------------------------

//    //파라미터받기1_
//    @PostMapping("/param")
//    public String param01(HttpServletRequest request){
//
//        String id = request.getParameter("id");
//        String pw = request.getParameter("pw");
//        String name = request.getParameter("name");
//        String [] inter = request.getParameterValues("inter");
//
//        System.out.println(id + "," +  pw + "," + name + "," + Arrays.toString(inter));
//
//
//        return "chap01/ex02_ok"; //결과화면
//    }

    //파라미터 받기2
//    //RequestParam은 반드시 화면에서 데이터를 넘겨야하는데, 넘기지 않더라도 허용하려면 required옵션을 씁니다.
//    //defaultValue는 값이 넘어오지 않을 때 기본값을 지정해줌.
//    @PostMapping("/param")
//    public String param01(@RequestParam("id") String id ,
//                          @RequestParam("pw") String pw,
//                          @RequestParam("name") String name,
//                          @RequestParam(value = "inter" , required = false , defaultValue = "기본값" )String[] arr){
//defaultValue
//
//        System.out.println(id + "," +  pw + "," + name + "," + Arrays.toString(arr));
//
//        System.out.println(arr[0]);
//
//
//        return "chap01/ex02_ok"; //결과화면
//    }


//    //파라미터 받기3 : VO객체 사용
//    @PostMapping("/param")
//    public String param01(ReqVO vo){
//
//        System.out.println(vo.toString());
//        return "chap01/ex02_ok";
//    }
    @RequestMapping("/quiz01")
    public String quiz01(){
        return "chap01/quiz01"; //결과화면

    }
    @PostMapping("/login")
    public String login(ReqVO vo){

        String id = vo.getId();
        String pw = vo.getPw();

        if(id.equals("abc123") && pw.equals("xxx123")){ // && 조건식 : 둘다 조건값에 맞아야 ok 페이지로 넘어가고
            return "chap01/quiz01_ok";
        }else {
            return "chap01/quiz01_no"; // 둘중에 하나라도 틀리면 해당 페이지 실행
        }
    }

//    @PostMapping("/login") //로그인창
//    public String login(@RequestParam("id")  String id,
//                            @RequestParam("pw") String pw){
//
//        return "chap01/quiz01_ok";
//}



}
