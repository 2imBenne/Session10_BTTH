package com.session10_btth.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = CheckDateCollisionValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface CheckDateCollision {
    String message() default "Phòng Lab đã có nhóm khác mượn trong thời gian này";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
