package com.example.nhatropro;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RoomsFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rooms, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewRooms);

        List<Room> fakeData = new ArrayList<>();
        fakeData.add(new Room("P101", "Đang thuê", "Nguyễn Văn A", "3.500.000đ/tháng"));
        fakeData.add(new Room("P102", "Đang thuê", "Trần Thị B", "3.500.000đ/tháng"));
        fakeData.add(new Room("P103", "Nợ tiền", "Lê Văn C", "3.200.000đ/tháng"));
        fakeData.add(new Room("P104", "Trống", "25m²", "3.500.000đ/tháng"));
        fakeData.add(new Room("P201", "Đang thuê", "Phạm Thị D", "3.800.000đ/tháng"));
        fakeData.add(new Room("P203", "Trống", "25m² - Ban công", "3.800.000đ/tháng"));

        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recyclerView.setAdapter(new RoomAdapter(fakeData));

        return view;
    }
}