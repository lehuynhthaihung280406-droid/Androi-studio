package com.example.hitcapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.text.DecimalFormat;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnCartChangeListener {

    private RecyclerView recyclerView;
    private CartAdapter adapter;
    private TextView textViewTotal;
    private List<Product> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerView = findViewById(R.id.recyclerViewCart);
        textViewTotal = findViewById(R.id.textViewTotalCart);
        AppCompatButton buttonCheckout = findViewById(R.id.buttonCheckoutFromCart);

        cartItems = CartManager.getCartItems();
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(cartItems, this);
        recyclerView.setAdapter(adapter);

        updateTotal();

        buttonCheckout.setOnClickListener(v -> {
            if (cartItems.isEmpty()) {
                Toast.makeText(this, "Giỏ hàng của bạn đang trống!", Toast.LENGTH_SHORT).show();
            } else {
                // Ở đây mình truyền sản phẩm đầu tiên hoặc bạn có thể sửa Payment để nhận List
                Intent intent = new Intent(CartActivity.this, PaymentActivity.class);
                intent.putExtra("product", cartItems.get(0)); 
                startActivity(intent);
            }
        });
    }

    @Override
    public void onCartChanged() {
        updateTotal();
    }

    private void updateTotal() {
        long total = 0;
        for (Product p : cartItems) {
            try {
                // Xử lý chuỗi "2.500.000 VNĐ" thành số để tính toán
                String priceStr = p.getPrice().replaceAll("[^0-9]", "");
                total += Long.parseLong(priceStr);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        DecimalFormat formatter = new DecimalFormat("#,###");
        textViewTotal.setText(formatter.format(total) + " VNĐ");
    }
}