package com.example.RESQ;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BloodRequestAdapter extends RecyclerView.Adapter<BloodRequestAdapter.ViewHolder> {
    private Context context;
    private List<BloodRequest> bloodRequestList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(BloodRequest request);
    }

    public BloodRequestAdapter(Context context, List<BloodRequest> bloodRequestList, OnItemClickListener listener) {
        this.context = context;
        this.bloodRequestList = bloodRequestList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_blood_request, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BloodRequest request = bloodRequestList.get(position);

        // Format urgency with blood type
        holder.tvUrgency.setText("🚨 " + request.getUrgency() + " – " + request.getBloodNeeded() + " Needed");
        holder.tvHospital.setText("🏥 " + request.getHospitalName());
        holder.tvLocation.setText("📍 " + request.getLocation());
        holder.tvContact.setText("📞 " + request.getContact());

        // Set urgency color
        int color;
        switch (request.getUrgency().toLowerCase()) {
            case "critical":
                color = 0xFFD32F2F; // Red
                break;
            case "urgent":
                color = 0xFFFF6F00; // Orange
                break;
            default:
                color = 0xFF1976D2; // Blue
                break;
        }
        holder.tvUrgency.setTextColor(color);

        // Click listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(request);
            }
        });
    }

    @Override
    public int getItemCount() {
        return bloodRequestList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvUrgency, tvHospital, tvLocation, tvContact;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvUrgency = itemView.findViewById(R.id.tvUrgency);
            tvHospital = itemView.findViewById(R.id.tvHospital);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvContact = itemView.findViewById(R.id.tvContact);
        }
    }
}