package tech.buildrun.customerconnect.service;

import org.springframework.stereotype.Service;
import tech.buildrun.customerconnect.controller.dto.CreateCustomerDto;
import tech.buildrun.customerconnect.entity.CustomerEntity;
import tech.buildrun.customerconnect.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerEntity createCustomer(CreateCustomerDto dto) {

        CustomerEntity customerEntity = new CustomerEntity();
        customerEntity.setFullName(dto.fullName());
        customerEntity.setCpf(dto.cpf());
        customerEntity.setEmail(dto.email());
        customerEntity.setPhoneNumber(dto.phoneNumber());

        return customerRepository.save(customerEntity);
    }

}
