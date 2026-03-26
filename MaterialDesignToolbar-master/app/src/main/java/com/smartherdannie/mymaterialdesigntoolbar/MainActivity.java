package com.smartherdannie.mymaterialdesigntoolbar;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;

import hcmute.edu.vn.duongminhduy.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    public void showToolbarAsActionbar(View view) {

        Intent intent = new Intent(this, ActionBarToolbar.class);
        startActivity(intent);
    }

    public void showStandaloneToolbar(View view) {

        Intent intent =
                new Intent(this, StandaloneToolbar.class);
        startActivity(intent);
    }

    public void showContextualMenu(View view) {
        Intent intent = new Intent(this, ContextualMenu.class);
        startActivity(intent);
    }
}
