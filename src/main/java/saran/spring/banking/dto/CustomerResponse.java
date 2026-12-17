package saran.spring.banking.dto;

import java.math.BigDecimal;

public class CustomerResponse {

    private Long id;
    private String fullName;
    private String nickname;
    private String email;
    private String phone;
    private BigDecimal balance;

    public CustomerResponse(Long id, String fullName, String nickname,
                            String email, String phone, BigDecimal balance) {
        this.id = id;
        this.fullName = fullName;
        this.nickname = nickname;
        this.email = email;
        this.phone = phone;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}