package edu.employee.dao;

import edu.employee.vo.EmployeeVO;

import java.util.List;

public interface EmployeeDao {
    List<EmployeeVO> getDepartmentEmployees(String deptTitle);
    List<EmployeeVO> getDepartmentAvgSalary();
    List<EmployeeVO> getWorkingEmployees();
    int increaseSalary(String deptCode);
    List<EmployeeVO> getEmployeesWithoutPhone();
}
