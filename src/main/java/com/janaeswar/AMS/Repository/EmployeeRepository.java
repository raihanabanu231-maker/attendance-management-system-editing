package com.janaeswar.AMS.Repository;

import com.janaeswar.AMS.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

