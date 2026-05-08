package com.example.hitcapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import com.bumptech.glide.Glide;

public class PaymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        ImageView imageView = findViewById(R.id.imageViewPayment);
        TextView textViewName = findViewById(R.id.textViewPaymentProductName);
        TextView textViewPrice = findViewById(R.id.textViewPaymentProductPrice);
        TextView textViewTotal = findViewById(R.id.textViewTotalAmount);
        AppCompatButton buttonConfirm = findViewById(R.id.buttonConfirmPayment);

        // Nhận dữ liệu sản phẩm an toàn
        Product product = (Product) getIntent().getSerializableExtra("product");

        if (product != null) {
            Glide.with(this)
                    .load(product.getImageUrl())
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.stat_notify_error)
                    .into(imageView);

            textViewName.setText(product.getName());
            textViewPrice.setText(product.getPrice());
            textViewTotal.setText(product.getPrice());
        }

        buttonConfirm.setOnClickListener(v -> {
            Toast.makeText(PaymentActivity.this, getString(R.string.order_success), Toast.LENGTH_LONG).show();
            CartManager.clearCart();
            finish();
        });
    }
}