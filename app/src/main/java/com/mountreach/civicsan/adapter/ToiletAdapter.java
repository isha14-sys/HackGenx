package com.mountreach.civicsan.adapter;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.mountreach.civicsan.R;
import com.mountreach.civicsan.model.ToiletModel;
import java.util.List;

public class ToiletAdapter extends RecyclerView.Adapter<ToiletAdapter.ViewHolder> {

    List<ToiletModel> list;

    public ToiletAdapter(List<ToiletModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_toilet, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        ToiletModel model = list.get(position);

        holder.tvName.setText(model.getName());
        holder.tvLocation.setText(model.getLocation());
        holder.tvStatus.setText(model.getStatus());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvName, tvLocation, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tvToiletName);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}