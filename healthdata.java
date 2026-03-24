package com.example.fit_fresh;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class healthdata extends AppCompatActivity {

    EditText height, weight, name;


    RadioButton age0,age1,age2,age3,age4,age5;
    public AlertDialog dialog;

    Button b;
    Button b1;
    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.healthdata);
        height=findViewById(R.id.height);
        weight=findViewById(R.id.weight);
        b =findViewById(R.id.button);
        age0=findViewById(R.id.age_0);
        age1=findViewById(R.id.age_1);
        age2=findViewById(R.id.age_2);
        age3=findViewById(R.id.age_3);
        age4=findViewById(R.id.age_4);
        age5=findViewById(R.id.age_5);


        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String heightStr= height.getText().toString();
                String weightStr=weight.getText().toString();


                if(heightStr.isEmpty() || weightStr.isEmpty())
                {
                    AlertDialog.Builder builder=new AlertDialog.Builder(healthdata.this);
                    dialog=builder.setMessage("키와 몸무게 값을 입력하세요.").setPositiveButton("확인",null).create();
                    dialog.show();
                    return;
                }
                float height=Float.parseFloat(heightStr);
                float weight= Float.parseFloat(weightStr);
                float bmi=calculateBMI(height, weight);

                Intent intent = new Intent(getApplication(), healthdata_2.class);
                intent.putExtra("BMI",bmi);

                startActivity(intent);
            }
        });

        b1= (Button) findViewById(R.id.default_returnbutton);
        b1.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {

                Intent intent= new Intent(healthdata.this, healthdata_main.class);
                startActivity(intent);
            }

        });

       /* check.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v)
            {
                String heightStr= height.getText().toString();
                String weightStr=weight.getText().toString();

                if(heightStr.isEmpty() || weightStr.isEmpty())
                {
                    bmi.setText("키와 몸무게를 입력하세요.");
                    return;
                }
                float height=Float.parseFloat(heightStr);
                float weight= Float.parseFloat(weightStr);

                float BMI = calculateBMI(height, weight);
                bmi.setText("BMI 지수 : "+BMI);
            }
        });*/



    }
    /*private int getSelectedAge(){
        if(age0.isChecked()) return 0;
        else if(age1.isChecked()) return 1;
        else if(age2.isChecked()) return 2;
        else if(age3.isChecked()) return 3;
        else if(age4.isChecked()) return 4;
        else if(age5.isChecked()) return 5;
        else return 6;
    }*/
    private float calculateBMI(float height, float weight){
        return weight/((height/100)*(height/100));
    }


}
