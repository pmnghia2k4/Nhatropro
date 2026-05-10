package com.example.nhatropro; // Thay package của bạn

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ContractAdapter extends RecyclerView.Adapter<ContractAdapter.ContractViewHolder> {

    private List<Contract> list;

    public ContractAdapter(List<Contract> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ContractViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contract, parent, false);
        return new ContractViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContractViewHolder holder, int position) {
        Contract contract = list.get(position);

        holder.tvContractId.setText(contract.getId());
        holder.tvTenantAndRoom.setText(contract.getTenant() + "  •  Phòng " + contract.getRoom());
        holder.tvDuration.setText("Thời hạn: " + contract.getStartDate() + " - " + contract.getEndDate());
        holder.tvRentAmount.setText(contract.getRentAmount());
        holder.tvDepositAmount.setText(contract.getDepositAmount());
        holder.tvContractStatus.setText(contract.getStatus());

        // Đổi màu Tag theo trạng thái
        switch (contract.getStatus()) {
            case "Hiệu lực":
                holder.tvContractStatus.setTextColor(Color.parseColor("#00E676")); // Xanh
                holder.tvContractStatus.setBackgroundResource(R.drawable.bg_tag_green);
                break;
            case "Sắp hết hạn":
                holder.tvContractStatus.setTextColor(Color.parseColor("#FFB74D")); // Cam
                holder.tvContractStatus.setBackgroundResource(R.drawable.bg_tag_orange);
                break;
            case "Hết hạn":
                holder.tvContractStatus.setTextColor(Color.parseColor("#FF5252")); // Đỏ
                holder.tvContractStatus.setBackgroundResource(R.drawable.bg_tag_red);
                break;
        }
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ContractViewHolder extends RecyclerView.ViewHolder {
        TextView tvContractId, tvContractStatus, tvTenantAndRoom, tvDuration, tvRentAmount, tvDepositAmount;

        public ContractViewHolder(@NonNull View itemView) {
            super(itemView);
            tvContractId = itemView.findViewById(R.id.tvContractId);
            tvContractStatus = itemView.findViewById(R.id.tvContractStatus);
            tvTenantAndRoom = itemView.findViewById(R.id.tvTenantAndRoom);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvRentAmount = itemView.findViewById(R.id.tvRentAmount);
            tvDepositAmount = itemView.findViewById(R.id.tvDepositAmount);
        }
    }
}