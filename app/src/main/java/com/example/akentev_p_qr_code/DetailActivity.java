package com.example.akentev_p_qr_code;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_QR_CODE_CONTENT = "extra_qr_code_content";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView textViewTitle = findViewById(R.id.textViewTitle);
        ImageView imageViewDetail = findViewById(R.id.imageViewDetail);
        TextView textViewDescription = findViewById(R.id.textViewDescription);


        String content = getIntent().getStringExtra(EXTRA_QR_CODE_CONTENT);

        if (content != null) {

            switch (content) {
                case "dom":
                    textViewTitle.setText("Объект: Дом");
                    imageViewDetail.setImageResource(R.drawable.image_dom);
                    textViewDescription.setText("Это красивый жилой дом.");
                    break;
                case "car":
                    textViewTitle.setText("Объект: Автомобиль");
                    imageViewDetail.setImageResource(R.drawable.image_car);
                    textViewDescription.setText("Это быстрый красный автомобиль.");
                    break;
                case "tree":
                    textViewTitle.setText("Объект: Дерево");
                    imageViewDetail.setImageResource(R.drawable.image_tree);
                    textViewDescription.setText("Это высокое зеленое дерево.");
                    break;
                default:
                    
                    textViewTitle.setText("Неизвестный объект");
                    imageViewDetail.setImageResource(android.R.drawable.ic_menu_help); // Стандартная иконка
                    textViewDescription.setText("Отсканированный код: " + content);
                    break;
            }
        }
    }
}
