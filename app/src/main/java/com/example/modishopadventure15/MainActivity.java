package com.example.modishopadventure15;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.modishopadventure15.tools.TranslationHelper;

import java.io.IOException;

public class MainActivity extends AppCompatActivity implements Constants {

    Context thisContext = this;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        findViewById(R.id.button_prod_model).setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {
                        startActivity( new Intent(MainActivity.this, ActivityProdModel2.class) );
                    }
                });


        findViewById(R.id.button_last_10_orders).setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {
                        startActivity( new Intent(MainActivity.this, ActivityLast10Orders.class) );
                    }
                });

        findViewById(R.id.button_stat_month).setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {
                        startActivity( new Intent(MainActivity.this, ActivityStatMonth.class) );
                    }
                });


        findViewById(R.id.button_finish).setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {
                        //MainActivity.this.finish();
                        finish();
                        System.exit(0);
                    }
                });




    }
}