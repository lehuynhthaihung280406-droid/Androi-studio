package com.example.hitcapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import com.bumptech.glide.Glide;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        ImageView imageView = findViewById(R.id.imageViewDetail);
        TextView textViewName = findViewById(R.id.textViewNameDetail);
        TextView textViewPrice = findViewById(R.id.textViewPriceDetail);
        AppCompatButton buttonAddToCart = findViewById(R.id.buttonAddToCartDetail);
        AppCompatButton buttonBuyNow = findViewById(R.id.buttonBuyNowDetail);

        Product product = (Product) getIntent().getSerializableExtra("product");

        if (product != null) {
            // Sử dụng Glide để tải ảnh từ URL
            Glide.with(this)
                    .load(product.getImageUrl())
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .into(imageView);
                    
            textViewName.setText(product.getName());
            textViewPrice.setText(product.getPrice());
            
            // Cập nhật mô tả nếu có TextView tương ứng (trong layout hiện tại là string cố định)
        }

        buttonAddToCart.setOnClickListener(v -> {
            if (product != null) {
                CartManager.addToCart(product);
                Toast.makeText(this, "Đã thêm " + product.getName() + " vào giỏ hàng!", Toast.LENGTH_SHORT).show();
            }
        });

        buttonBuyNow.setOnClickListener(v -> {
            if (product != null) {
                Intent intent = new Intent(this, PaymentActivity.class);
                intent.putExtra("product", product);
                startActivity(intent);
            }
        });
    }
}