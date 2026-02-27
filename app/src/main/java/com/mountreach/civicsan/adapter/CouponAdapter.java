package com.mountreach.civicsan.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mountreach.civicsan.CoinManager;
import com.mountreach.civicsan.CouponModel;
import com.mountreach.civicsan.R;

import java.util.List;

public class CouponAdapter extends RecyclerView.Adapter<CouponAdapter.ViewHolder> {

    Context context;
    List<CouponModel> coupons;

    public CouponAdapter(Context context, List<CouponModel> coupons) {
        this.context = context;
        this.coupons = coupons;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_coupon, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        CouponModel coupon = coupons.get(position);

        holder.tvCity.setText(coupon.getCity());
        holder.tvCoins.setText("Required: " + coupon.getRequiredCoins() + " Coins");
        holder.imgCity.setImageResource(coupon.getImageResId());

        holder.btnRedeem.setOnClickListener(v -> {

            int userCoins = CoinManager.getCoins(context);

            if (userCoins >= coupon.getRequiredCoins()) {

                CoinManager.setCoins(context,
                        userCoins - coupon.getRequiredCoins());

                new AlertDialog.Builder(context)
                        .setTitle("Coupon Unlocked 🎉")
                        .setMessage("You unlocked " + coupon.getCity() + " coupon!")
                        .setPositiveButton("OK", null)
                        .show();

                notifyDataSetChanged();

            } else {
                Toast.makeText(context,
                        "Not enough coins!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return coupons.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCity, tvCoins;
        Button btnRedeem;
        ImageView imgCity;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCity = itemView.findViewById(R.id.tvCity);
            tvCoins = itemView.findViewById(R.id.tvCoins);
            btnRedeem = itemView.findViewById(R.id.btnRedeem);
            imgCity = itemView.findViewById(R.id.imgCity);
        }
    }
}