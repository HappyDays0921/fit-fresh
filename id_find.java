package com.example.fit_fresh;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class id_find extends AppCompatActivity {
    Button relog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.id_find);

        relog=(Button) findViewById(R.id.button14);
        relog.setOnClickListener(new View.OnClickListener(){
            public void onClick(View view)
            {
                Intent intent1= new Intent(getApplication(), login.class);
                startActivity(intent1);
            }
        });

    }
}
