package com.example.btgk1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class ResultActivity extends AppCompatActivity {

    private TextView tvStudentName, tvAverageScore, tvClassification;
    private TextView tvMathScore, tvPhysicsScore, tvChemistryScore;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Khởi tạo các view
        tvStudentName = findViewById(R.id.tvStudentName);
        tvMathScore = findViewById(R.id.tvMathScore);
        tvPhysicsScore = findViewById(R.id.tvPhysicsScore);
        tvChemistryScore = findViewById(R.id.tvChemistryScore);
        tvAverageScore = findViewById(R.id.tvAverageScore);
        tvClassification = findViewById(R.id.tvClassification);
        btnBack = findViewById(R.id.btnBack);

        // Nhận dữ liệu từ Intent
        String studentName = getIntent().getStringExtra("STUDENT_NAME");
        double mathScore = getIntent().getDoubleExtra("MATH_SCORE", 0);
        double physicsScore = getIntent().getDoubleExtra("PHYSICS_SCORE", 0);
        double chemistryScore = getIntent().getDoubleExtra("CHEMISTRY_SCORE", 0);

        // Tính điểm trung bình
        double averageScore = (mathScore + physicsScore + chemistryScore) / 3;

        // Xếp loại
        String classification = getClassification(averageScore);

        // Format điểm (2 chữ số thập phân)
        DecimalFormat df = new DecimalFormat("#.##");

        // Hiển thị kết quả
        tvStudentName.setText(studentName);
        tvMathScore.setText("Toán: " + df.format(mathScore));
        tvPhysicsScore.setText("Lý: " + df.format(physicsScore));
        tvChemistryScore.setText("Hóa: " + df.format(chemistryScore));
        tvAverageScore.setText(df.format(averageScore));
        tvClassification.setText(classification);

        // Đổi màu text theo xếp loại
        int color = getColorForClassification(classification);
        tvClassification.setTextColor(color);

        // Xử lý sự kiện nút Quay lại
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Đóng activity và quay lại MainActivity
            }
        });
    }

    // Hàm xếp loại học sinh
    private String getClassification(double averageScore) {
        if (averageScore >= 8.0) {
            return "Giỏi";
        } else if (averageScore >= 6.5) {
            return "Khá";
        } else if (averageScore >= 5.0) {
            return "Trung Bình";
        } else {
            return "Yếu";
        }
    }

    // Hàm lấy màu theo xếp loại
    private int getColorForClassification(String classification) {
        switch (classification) {
            case "Giỏi":
                return getResources().getColor(android.R.color.holo_green_dark);
            case "Khá":
                return getResources().getColor(android.R.color.holo_blue_dark);
            case "Trung Bình":
                return getResources().getColor(android.R.color.holo_orange_dark);
            case "Yếu":
                return getResources().getColor(android.R.color.holo_red_dark);
            default:
                return getResources().getColor(android.R.color.black);
        }
    }
}