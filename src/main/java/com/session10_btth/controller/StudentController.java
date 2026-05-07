package com.session10_btth.controller;

import com.session10_btth.model.BorrowRequest;
import com.session10_btth.model.Equipment;
import com.session10_btth.service.BorrowRequestService;
import com.session10_btth.service.EquipmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/")
public class StudentController {

    @Autowired
    private EquipmentService equipmentService;

    @Autowired
    private BorrowRequestService requestService;

    @GetMapping
    public String viewInventory(Model model) {
        model.addAttribute("equipments", equipmentService.getAllEquipment());
        return "index";
    }

    @GetMapping("/borrow/{id}")
    public String showBorrowForm(@PathVariable("id") Long id, Model model) {
        Optional<Equipment> equipmentOpt = equipmentService.getEquipmentById(id);
        if (equipmentOpt.isEmpty()) {
            return "redirect:/";
        }
        Equipment equipment = equipmentOpt.get();
        BorrowRequest request = new BorrowRequest();
        request.setEquipmentId(id);
        if ("LAB".equals(equipment.getType())) {
            request.setQuantity(1); // Mặc định là 1 nếu là phòng Lab
        }
        
        model.addAttribute("equipment", equipment);
        model.addAttribute("borrowRequest", request);
        return "borrow-form";
    }

    @PostMapping("/borrow")
    public String processBorrowRequest(
            @Valid @ModelAttribute("borrowRequest") BorrowRequest request,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        Optional<Equipment> equipmentOpt = equipmentService.getEquipmentById(request.getEquipmentId());
        if (equipmentOpt.isEmpty()) {
            return "redirect:/";
        }
        Equipment equipment = equipmentOpt.get();

        if (bindingResult.hasErrors()) {
            model.addAttribute("equipment", equipment);
            return "borrow-form";
        }

        requestService.saveRequest(request);
        
        // Bonus 2: Áp dụng RedirectAttributes
        redirectAttributes.addFlashAttribute("successMessage", "Đăng ký mượn thành công thiết bị/phòng: " + equipment.getName());
        return "redirect:/";
    }
}
