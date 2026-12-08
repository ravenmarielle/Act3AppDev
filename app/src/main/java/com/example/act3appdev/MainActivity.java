package com.example.act3appdev;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private RelativeLayout layoutManila;
    private RelativeLayout layoutLaguna;
    private RelativeLayout layoutMoa;
    private RelativeLayout layoutDasma;
    private RelativeLayout layoutClark;
    private RelativeLayout layoutFairview;
    private RelativeLayout layoutNazareth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (view, insets) -> {
                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );
                    view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                    return insets;
                }
        );
        layoutManila = findViewById(R.id.layoutManila);
        layoutLaguna = findViewById(R.id.layoutLaguna);
        layoutMoa = findViewById(R.id.layoutMoa);
        layoutDasma = findViewById(R.id.layoutDasma);
        layoutClark = findViewById(R.id.layoutClark);
        layoutFairview = findViewById(R.id.layoutFairview);
        layoutNazareth = findViewById(R.id.layoutNazareth);

        layoutManila.setOnClickListener(v -> showPopup(
                "NU Manila",
                "National University Manila is the main campus of National University. It provides modern facilities, classrooms, laboratories, and learning spaces for students from various degree programs."
        ));

        layoutLaguna.setOnClickListener(v -> showPopup(
                "NU Laguna",
                "National University Laguna offers quality education supported by modern academic facilities and an environment that promotes learning, innovation, and student development."
        ));

        layoutMoa.setOnClickListener(v -> showPopup(
                "NU MOA",
                "CNational University MOA is strategically located near the Mall of Asia complex. The campus features modern classrooms, technology-enabled facilities, and accessible learning spaces."
        ));

        layoutDasma.setOnClickListener(v -> showPopup(
                "NU Dasmarinas",
                "National University Dasmariñas provides students with a conducive learning environment, equipped with academic resources and facilities designed to support their educational journey."
        ));

        layoutClark.setOnClickListener(v -> showPopup(
                "NU Clark",
                "National University Clark is a modern campus that provides quality education through innovative learning facilities, industry-focused programs, and a conducive environment for student growth and development."
        ));

        layoutFairview.setOnClickListener(v -> showPopup(
                "NU Fairview",
                "National University Fairview offers accessible and student-centered education supported by modern classrooms, learning resources, and opportunities that help students achieve their academic and professional goals"
        ));

        layoutNazareth.setOnClickListener(v -> showPopup(
                "NU Nazareth",
                "National University Nazareth continues a strong tradition of academic excellence by providing students with quality instruction, comprehensive facilities, and a supportive learning community."
        ));
    }

    private void showPopup(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}
