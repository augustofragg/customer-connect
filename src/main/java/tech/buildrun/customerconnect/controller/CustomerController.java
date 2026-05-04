package tech.buildrun.customerconnect.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.buildrun.customerconnect.controller.dto.ApiResponse;
import tech.buildrun.customerconnect.controller.dto.CreateCustomerDto;
import tech.buildrun.customerconnect.controller.dto.PaginationResponse;
import tech.buildrun.customerconnect.entity.CustomerEntity;
import tech.buildrun.customerconnect.service.CustomerService;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping(value = "/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<Void> createCustomer(@RequestBody CreateCustomerDto dto) {

        CustomerEntity customer = customerService.createCustomer(dto);

        return ResponseEntity.created(
                URI.create("/customers/" + customer.getId())
        ).build();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<CustomerEntity>> findAll(@RequestParam(name="page",defaultValue = "0") Integer page,
                                                               @RequestParam(name="pageSize", defaultValue = "1") Integer pageSize,
                                                               @RequestParam(name="orderBy" , defaultValue = "desc") String orderBy,
                                                               @RequestParam(name="cpf", required = false) String cpf,
                                                               @RequestParam(name="email", required = false) String email){

        Page customerPage = customerService.findAll(page,pageSize,orderBy,email,cpf);


        return ResponseEntity.ok(new ApiResponse<>(customerPage.getContent(),new PaginationResponse(
                customerPage.getNumber(),
                customerPage.getSize(),
                customerPage.getTotalElements(),
                customerPage.getTotalPages()
        )));
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerEntity> findById(@PathVariable Long customerId) {

        Optional<CustomerEntity> customer = customerService.findById(customerId);

        return customer.isPresent() ?
                ResponseEntity.ok(customer.get()) :
                ResponseEntity.notFound().build();
    }

}
