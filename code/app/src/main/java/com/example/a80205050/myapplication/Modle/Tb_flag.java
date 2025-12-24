package com.example.a80205050.myapplication.Modle;


//便签的实体类
public class Tb_flag {
    private int _id;//存储便签的编号
    private String flag;//存储便签的信息

    public Tb_flag() {
    }

    public Tb_flag(int _id, String flag) {
        this._id = _id;
        this.flag = flag;
    }
    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }
}
