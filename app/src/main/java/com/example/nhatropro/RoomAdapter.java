package com.example.nhatropro;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {
    private List<Room> list;

    public RoomAdapter(List<Room> list) { this.list = list; }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room room = list.get(position);
        holder.tvRoomName.setText(room.getName());
        holder.tvTenantOrDetail.setText(room.getDetail());
        holder.tvPrice.setText(room.getPrice());
        holder.tvStatus.setText(room.getStatus());

        switch (room.getStatus()) {
            case "Đang thuê":
                holder.tvStatus.setTextColor(Color.parseColor("#00E676"));
                holder.tvStatus.setBackgroundResource(R.drawable.bg_tag_green);
                holder.viewColorBar.setBackgroundColor(Color.parseColor("#00E676"));
                holder.btnRent.setVisibility(View.GONE);
                break;
            case "Nợ tiền":
                holder.tvStatus.setTextColor(Color.parseColor("#FF5252"));
                holder.tvStatus.setBackgroundResource(R.drawable.bg_tag_red);
                holder.viewColorBar.setBackgroundColor(Color.parseColor("#FF5252"));
                holder.btnRent.setVisibility(View.GONE);
                break;
            case "Trống":
                holder.tvStatus.setTextColor(Color.parseColor("#757575"));
                holder.tvStatus.setBackgroundResource(R.drawable.bg_tag_gray);
                holder.viewColorBar.setBackgroundColor(Color.parseColor("#757575"));
                holder.btnRent.setVisibility(View.VISIBLE);
                break;
        }
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class RoomViewHolder extends RecyclerView.ViewHolder {
        View viewColorBar;
        TextView tvRoomName, tvStatus, tvTenantOrDetail, tvPrice;
        Button btnRent;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            viewColorBar = itemView.findViewById(R.id.viewColorBar);
            tvRoomName = itemView.findViewById(R.id.tvRoomName);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvTenantOrDetail = itemView.findViewById(R.id.tvTenantOrDetail);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnRent = itemView.findViewById(R.id.btnRent);
        }
    }
}