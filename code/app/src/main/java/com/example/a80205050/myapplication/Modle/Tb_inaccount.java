package com.example.a80205050.myapplication.Modle;

//收入的实体信息类
public class Tb_inaccount {
    private int _id;//存储的收入编号
    private double money;//收入金额
    private String time;//存储收入的时间、
    private String type;//存储收入的类别
    private String handler;//存储收入的付款方
    private String mark;//存储收入的备注

    public Tb_inaccount() {
    }

    public Tb_inaccount(int _id, double money, String time, String type, String handler, String mark) {
        this._id = _id;
        this.money = money;
        this.time = time;
        this.type = type;
        this.handler = handler;
        this.mark = mark;
    }

    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getHandler() {
        return handler;
    }

    public void setHandler(String handler) {
        this.handler = handler;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }
}
