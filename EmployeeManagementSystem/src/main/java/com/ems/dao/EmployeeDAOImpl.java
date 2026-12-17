
package com.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;
import com.ems.model.User;
import com.ems.util.DBConnection;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public boolean addEmployee(Employee employee) {

        String sql = "INSERT INTO employees "
                + "(user_id, employee_name, email, department, "
                + "designation, salary, contact, address, joining_date) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employee.getUserId());
            ps.setString(2, employee.getEmployeeName());
            ps.setString(3, employee.getEmail());
            ps.setString(4, employee.getDepartment());
            ps.setString(5, employee.getDesignation());
            ps.setDouble(6, employee.getSalary());
            ps.setString(7, employee.getContact());
            ps.setString(8, employee.getAddress());
            ps.setDate(9, employee.getJoiningDate());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DAOException("Error adding employee", e);
        }
    }

    @Override
    public boolean registerEmployee(User user, Employee employee) {

        String userSql = "INSERT INTO users (email, password, role) "
                + "VALUES (?, ?, ?)";

        String employeeSql = "INSERT INTO employees "
                + "(user_id, employee_name, email, department, "
                + "designation, salary, contact, address, joining_date) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            int userId;

            try (PreparedStatement userPs =
                    con.prepareStatement(userSql,
                            PreparedStatement.RETURN_GENERATED_KEYS)) {

                userPs.setString(1, user.getEmail());
                userPs.setString(2, user.getPassword());
                userPs.setString(3, "EMPLOYEE");

                userPs.executeUpdate();

                try (ResultSet rs = userPs.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException("User ID not generated");
                    }

                    userId = rs.getInt(1);
                }
            }

            try (PreparedStatement employeePs =
                    con.prepareStatement(employeeSql)) {

                employeePs.setInt(1, userId);
                employeePs.setString(2, employee.getEmployeeName());
                employeePs.setString(3, user.getEmail());
                employeePs.setString(4, employee.getDepartment());
                employeePs.setString(5, employee.getDesignation());
                employeePs.setDouble(6, employee.getSalary());
                employeePs.setString(7, employee.getContact());
                employeePs.setString(8, employee.getAddress());
                employeePs.setDate(9, employee.getJoiningDate());

                employeePs.executeUpdate();
            }

            con.commit();
            return true;

        } catch (SQLException e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
            }

            throw new DAOException("Error registering employee", e);

        } finally {

            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    // Connection cleanup
                }
            }
        }
    }

    @Override
    public List<Employee> getAllEmployees() {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees ORDER BY employee_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                employees.add(mapEmployee(rs));
            }

        } catch (SQLException e) {
            throw new DAOException("Error retrieving employees", e);
        }

        return employees;
    }

    @Override
    public Employee getEmployeeById(int employeeId) {

        String sql = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapEmployee(rs);
                }
            }

        } catch (SQLException e) {
            throw new DAOException("Error retrieving employee", e);
        }

        return null;
    }

    @Override
    public boolean updateEmployee(Employee employee) {

        String employeeSql = "UPDATE employees SET "
                + "employee_name=?, email=?, department=?, designation=?, "
                + "salary=?, contact=?, address=?, joining_date=? "
                + "WHERE employee_id=?";

        String userSql = "UPDATE users SET email=? WHERE user_id=?";

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            int employeeRows;

            try (PreparedStatement ps =
                    con.prepareStatement(employeeSql)) {

                ps.setString(1, employee.getEmployeeName());
                ps.setString(2, employee.getEmail());
                ps.setString(3, employee.getDepartment());
                ps.setString(4, employee.getDesignation());
                ps.setDouble(5, employee.getSalary());
                ps.setString(6, employee.getContact());
                ps.setString(7, employee.getAddress());
                ps.setDate(8, employee.getJoiningDate());
                ps.setInt(9, employee.getEmployeeId());

                employeeRows = ps.executeUpdate();
            }

            if (employeeRows == 0) {
                con.rollback();
                return false;
            }

            int userRows;

            try (PreparedStatement ps = con.prepareStatement(userSql)) {

                ps.setString(1, employee.getEmail());
                ps.setInt(2, employee.getUserId());

                userRows = ps.executeUpdate();
            }

            if (userRows == 0) {
                con.rollback();
                return false;
            }

            con.commit();
            return true;

        } catch (SQLException e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
            }

            throw new DAOException("Error updating employee", e);

        } finally {

            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    // Connection cleanup
                }
            }
        }
    }

    @Override
    public boolean deleteEmployee(int employeeId) {

        String findUserSql =
                "SELECT user_id FROM employees WHERE employee_id=?";

        String deleteUserSql =
                "DELETE FROM users WHERE user_id=?";

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            int userId;

            try (PreparedStatement ps =
                    con.prepareStatement(findUserSql)) {

                ps.setInt(1, employeeId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        con.rollback();
                        return false;
                    }

                    userId = rs.getInt("user_id");
                }
            }

            try (PreparedStatement ps =
                    con.prepareStatement(deleteUserSql)) {

                ps.setInt(1, userId);

                if (ps.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }
            }

            // Foreign key ON DELETE CASCADE deletes employee record.
            con.commit();
            return true;

        } catch (SQLException e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
            }

            throw new DAOException("Error deleting employee", e);

        } finally {

            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    // Connection cleanup
                }
            }
        }
    }

    @Override
    public List<Employee> searchEmployees(String keyword) {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees WHERE "
                + "employee_name LIKE ? OR email LIKE ? "
                + "OR department LIKE ? OR designation LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);
            ps.setString(4, search);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    employees.add(mapEmployee(rs));
                }
            }

        } catch (SQLException e) {
            throw new DAOException("Error searching employees", e);
        }

        return employees;
    }

    @Override
    public Employee getEmployeeByUserId(int userId) {

        String sql = "SELECT * FROM employees WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapEmployee(rs);
                }
            }

        } catch (SQLException e) {
            throw new DAOException("Error retrieving employee profile", e);
        }

        return null;
    }

    private Employee mapEmployee(ResultSet rs) throws SQLException {

        Employee employee = new Employee();

        employee.setEmployeeId(rs.getInt("employee_id"));
        employee.setUserId(rs.getInt("user_id"));
        employee.setEmployeeName(rs.getString("employee_name"));
        employee.setEmail(rs.getString("email"));
        employee.setDepartment(rs.getString("department"));
        employee.setDesignation(rs.getString("designation"));
        employee.setSalary(rs.getDouble("salary"));
        employee.setContact(rs.getString("contact"));
        employee.setAddress(rs.getString("address"));
        employee.setJoiningDate(rs.getDate("joining_date"));

        return employee;
    }
}
