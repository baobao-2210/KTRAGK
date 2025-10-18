package com.example.btgk1;

import android.os.Bundle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etStudentName, etMathScore, etPhysicsScore, etChemistryScore;
    private Button btnViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Khởi tạo các view
        etStudentName = findViewById(R.id.etStudentName);
        etMathScore = findViewById(R.id.etMathScore);
        etPhysicsScore = findViewById(R.id.etPhysicsScore);
        etChemistryScore = findViewById(R.id.etChemistryScore);
        btnViewResult = findViewById(R.id.btnViewResult);

        // Xử lý sự kiện click button
        btnViewResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewResult();
            }
        });
    }

    private void viewResult() {
        // Lấy dữ liệu từ EditText
        String studentName = etStudentName.getText().toString().trim();
        String mathScoreStr = etMathScore.getText().toString().trim();
        String physicsScoreStr = etPhysicsScore.getText().toString().trim();
        String chemistryScoreStr = etChemistryScore.getText().toString().trim();

        // Kiểm tra dữ liệu nhập
        if (studentName.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập tên học sinh", Toast.LENGTH_SHORT).show();
            etStudentName.requestFocus();
            return;
        }

        if (mathScoreStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập điểm Toán", Toast.LENGTH_SHORT).show();
            etMathScore.requestFocus();
            return;
        }

        if (physicsScoreStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập điểm Lý", Toast.LENGTH_SHORT).show();
            etPhysicsScore.requestFocus();
            return;
        }

        if (chemistryScoreStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập điểm Hóa", Toast.LENGTH_SHORT).show();
            etChemistryScore.requestFocus();
            return;
        }

        // Chuyển đổi điểm sang số
        try {
            double mathScore = Double.parseDouble(mathScoreStr);
            double physicsScore = Double.parseDouble(physicsScoreStr);
            double chemistryScore = Double.parseDouble(chemistryScoreStr);

            // Kiểm tra điểm hợp lệ (0-10)
            if (mathScore < 0 || mathScore > 10) {
                Toast.makeText(this, "Điểm Toán phải từ 0 đến 10", Toast.LENGTH_SHORT).show();
                return;
            }

            if (physicsScore < 0 || physicsScore > 10) {
                Toast.makeText(this, "Điểm Lý phải từ 0 đến 10", Toast.LENGTH_SHORT).show();
                return;
            }

            if (chemistryScore < 0 || chemistryScore > 10) {
                Toast.makeText(this, "Điểm Hóa phải từ 0 đến 10", Toast.LENGTH_SHORT).show();
                return;
            }

            // Tạo Intent để chuyển sang ResultActivity
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("STUDENT_NAME", studentName);
            intent.putExtra("MATH_SCORE", mathScore);
            intent.putExtra("PHYSICS_SCORE", physicsScore);
            intent.putExtra("CHEMISTRY_SCORE", chemistryScore);
            startActivity(intent);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập điểm hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }
}