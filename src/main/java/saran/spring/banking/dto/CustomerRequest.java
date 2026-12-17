package saran.spring.banking.dto;


public record CustomerRequest(
        String fullName,
        String email,
) {
}