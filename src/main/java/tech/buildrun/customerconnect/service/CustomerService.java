package tech.buildrun.customerconnect.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import tech.buildrun.customerconnect.controller.dto.CreateCustomerDto;
import tech.buildrun.customerconnect.controller.dto.UpdateCustomerDto;
import tech.buildrun.customerconnect.entity.CustomerEntity;
import tech.buildrun.customerconnect.repository.CustomerRepository;

import java.util.Optional;

import static org.springframework.util.StringUtils.hasText;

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

    public Page<CustomerEntity> findAll(Integer page, Integer pageSize, String orderBy, String email, String cpf) {


        PageRequest customerRequest = getCustomerRequest(page, pageSize, orderBy);

        return findWithFilters(email, cpf, customerRequest);

    }

    private Page<CustomerEntity> findWithFilters(String email, String cpf, PageRequest customerRequest) {
        if(hasText(email) && hasText(cpf)) {
            return customerRepository.findByEmailAndCpf(customerRequest, email, cpf);
        }

        if(hasText(email)) {
            return customerRepository.findByEmail(customerRequest, email);
        }

        if(hasText(cpf)) {
            return customerRepository.findByCpf(customerRequest, cpf);
        }

        return customerRepository.findAll(customerRequest);
    }

    private PageRequest getCustomerRequest(Integer page, Integer pageSize, String orderBy) {
        Sort.Direction direction = Sort.Direction.DESC;

        if(orderBy.equalsIgnoreCase("asc")) {
            direction = Sort.Direction.ASC;
        }

        return PageRequest.of(page, pageSize,direction,"createdAt");
    }

    public Optional<CustomerEntity> findById(Long customerId) {
        return customerRepository.findById(customerId);
    }

    public Optional<CustomerEntity> updateById(Long customerId, UpdateCustomerDto dto) {

        Optional<CustomerEntity> customer = findById(customerId);

        if(customer.isPresent()) {
            updateFields(dto, customer);

            customerRepository.save(customer.get());
        }

        return customer;
    }

    private void updateFields(UpdateCustomerDto dto, Optional<CustomerEntity> customer) {
        if(hasText(dto.fullName())) {
            customer.get().setFullName(dto.fullName());
        }

        if(hasText(dto.email())) {
            customer.get().setEmail(dto.email());
        }

        if(hasText(dto.phoneNumber())) {
            customer.get().setPhoneNumber(dto.phoneNumber());
        }
    }

    public boolean deleteById(Long customerId) {
        boolean customerExist = customerRepository.existsById(customerId);

        if(customerExist) {
            customerRepository.deleteById(customerId);
        }
        return customerExist;
    }
}
