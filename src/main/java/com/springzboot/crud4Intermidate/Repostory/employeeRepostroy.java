package com.springzboot.crud4Intermidate.Repostory;

import com.springzboot.crud4Intermidate.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface employeeRepostroy extends JpaRepository<Employee, Long> {


    boolean existsByEmailAndDeletedFalse(String email);

    boolean existsByEmployeeCodeAndDeletedFalse(String employeeCode);

    List<Employee> findAllByDeletedFalse();

    boolean existsByEmployeeCodeAndIdNotAndDeletedFalse(String employeeCode, Long id);

    boolean existsByEmailAndIdNotAndDeletedFalse(String email, Long id);

    Employee findByIdAndDeletedFalse(Long id);

//    Employee findByIdAndDeletedFalse(Long id);

    List<Employee> findByDeletedTrue();

    Employee findByIdAndDeletedTrue(Long id);
}
