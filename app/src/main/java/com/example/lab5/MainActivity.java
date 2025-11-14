package com.example.lab5;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity{

    Button mapsButton;

    EditText postalInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mapsButton = (Button) findViewById(R.id.mapsButton);
        mapsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOpenInGoogleMaps(v);
            }
        });

        postalInput = (EditText) findViewById(R.id.postalInput);

    }

    public void onOpenInGoogleMaps(View view){
        EditText teamAddress = (EditText) findViewById(R.id.postalInput);

        Uri gmmIntentUri = Uri.parse("http://maps.google.co.in/maps?q=" + teamAddress.getText());

        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);

        mapIntent.setPackage("com.google.android.apps.maps");

        startActivity(mapIntent);

    }
    
        ActivityResultLauncher<Intent> profileActivityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {

                    @SuppressLint("NonConstantResourceId")
                    @Override
                    public void onActivityResult(ActivityResult result) {

                        if (result.getResultCode() == Activity.RESULT_OK) {
                            Intent data = result.getData();
                            ImageView avatarImage = (ImageView) findViewById(R.id.avatarImage);

                            String drawableName = "flag_ca";
                            int choice = data.getIntExtra("imageID", R.id.flagCa);
                            
                            if (choice == R.id.flagCa){
                                drawableName = "flag_ca";
                            } else if (choice == R.id.flagEg) {
                                drawableName = "flag_eg";
                            } else if (choice == R.id.flagFr) {
                                drawableName = "flag_fr";
                            } else if (choice == R.id.flagJp) {
                                drawableName = "flag_jp";
                            } else if (choice == R.id.flagKr) {
                                drawableName = "flag_kr";
                            } else if (choice == R.id.flagSp) {
                                drawableName = "flag_sp";
                            } else if (choice == R.id.flagTr) {
                                drawableName = "flag_tr";
                            } else if (choice == R.id.flagUk) {
                                drawableName = "flag_uk";
                            } else {
                                drawableName = "flag_us";
                            }
                            /*switch (data.getIntExtra("imageID", R.id.flagCa)) {
               
                                case R.id.flagEg:
                                    drawableName = "flag_eg";
                                    break;
                                case R.id.flagFr:
                                    drawableName = "flag_fr";
                                    break;
                                case R.id.flagJp:
                                    drawableName = "flag_jp";
                                    break;
                                case R.id.flagKr:
                                    drawableName = "flag_kr";
                                    break;
                                case R.id.flagSp:
                                    drawableName = "flag_sp";
                                    break;
                                case R.id.flagTr:
                                    drawableName = "flag_tr";
                                    break;
                                case R.id.flagUk:
                                    drawableName = "flag_uk";
                                    break;
                                case R.id.flagUs:
                                    drawableName = "flag_us";
                                    break;

                                default:
                                    drawableName = "flag_fr";
                                    break;
                            } */
                            int resID = getResources().getIdentifier(drawableName, "drawable", getPackageName());
                            avatarImage.setImageResource(resID);
                        }
                    }
                }
        );

    public void onSetAvatarButton(View view){
        Intent intent = new Intent(getApplicationContext(), ProfileActivity.class);
        profileActivityResultLauncher.launch(intent);
    }
}