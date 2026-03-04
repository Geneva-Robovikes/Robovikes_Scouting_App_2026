package com.robovikes.lenovotest;

import androidx.appcompat.app.AppCompatActivity;


import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.text.DecimalFormat;


public class MainActivity extends AppCompatActivity {
    private boolean counting;
    private double fpsValue;
    public MainActivity()
    {
        fpsValue = 0.0;
        counting = false;
    }
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_main);
        super.onCreate(savedInstanceState);


        TextView myTextView = findViewById(R.id.timerShow);
        TextView fpsDisplay = findViewById(R.id.fpsDisplay);
        Button myButton = findViewById(R.id.timerbutton);
        Button logButton = findViewById(R.id.logbutton);
        Button submitButton = findViewById(R.id.submitButton);



        submitButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                setContentView(R.layout.activity_sec);
            }
        });



        myButton.setOnClickListener(new View.OnClickListener() {





            public void onClick(View v) {
                if (!counting) {
                    counting = true;

                    fpsValue = 0.0;

                    DecimalFormat df = new DecimalFormat("#.##");
                    // This sets up half-up rounding by default.
                    String formattedStringDf = df.format(fpsValue);

                    fpsDisplay.setText(formattedStringDf + " fps");



// 30000ms (30s) total time, 1000ms (1s) interval
                    new CountDownTimer(30000, 10) {

                        public void onTick(long millisUntilFinished) {
                            // This runs every 1 second

                            double secondsRemaining = millisUntilFinished / 100;

                            String dot = ".";

                            String myString = String.valueOf(secondsRemaining / 10);
                            myTextView.setText(myString);

                            // Optional: Update UI with seconds remaining

                        }

                        public void onFinish() {
                            // This runs once after the 30 seconds are up
                            System.out.println("Timer Finished!");
                            counting = false;
                        }
                    }.start();


                }

            }
        });

        logButton.setOnClickListener(new View.OnClickListener() {




            public void onClick(View v) {
                if (counting) {
                    fpsValue += 0.03333;

                    DecimalFormat df = new DecimalFormat("#.##");
                    // This sets up half-up rounding by default.
                    String formattedStringDf = df.format(fpsValue);

                    fpsDisplay.setText(formattedStringDf + " fps");
                }
            }
        });


    }
}