package com.example.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {

    //ImageView flagCa, flagEg, flagFr, flagJp, flagKr, flagSp, flagTr, flagUk, flagUs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        /*
        flagCa = (ImageView) findViewById(R.id.flagCa);
        flagEg = (ImageView) findViewById(R.id.flagEg);
        flagFr = (ImageView) findViewById(R.id.flagFr);
        flagJp = (ImageView) findViewById(R.id.flagJp);
        flagKr = (ImageView) findViewById(R.id.flagKr);
        flagSp = (ImageView) findViewById(R.id.flagSp);
        flagTr = (ImageView) findViewById(R.id.flagTr);
        flagUk = (ImageView) findViewById(R.id.flagUk);
        flagUs = (ImageView) findViewById(R.id.flagUs);

        flagCa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setTeamIcon(v);
            }
        });
        flagEg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setTeamIcon(v);
            }
        });
        flagFr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setTeamIcon(v);
            }
        });
        flagJp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setTeamIcon(v);
            }
        });
        flagKr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setTeamIcon(v);
            }
        });
        flagSp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setTeamIcon(v);
            }
        });
        flagTr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setTeamIcon(v);
            }
        });flagUk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setTeamIcon(v);
            }
        });flagUs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setTeamIcon(v);
            }
        });
        */



    }

    public void setTeamIcon(View view){
        Intent returnIntent = new Intent();

        ImageView selectedImage = (ImageView) view;

        returnIntent.putExtra("imageID", selectedImage.getId());
        setResult(RESULT_OK, returnIntent);

        finish();
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}