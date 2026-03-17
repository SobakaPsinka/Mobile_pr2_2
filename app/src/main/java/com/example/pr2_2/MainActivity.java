package com.example.pr2_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    boolean isSecondFragment = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.add(R.id.dynamicContainer, new SecondFragment());
        transaction.commit();

        Button btnChange = findViewById(R.id.btnChange);
        btnChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                if (isSecondFragment) {
                    transaction.replace(R.id.dynamicContainer, new ThirdFragment());
                } else {
                    transaction.replace(R.id.dynamicContainer, new SecondFragment());
                }
                transaction.addToBackStack(null);
                transaction.commit();
                isSecondFragment = !isSecondFragment;
            }
        });
    }
}