package saran.spring.banking.dto;

public record CustomerResponse(Long id, String fullName, String email, String phone) {
}