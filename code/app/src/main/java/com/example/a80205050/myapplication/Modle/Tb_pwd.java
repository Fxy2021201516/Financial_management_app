package com.example.a80205050.myapplication.Modle;


//表示密码的实体类
public class Tb_pwd {
    private String password;//用户密码
    public Tb_pwd(){//默认的构造函数
        super();
    }
    public Tb_pwd(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
