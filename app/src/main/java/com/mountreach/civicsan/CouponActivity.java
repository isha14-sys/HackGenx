package com.mountreach.civicsan;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mountreach.civicsan.adapter.CouponAdapter;

import java.util.ArrayList;
import java.util.List;

public class CouponActivity extends AppCompatActivity {

    RecyclerView rvCoupons;
    TextView tvCoinBalance;
    List<CouponModel> coupons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coupon);

        tvCoinBalance = findViewById(R.id.tvCoinBalance);
        rvCoupons = findViewById(R.id.rvCoupons);
        rvCoupons.setLayoutManager(new LinearLayoutManager(this));

        // ✅ Load coins using CoinManager
        int userCoins = com.mountreach.civicsan.CoinManager.getCoins(this);
        tvCoinBalance.setText("Coins: " + userCoins);

        // Create coupon list
        coupons = new ArrayList<>();

        coupons.add(new CouponModel("New York", 100, R.drawable.cupo));
        coupons.add(new CouponModel("London", 200, R.drawable.cupo_1));
        coupons.add(new CouponModel("Tokyo", 300, R.drawable.cupo_2));
        coupons.add(new CouponModel("Paris", 400, R.drawable.cupo_3));
        coupons.add(new CouponModel("Dubai", 500, R.drawable.cupo_4));
        coupons.add(new CouponModel("Sydney", 1000, R.drawable.cupo_5));
        coupons.add(new CouponModel("Berlin", 2000, R.drawable.cupo_6));
        CouponAdapter adapter = new CouponAdapter(this, coupons);
        rvCoupons.setAdapter(adapter);
    }
}