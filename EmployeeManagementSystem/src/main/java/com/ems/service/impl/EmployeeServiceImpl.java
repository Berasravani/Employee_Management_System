
package com.ems.service.impl;

import java.util.List;

import com.ems.dao.EmployeeDAO;
import com.ems.dao.EmployeeDAOImpl;
import com.ems.dao.UserDAO;
import com.ems.dao.UserDAOImpl;

import com.ems.model.Employee;
import com.ems.model.User;

import com.ems.service.EmployeeService;

public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeDAO employeeDAO = new EmployeeDAOImpl();
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public boolean addEmployee(Employee employee) {

        if (employee == null
                || employee.getEmployeeName() == null
                || employee.getEmployeeName().trim().isEmpty()
                || employee.getEmail() == null
                || employee.getEmail().trim().isEmpty()
                || employee.getUserId() <= 0
                || employee.getSalary() < 0) {

            return false;
        }

        return employeeDAO.addEmployee(employee);
    }

    @Override
    public boolean registerEmployee(User user, Employee employee) {

        if (user == null || employee == null) {
            return false;
        }

        if (user.getEmail() == null
                || user.getEmail().trim().isEmpty()) {
            return false;
        }

        if (user.getPassword() == null
                || user.getPassword().trim().isEmpty()) {
            return false;
        }

        if (employee.getEmployeeName() == null
                || employee.getEmployeeName().trim().isEmpty()) {
            return false;
        }

        if (employee.getEmail() == null
                || !employee.getEmail().trim().equalsIgnoreCase(
                        user.getEmail().trim())) {
            return false;
        }

        if (employee.getSalary() < 0) {
            return false;
        }

        if (userDAO.emailExists(user.getEmail().trim())) {
            return false;
        }

        return employeeDAO.registerEmployee(user, employee);
    }

    @Override
    public List<Employee> getAllEmployees() {

        return employeeDAO.getAllEmployees();
    }

    @Override
    public Employee getEmployeeById(int employeeId) {

        if (employeeId <= 0) {
            return null;
        }

        return employeeDAO.getEmployeeById(employeeId);
    }

    @Override
    public boolean updateEmployee(Employee employee) {

        if (employee == null
                || employee.getEmployeeId() <= 0
                || employee.getUserId() <= 0
                || employee.getEmployeeName() == null
                || employee.getEmployeeName().trim().isEmpty()
                || employee.getEmail() == null
                || employee.getEmail().trim().isEmpty()
                || employee.getSalary() < 0) {

            return false;
        }

        return employeeDAO.updateEmployee(employee);
    }

    @Override
    public boolean deleteEmployee(int employeeId) {

        if (employeeId <= 0) {
            return false;
        }

        return employeeDAO.deleteEmployee(employeeId);
    }

    @Override
    public List<Employee> searchEmployees(String keyword) {

        if (keyword == null) {
            keyword = "";
        }

        return employeeDAO.searchEmployees(keyword.trim());
    }

    @Override
    public Employee getEmployeeByUserId(int userId) {

        if (userId <= 0) {
            return null;
        }

        return employeeDAO.getEmployeeByUserId(userId);
    }
}
