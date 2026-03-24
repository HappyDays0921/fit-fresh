package com.example.fit_fresh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class healthdata_nut extends AppCompatActivity {
    Button b1,b2,b3,b4,b5,b6,b7, return_b;
    String name;
    float bmi;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.healthdata_nut);

        b1=findViewById(R.id.btn_1);
        b2=findViewById(R.id.btn_2);
        b3=findViewById(R.id.btn_3);
        b4=findViewById(R.id.btn_4);
        b5=findViewById(R.id.btn_5);
        b6=findViewById(R.id.btn_6);
        b7=findViewById(R.id.btn_7);

        return_b=findViewById(R.id.default_returnbutton);

        b1.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view)
            {
                int dayNumber=1;
                SharedPreferences sharedPreferences= getSharedPreferences("dayNumber",MODE_PRIVATE);
                SharedPreferences.Editor editor= sharedPreferences.edit();
                editor.putInt("dayNumber",dayNumber);
                editor.apply();

                Intent intent= new Intent(getApplication(),healthdata_2.class);

                startActivity(intent);


            }
        });
        b2.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view)
            {
                int dayNumber=2;
                SharedPreferences sharedPreferences= getSharedPreferences("dayNumber",MODE_PRIVATE);
                SharedPreferences.Editor editor= sharedPreferences.edit();
                editor.putInt("dayNumber",dayNumber);
                editor.apply();
                Intent intent= new Intent(getApplication(), healthdata_2.class);
                startActivity(intent);
            }
        });
        b3.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view)
            {
                int dayNumber=3;
                SharedPreferences sharedPreferences= getSharedPreferences("dayNumber",MODE_PRIVATE);
                SharedPreferences.Editor editor= sharedPreferences.edit();
                editor.putInt("dayNumber",dayNumber);
                editor.apply();
                Intent intent = new Intent(getApplication(),healthdata_2.class);
                startActivity(intent);
            }
        });
        b4.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view)
            {
                int dayNumber=4;
                SharedPreferences sharedPreferences= getSharedPreferences("dayNumber",MODE_PRIVATE);
                SharedPreferences.Editor editor= sharedPreferences.edit();
                editor.putInt("dayNumber",dayNumber);
                editor.apply();
                Intent intent = new Intent(getApplication(),healthdata_2.class);

                startActivity(intent);
            }
        });

        b5.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view)
            {
                int dayNumber=5;
                SharedPreferences sharedPreferences= getSharedPreferences("dayNumber",MODE_PRIVATE);
                SharedPreferences.Editor editor= sharedPreferences.edit();
                editor.putInt("dayNumber",dayNumber);
                editor.apply();
                Intent intent = new Intent(getApplication(),healthdata_2.class);

                startActivity(intent);
            }
        });

        b6.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view)
            {
                int dayNumber=6;
                SharedPreferences sharedPreferences= getSharedPreferences("dayNumber",MODE_PRIVATE);
                SharedPreferences.Editor editor= sharedPreferences.edit();
                editor.putInt("dayNumber",dayNumber);
                editor.apply();
                Intent intent = new Intent(getApplication(),healthdata_2.class);

                startActivity(intent);
            }
        });

        b7.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view)
            {
                int dayNumber=7;
                SharedPreferences sharedPreferences= getSharedPreferences("dayNumber",MODE_PRIVATE);
                SharedPreferences.Editor editor= sharedPreferences.edit();
                editor.putInt("dayNumber",dayNumber);
                editor.apply();
                Intent intent = new Intent(getApplication(),healthdata_2.class);

                startActivity(intent);
            }
        });



        return_b.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view)
            {
                Intent intent = new Intent(getApplication(),healthdata.class);
                startActivity(intent);
            }
        });


    }

}
