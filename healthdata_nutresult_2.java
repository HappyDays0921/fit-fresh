package com.example.fit_fresh;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class healthdata_nutresult_2 extends AppCompatActivity {

    TextView title1, title2, title3;
    TextView t1_sub1,t1_sub2, t2_sub1,t2_sub2,t3_sub1, t3_sub2;
    Button button;


    Button b1,b2;




    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.healthdata_nutresult_2);


        title1 = findViewById(R.id.title1);
        title2 = findViewById(R.id.title2);
        title3 = findViewById(R.id.title3);

        t1_sub1=findViewById(R.id.t1_sub1);
        t1_sub2=findViewById(R.id.t1_sub2);

        t2_sub1=findViewById(R.id.t2_sub1);
        t2_sub2=findViewById(R.id.t2_sub2);

        t3_sub1=findViewById(R.id.t3_sub1);
        t3_sub2=findViewById(R.id.t3_sub2);


        button=(Button) findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view){
                Intent intent2= new Intent(getApplication(), healthdata_nutresult_3.class);
                startActivity(intent2);
            }
        });


        b1=(Button) findViewById(R.id.default_returnbutton);
        b1.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v)
            {
                Intent intent= new Intent(getApplicationContext(),healthdata_nutresult.class);
                startActivity(intent);
            }
        });


        b2=(Button) findViewById(R.id.button);
        b2.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v)
            {
                Intent intent= new Intent(getApplicationContext(),healthdata_nutresult_3.class);
                startActivity(intent);
            }
        });





    }

}
