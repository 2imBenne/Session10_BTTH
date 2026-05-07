package com.session10_btth.validation;

import com.session10_btth.model.BorrowRequest;
import com.session10_btth.model.Equipment;
import com.session10_btth.service.BorrowRequestService;
import com.session10_btth.service.EquipmentService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class CheckDateCollisionValidator implements ConstraintValidator<CheckDateCollision, BorrowRequest> {

    @Autowired
    private BorrowRequestService requestService;

    @Autowired
    private EquipmentService equipmentService;

    @Override
    public void initialize(CheckDateCollision constraintAnnotation) {
    }

    @Override
    public boolean isValid(BorrowRequest request, ConstraintValidatorContext context) {
        if (request == null || request.getEquipmentId() == null || request.getReceiveDate() == null || request.getReturnDate() == null) {
            return true; // Let other validators handle nulls
        }

        if (equipmentService == null || requestService == null) {
            // Context might not be fully initialized in some unit testing scenarios
            return true;
        }

        Optional<Equipment> equipmentOpt = equipmentService.getEquipmentById(request.getEquipmentId());
        if (equipmentOpt.isEmpty()) {
            return true;
        }
        
        Equipment equipment = equipmentOpt.get();

        // Only check date collision for Labs
        if ("LAB".equals(equipment.getType())) {
            List<BorrowRequest> existingRequests = requestService.getRequestsByEquipmentId(request.getEquipmentId());
            for (BorrowRequest existing : existingRequests) {
                // Check if date ranges overlap:
                // Range 1: (start1, end1) -> (receiveDate, returnDate)
                // Range 2: (start2, end2) -> (existing.receiveDate, existing.returnDate)
                // Overlap condition: start1 <= end2 AND start2 <= end1
                boolean overlap = !request.getReceiveDate().isAfter(existing.getReturnDate()) && 
                                  !existing.getReceiveDate().isAfter(request.getReturnDate());
                if (overlap) {
                    context.disableDefaultConstraintViolation();
                    context.buildConstraintViolationWithTemplate("Phòng Lab này đã có nhóm đăng ký từ " + existing.getReceiveDate() + " đến " + existing.getReturnDate())
                           .addPropertyNode("receiveDate")
                           .addConstraintViolation();
                    return false;
                }
            }
        } else {
             // For equipment, check quantity limit
             if (request.getQuantity() != null && request.getQuantity() > equipment.getAvailableQuantity()) {
                 context.disableDefaultConstraintViolation();
                 context.buildConstraintViolationWithTemplate("Số lượng vượt quá tồn kho (còn lại: " + equipment.getAvailableQuantity() + ")")
                        .addPropertyNode("quantity")
                        .addConstraintViolation();
                 return false;
             }
        }

        return true;
    }
}
