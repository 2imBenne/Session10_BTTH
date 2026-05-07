package com.session10_btth.service;

import com.session10_btth.model.Equipment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EquipmentService {

    private final List<Equipment> equipmentList = new ArrayList<>();

    public EquipmentService() {
        equipmentList.add(new Equipment(1L, "Phòng Lab 1 (Máy tính Mac)", "https://images.unsplash.com/photo-1517048676732-d65bc937f952?q=80&w=2070&auto=format&fit=crop", 1, "LAB"));
        equipmentList.add(new Equipment(2L, "Phòng Lab 2 (Máy tính Windows)", "https://images.unsplash.com/photo-1547082299-de196ea013d6?q=80&w=2070&auto=format&fit=crop", 1, "LAB"));
        equipmentList.add(new Equipment(3L, "Màn hình rời Dell 24 inch", "https://images.unsplash.com/photo-1527443195645-1133f7f28990?q=80&w=2070&auto=format&fit=crop", 15, "EQUIPMENT"));
        equipmentList.add(new Equipment(4L, "Cáp chuyển đổi Type-C to HDMI", "https://images.unsplash.com/photo-1558227091-68ca78ab92b6?q=80&w=2049&auto=format&fit=crop", 20, "EQUIPMENT"));
        equipmentList.add(new Equipment(5L, "Bàn phím cơ Logitech", "https://images.unsplash.com/photo-1595225476474-87563907a212?q=80&w=2071&auto=format&fit=crop", 5, "EQUIPMENT"));
        equipmentList.add(new Equipment(6L, "Board mạch Arduino Uno", "https://images.unsplash.com/photo-1518770660439-4636190af475?q=80&w=2070&auto=format&fit=crop", 30, "EQUIPMENT"));
    }

    public List<Equipment> getAllEquipment() {
        return equipmentList;
    }

    public Optional<Equipment> getEquipmentById(Long id) {
        return equipmentList.stream().filter(e -> e.getId().equals(id)).findFirst();
    }
}
