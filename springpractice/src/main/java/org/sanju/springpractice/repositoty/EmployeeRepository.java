package org.sanju.springpractice.repositoty;

import org.springframework.data.jpa.repository.JpaRepository;
import org.sanju.springpractice.entity.Employee;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
