
package com.ems.service;

import java.util.List;
import com.ems.model.Employee;
import com.ems.model.User;

public interface EmployeeService {

    boolean addEmployee(Employee employee);

    boolean registerEmployee(User user, Employee employee);
    
    List<Employee> getAllEmployees();

    Employee getEmployeeById(int employeeId);

    boolean updateEmployee(Employee employee);

    boolean deleteEmployee(int employeeId);

    List<Employee> searchEmployees(String keyword);

    Employee getEmployeeByUserId(int userId);
}
