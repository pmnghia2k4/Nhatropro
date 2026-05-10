package com.example.nhatropro; // Sửa tên Package

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class InvoiceAdapter extends RecyclerView.Adapter<InvoiceAdapter.InvoiceViewHolder> {
    private List<InvoiceData> list;

    public InvoiceAdapter(List<InvoiceData> list) { this.list = list; }

    @NonNull
    @Override
    public InvoiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_invoice_list, parent, false);
        return new InvoiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InvoiceViewHolder holder, int position) {
        InvoiceData invoice = list.get(position);
        holder.tvInvRoom.setText(invoice.getRoom());
        holder.tvInvName.setText(invoice.getName());
        holder.tvInvTotal.setText(invoice.getTotal());
        holder.tvInvStatus.setText(invoice.getStatus());

        if (invoice.getStatus().equals("Đã thu")) {
            holder.tvInvStatus.setTextColor(Color.parseColor("#00E676"));
            holder.tvInvStatus.setBackgroundResource(R.drawable.bg_tag_green);
        } else {
            holder.tvInvStatus.setTextColor(Color.parseColor("#FFB74D"));
            holder.tvInvStatus.setBackgroundResource(R.drawable.bg_tag_orange);
        }
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class InvoiceViewHolder extends RecyclerView.ViewHolder {
        TextView tvInvRoom, tvInvName, tvInvTotal, tvInvStatus;
        public InvoiceViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInvRoom = itemView.findViewById(R.id.tvInvRoom);
            tvInvName = itemView.findViewById(R.id.tvInvName);
            tvInvTotal = itemView.findViewById(R.id.tvInvTotal);
            tvInvStatus = itemView.findViewById(R.id.tvInvStatus);
        }
    }
}