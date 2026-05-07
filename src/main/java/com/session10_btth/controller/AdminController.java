package com.session10_btth.controller;

import com.session10_btth.model.BorrowRequest;
import com.session10_btth.model.Equipment;
import com.session10_btth.service.BorrowRequestService;
import com.session10_btth.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private EquipmentService equipmentService;

    @Autowired
    private BorrowRequestService requestService;

    @GetMapping("/equipment")
    public String viewEquipment(Model model) {
        model.addAttribute("equipments", equipmentService.getAllEquipment());
        return "admin-equipment";
    }

    @GetMapping("/requests")
    public String viewRequests(Model model) {
        List<BorrowRequest> requests = requestService.getAllRequests();
        Map<Long, String> equipmentNames = new HashMap<>();
        
        for (Equipment eq : equipmentService.getAllEquipment()) {
            equipmentNames.put(eq.getId(), eq.getName());
        }
        
        model.addAttribute("requests", requests);
        model.addAttribute("equipmentNames", equipmentNames);
        return "admin-requests";
    }
}
