package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {

    // Save Employee
    public boolean saveEmployee(Employee employee) {

        Connection connection = DBUtil.getConnection();
        String query =
                "INSERT INTO employee2 VALUES (?, ?, ?)";

        try {
            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, employee.getEmpId());
            ps.setString(2, employee.getEmpName());
            ps.setString(3, employee.getDesignation());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update Employee
    public boolean updateEmployee(Employee employee) {

        Connection connection = DBUtil.getConnection();

        String query =
                "UPDATE employee2 SET emp_name=?, designation=? WHERE emp_id=?";

        try {
            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, employee.getEmpName());
            ps.setString(2, employee.getDesignation());
            ps.setInt(3, employee.getEmpId());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Employee
    public boolean deleteEmployee(int empId) {

        Connection connection = DBUtil.getConnection();
        String query =
                "DELETE FROM employee2 WHERE emp_id=?";

        try {
            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, empId);

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Fetch One Employee
    public Employee getEmployee(int empId) {

        Connection connection = DBUtil.getConnection();
        String query =
                "SELECT * FROM employee2 WHERE emp_id=?";

        try {
            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, empId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Employee employee = new Employee();

                employee.setEmpId(rs.getInt("emp_id"));
                employee.setEmpName(
                        rs.getString("emp_name"));
                employee.setDesignation(
                        rs.getString("designation"));

                return employee;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Fetch All Employees
    public ArrayList<Employee> getAllEmployees() {

        ArrayList<Employee> list =
                new ArrayList<>();

        Connection connection = DBUtil.getConnection();
        String query = "SELECT * FROM employee2";

        try {
            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employee employee = new Employee();

                employee.setEmpId(rs.getInt("emp_id"));
                employee.setEmpName(
                        rs.getString("emp_name"));
                employee.setDesignation(
                        rs.getString("designation"));

                list.add(employee);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}