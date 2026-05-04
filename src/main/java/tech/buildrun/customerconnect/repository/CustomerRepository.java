package tech.buildrun.customerconnect.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.buildrun.customerconnect.entity.CustomerEntity;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity,Long> {

    Page<CustomerEntity> findByEmailAndCpf(PageRequest customerRequest, String email, String cpf);

    Page<CustomerEntity> findByEmail(PageRequest customerRequest, String email);

    Page<CustomerEntity> findByCpf(PageRequest customerRequest, String cpf);
}
