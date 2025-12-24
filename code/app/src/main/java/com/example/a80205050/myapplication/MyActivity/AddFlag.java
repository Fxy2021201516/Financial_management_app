package com.example.a80205050.myapplication.MyActivity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.example.a80205050.myapplication.Dao.FlagDao;
import com.example.a80205050.myapplication.Modle.Tb_flag;

/**
 * Created by 80205050 on 2017/10/31.
 */

public class AddFlag extends Activity {
    EditText txtFlag;//创建EditText组件的对象
    Button btnflagSaveButton;//创建保存按钮
    Button btnflagCancelButton;//创建取消按钮

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.accountflag);//创建布局文件
        txtFlag=(EditText)findViewById(R.id.txtFlag);//获取便签的输入文本框
        btnflagCancelButton=(Button)findViewById(R.id.btnFlagCancel);//获取取消按钮
        btnflagSaveButton=(Button)findViewById(R.id.btnFlagSave);//获取保存按钮
        //保存按钮的事件，将便签输入框里面的文本保存到数据库
        btnflagSaveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strFlag=txtFlag.getText().toString();//获取编辑框输入的文本
                if(!strFlag.isEmpty()){
                    FlagDao flagDao=new FlagDao(AddFlag.this);//获取数据库操作的对象
                    Tb_flag tb_flag=new Tb_flag(flagDao.getMaxId()+1,strFlag);//创建便签的实体类
                    flagDao.add(tb_flag);//将数据保存到数据库
                    Toast.makeText(AddFlag.this,"新增便签数据保存到数据库成功",Toast.LENGTH_LONG).show();
                }else{
                   Toast.makeText(AddFlag.this, "请输入便签", Toast.LENGTH_LONG).show();
                }

            }
        });
        //取消按钮的事件
        btnflagCancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtFlag.setText(" ");//清空便签的文本输入框
            }
        });
    }
}
