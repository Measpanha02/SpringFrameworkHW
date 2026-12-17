package saran.spring.banking.dto;

import java.math.BigDecimal;

public record CustomerRequest(
        String fullName,
        String nickname,
        String email,
        String phone,
        BigDecimal balance
) {
}