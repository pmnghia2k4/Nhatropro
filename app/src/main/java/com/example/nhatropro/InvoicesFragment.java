package com.example.nhatropro; // LƯU Ý: Thay bằng tên Package của bạn

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class InvoicesFragment extends Fragment {

    private Spinner spinnerRoomSelect;
    private EditText edtElecUsed, edtWaterUsed;
    private TextView tvElecLabel, tvElecCost, tvWaterLabel, tvWaterCost, tvGrandTotal;

    // Các loại phí cố định
    private final int PRICE_ELEC = 3500;
    private final int PRICE_WATER = 25000;
    private final int FEE_SERVICE = 150000;
    private final int RENT_ROOM = 3500000;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_invoices, container, false);

        // Ánh xạ View
        spinnerRoomSelect = view.findViewById(R.id.spinnerRoomSelect);
        edtElecUsed = view.findViewById(R.id.edtElecUsed);
        edtWaterUsed = view.findViewById(R.id.edtWaterUsed);

        tvElecLabel = view.findViewById(R.id.tvElecLabel);
        tvElecCost = view.findViewById(R.id.tvElecCost);
        tvWaterLabel = view.findViewById(R.id.tvWaterLabel);
        tvWaterCost = view.findViewById(R.id.tvWaterCost);
        tvGrandTotal = view.findViewById(R.id.tvGrandTotal);

        // 1. CÀI ĐẶT SPINNER CHỌN PHÒNG
        List<String> rooms = new ArrayList<>();
        rooms.add("P101 - Nguyễn Văn A");
        rooms.add("P102 - Trần Thị B");
        rooms.add("P103 - Lê Văn C");
        rooms.add("P201 - Phạm Thị D");

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(getContext(), R.layout.item_spinner, rooms);
        spinnerAdapter.setDropDownViewResource(R.layout.item_spinner);
        spinnerRoomSelect.setAdapter(spinnerAdapter);

        // Khi chọn phòng khác -> Xóa trắng ô nhập liệu để nhập lại
        spinnerRoomSelect.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                edtElecUsed.setText("");
                edtWaterUsed.setText("");
                calculateTotal(); // Trả kết quả về mức cơ bản (Chỉ gồm tiền phòng + Phí DV)
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // 2. GẮN LẮNG NGHE BÀN PHÍM
        edtElecUsed.addTextChangedListener(autoCalculateWatcher);
        edtWaterUsed.addTextChangedListener(autoCalculateWatcher);

        // 3. NÚT TẠO HÓA ĐƠN
        view.findViewById(R.id.btnCreateInvoice).setOnClickListener(v -> {
            String selectedRoom = spinnerRoomSelect.getSelectedItem().toString();
            Toast.makeText(getContext(), "Tạo hóa đơn thành công cho " + selectedRoom, Toast.LENGTH_SHORT).show();
            // Bạn có thể thêm code clear ô text sau khi tạo hóa đơn thành công tại đây
        });

        // 4. DANH SÁCH BÊN DƯỚI
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewInvoices);
        List<InvoiceData> fakeData = new ArrayList<>();
        fakeData.add(new InvoiceData("P101", "Nguyễn Văn A", "3.960.500đ", "Chờ thu"));
        fakeData.add(new InvoiceData("P102", "Trần Thị B", "3.960.000đ", "Đã thu"));

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new InvoiceAdapter(fakeData));

        return view;
    }

    // Sự kiện lắng nghe gõ phím
    private final TextWatcher autoCalculateWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {}
        @Override
        public void afterTextChanged(Editable s) {
            calculateTotal();
        }
    };

    // Hàm chống lỗi khi xóa ô text trống
    private int parseSafe(String text) {
        try {
            return text.trim().isEmpty() ? 0 : Integer.parseInt(text.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    // LOGIC TÍNH TOÁN RÚT GỌN
    private void calculateTotal() {
        // Lấy trực tiếp số tiêu thụ người dùng nhập
        int usedElec = parseSafe(edtElecUsed.getText().toString());
        int usedWater = parseSafe(edtWaterUsed.getText().toString());

        // Nhân đơn giá
        int costElec = usedElec * PRICE_ELEC;
        int costWater = usedWater * PRICE_WATER;

        // Cộng tổng (Tiền Điện + Tiền Nước + Tiền Phòng + Phí Dịch Vụ)
        int grandTotal = costElec + costWater + RENT_ROOM + FEE_SERVICE;

        // Format tiền tệ
        DecimalFormat formatter = new DecimalFormat("#,###");

        // Đổ ra giao diện
        tvElecLabel.setText("Tiền điện (" + usedElec + " kWh)");
        tvElecCost.setText(formatter.format(costElec) + "đ");

        tvWaterLabel.setText("Tiền nước (" + usedWater + " m³)");
        tvWaterCost.setText(formatter.format(costWater) + "đ");

        tvGrandTotal.setText(formatter.format(grandTotal) + "đ");
    }
}