package tech.buildrun.customerconnect.controller.dto;

public record CreateCustomerDto(String fullName,
                                Long cpf,
                                String email,
                                String phoneNumber) {
}
