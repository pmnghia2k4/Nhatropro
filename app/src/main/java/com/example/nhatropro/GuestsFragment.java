package com.example.nhatropro;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class GuestsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_guests, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewGuests);

        // Nạp dữ liệu giả lập giống y hệt Ảnh 4 của bạn
        List<Guest> fakeData = new ArrayList<>();
        fakeData.add(new Guest("Nguyễn Văn A", "P101", "023456789", "0912 345 678", "01/06/2025", "Bình thường"));
        fakeData.add(new Guest("Trần Thị B", "P102", "034567891", "0923 456 789", "01/08/2025", "Bình thường"));
        fakeData.add(new Guest("Lê Văn C", "P103", "045678912", "0934 567 890", "01/05/2025", "Nợ tiền thuê"));
        fakeData.add(new Guest("Phạm Thị D", "P201", "056789123", "0945 678 901", "01/09/2025", "Bình thường"));
        fakeData.add(new Guest("Hoàng Văn E", "P202", "067891234", "0956 789 012", "15/03/2025", "Bình thường"));

        // Dùng LinearLayoutManager để hiển thị dạng danh sách cuộn dọc từ trên xuống dưới
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new GuestAdapter(fakeData));

        return view;
    }
}