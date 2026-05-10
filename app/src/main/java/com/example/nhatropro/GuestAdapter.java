package com.example.nhatropro;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class GuestAdapter extends RecyclerView.Adapter<GuestAdapter.GuestViewHolder> {

    private List<Guest> list;

    public GuestAdapter(List<Guest> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public GuestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_guest, parent, false);
        return new GuestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GuestViewHolder holder, int position) {
        Guest guest = list.get(position);

        holder.tvGuestName.setText(guest.getName());
        holder.tvRoomAndPhone.setText(guest.getRoom() + "  •  " + guest.getPhone());
        holder.tvGuestStatus.setText(guest.getStatus());

        // LOGIC 1: Tạo Avatar từ tên (Lấy chữ cái đầu của Họ và Tên cuối)
        String[] words = guest.getName().split(" ");
        String initials = "";
        if (words.length >= 2) {
            initials = words[0].substring(0, 1) + words[words.length - 1].substring(0, 1);
        } else if (words.length == 1) {
            initials = words[0].substring(0, 1);
        }
        holder.tvAvatarInitials.setText(initials.toUpperCase());

        // LOGIC 2: Đổi màu Tag Trạng thái
        if (guest.getStatus().equals("Bình thường")) {
            holder.tvGuestStatus.setTextColor(Color.parseColor("#00E676")); // Xanh lá
            holder.tvGuestStatus.setBackgroundResource(R.drawable.bg_tag_green);
        } else if (guest.getStatus().equals("Nợ tiền thuê")) {
            holder.tvGuestStatus.setTextColor(Color.parseColor("#FF5252")); // Đỏ
            holder.tvGuestStatus.setBackgroundResource(R.drawable.bg_tag_red);
        }
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class GuestViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatarInitials, tvGuestName, tvRoomAndPhone, tvGuestStatus;

        public GuestViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatarInitials = itemView.findViewById(R.id.tvAvatarInitials);
            tvGuestName = itemView.findViewById(R.id.tvGuestName);
            tvRoomAndPhone = itemView.findViewById(R.id.tvRoomAndPhone);
            tvGuestStatus = itemView.findViewById(R.id.tvGuestStatus);
        }
    }
}