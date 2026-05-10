package com.example.nhatropro; // Thay package của bạn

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

public class ContractsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_contracts, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewContracts);

        // Dữ liệu giả lập 100% giống Ảnh 5
        List<Contract> fakeData = new ArrayList<>();
        fakeData.add(new Contract("HĐ-001", "Nguyễn Văn A", "P101", "01/06/2025", "01/06/2026", "3.500.000đ", "7.000.000đ", "Hiệu lực"));
        fakeData.add(new Contract("HĐ-002", "Trần Thị B", "P102", "01/08/2025", "01/08/2026", "3.500.000đ", "7.000.000đ", "Hiệu lực"));
        fakeData.add(new Contract("HĐ-003", "Lê Văn C", "P103", "01/05/2025", "01/05/2026", "3.200.000đ", "6.400.000đ", "Sắp hết hạn"));
        fakeData.add(new Contract("HĐ-004", "Phạm Thị D", "P201", "01/09/2025", "01/09/2026", "3.800.000đ", "7.600.000đ", "Hiệu lực"));
        fakeData.add(new Contract("HĐ-005", "Hoàng Văn E", "P202", "15/03/2025", "15/03/2026", "3.800.000đ", "7.600.000đ", "Hết hạn"));

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new ContractAdapter(fakeData));

        return view;
    }
}