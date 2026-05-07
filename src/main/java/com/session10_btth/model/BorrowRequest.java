package com.session10_btth.model;

import com.session10_btth.validation.CheckDateCollision;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@CheckDateCollision
public class BorrowRequest {

    private Long id;

    @NotNull(message = "Không được để trống")
    private Long equipmentId;

    @NotBlank(message = "Họ và tên không được để trống")
    private String studentName;

    @NotBlank(message = "Mã sinh viên không được để trống")
    @Pattern(regexp = "^[A-Za-z]{2}\\d{6}$", message = "Mã sinh viên phải bắt đầu bằng 2 chữ cái và theo sau là 6 chữ số")
    private String studentId;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải là số nguyên dương lớn hơn 0")
    private Integer quantity;

    @NotNull(message = "Ngày nhận không được để trống")
    @Future(message = "Ngày dự kiến nhận phải là ngày ở tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate receiveDate;

    @NotNull(message = "Ngày trả không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate returnDate;

    @NotBlank(message = "Lý do không được để trống")
    private String reason;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getEquipmentId() { return equipmentId; }
    public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public LocalDate getReceiveDate() { return receiveDate; }
    public void setReceiveDate(LocalDate receiveDate) { this.receiveDate = receiveDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    @AssertTrue(message = "Ngày dự kiến trả phải sau ngày dự kiến nhận")
    public boolean isReturnDateValid() {
        if (receiveDate == null || returnDate == null) {
            return true; // Let @NotNull handle this
        }
        return returnDate.isAfter(receiveDate);
    }
}
