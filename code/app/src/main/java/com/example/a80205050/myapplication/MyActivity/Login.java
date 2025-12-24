package com.example.a80205050.myapplication.MyActivity;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.example.a80205050.myapplication.Dao.PwdDao;
/**
 * Created by 80205050 on 2017/10/31.
 */
public class Login extends Activity {
    EditText textlogin;
    Button btnlogin,btnclose;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);//设置布局文件
        textlogin=(EditText) findViewById(R.id.txtLogin);//获取密码的文本框
        btnlogin=(Button)findViewById(R.id.btnLogin);//获取登录按钮
        btnclose=(Button)findViewById(R.id.btnClose);//获取登录取消的按钮、
        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(Login.this,MainActivity.class);
                PwdDao pwdDao=new PwdDao(Login.this);
                //第一次登录的时候，不需要输入密码，直接进入主页面。
                if((pwdDao.getCount()==0||pwdDao.find().getPassword().isEmpty())&&textlogin.getText().toString().isEmpty()){
                   startActivity(intent);
                }else{
                    if(pwdDao.find().getPassword().equals(textlogin.getText().toString())){
                        startActivity(intent);
                    }else{
                        Toast.makeText(Login.this,"请输入正确的密码",Toast.LENGTH_LONG).show();
                    }
                }
                textlogin.setText(" ");//清空密码框
            }
        });
        btnclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();//退出当前程序
            }
        });



    }
}
