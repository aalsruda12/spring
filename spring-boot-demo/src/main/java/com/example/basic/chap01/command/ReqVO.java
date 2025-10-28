package com.example.basic.chap01.command;

import java.util.ArrayList;


//VO(value object) = 값을 저장하는 용도의 클래스
public class ReqVO {
    //멤버변수는 은닉, getter, setter를 생성함
    private String id;
    private String pw;
    private String name;
    private ArrayList<String> inter;

    @Override
    public String toString() {
        return "ReqVO{" +
                "id='" + id + '\'' +
                ", pw='" + pw + '\'' +
                ", name='" + name + '\'' +
                ", inter=" + inter +
                ", email='" + email + '\'' +
                ", agree='" + agree + '\'' +
                '}';
    }

    private String email;
    private String agree;

    public String getAgree() {
        return agree;
    }

    public void setAgree(String agree) {
        this.agree = agree;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }






    //2. 생성자는 기본생성자, 멤버변수 개수만한 생성자
    public ReqVO(){}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPw() {
        return pw;
    }

    public void setPw(String pw) {
        this.pw = pw;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<String> getInter() {
        return inter;
    }

    public void setInter(ArrayList<String> inter) {
        this.inter = inter;
    }


    public ReqVO(String id, String pw, String name, ArrayList<String> inter) {
        this.id = id;
        this.pw = pw;
        this.name = name;
        this.inter = inter;
        this.email = email;
        this.agree = agree;

    }


}
