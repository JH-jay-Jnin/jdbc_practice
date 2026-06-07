package edu.employee.dao;

import edu.common.JDBCUtil;
import edu.employee.vo.EmployeeVO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {

    private Connection conn = JDBCUtil.getConnection();

    @Override
    public List<EmployeeVO> getDepartmentEmployees(String deptTitle) {
        List<EmployeeVO> list = new ArrayList<>();
        String sql = """
                SELECT E.EMP_NAME, D.DEPT_TITLE, J.JOB_NAME,
                       IFNULL(CAST(E.BONUS AS CHAR), '보너스 없음') AS BONUS,
                       CASE WHEN E.ENT_YN = 'N' THEN '재직' ELSE '퇴사' END AS ENT_YN
                FROM EMPLOYEE E
                JOIN DEPARTMENT D ON E.DEPT_CODE = D.DEPT_ID
                JOIN JOB J ON E.JOB_CODE = J.JOB_CODE
                WHERE D.DEPT_TITLE = ?
                ORDER BY E.BONUS DESC
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, deptTitle);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                EmployeeVO vo = new EmployeeVO();
                vo.setEmpName(rs.getString("EMP_NAME"));
                vo.setDeptTitle(rs.getString("DEPT_TITLE"));
                vo.setJobName(rs.getString("JOB_NAME"));
                vo.setBonus(rs.getString("BONUS"));
                vo.setEntYn(rs.getString("ENT_YN"));
                list.add(vo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<EmployeeVO> getDepartmentAvgSalary() {
        List<EmployeeVO> list = new ArrayList<>();
        String sql = """
                SELECT D.DEPT_TITLE, J.JOB_NAME,
                       COUNT(*) AS employeeCount,
                       ROUND(AVG(E.SALARY)) AS avgSalary
                FROM EMPLOYEE E
                JOIN DEPARTMENT D ON E.DEPT_CODE = D.DEPT_ID
                JOIN JOB J ON E.JOB_CODE = J.JOB_CODE
                WHERE E.ENT_YN = 'N'
                GROUP BY D.DEPT_TITLE, J.JOB_NAME
                HAVING AVG(E.SALARY) >= 3000000
                ORDER BY avgSalary DESC
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                EmployeeVO vo = new EmployeeVO();
                vo.setDeptTitle(rs.getString("DEPT_TITLE"));
                vo.setJobName(rs.getString("JOB_NAME"));
                vo.setEmployeeCount(rs.getInt("employeeCount"));
                vo.setAvgSalary(rs.getInt("avgSalary"));
                list.add(vo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<EmployeeVO> getWorkingEmployees() {
        List<EmployeeVO> list = new ArrayList<>();
        String sql = """
                SELECT D.DEPT_TITLE, J.JOB_NAME, E.EMP_NAME, E.SALARY
                FROM EMPLOYEE E
                LEFT JOIN DEPARTMENT D ON E.DEPT_CODE = D.DEPT_ID
                JOIN JOB J ON E.JOB_CODE = J.JOB_CODE
                WHERE E.ENT_YN = 'N'
                ORDER BY J.JOB_NAME ASC
                LIMIT 10
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                EmployeeVO vo = new EmployeeVO();
                vo.setDeptTitle(rs.getString("DEPT_TITLE"));
                vo.setJobName(rs.getString("JOB_NAME"));
                vo.setEmpName(rs.getString("EMP_NAME"));
                vo.setSalary(rs.getInt("SALARY"));
                list.add(vo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int increaseSalary(String deptCode) {
        String sql = """
                UPDATE EMPLOYEE
                SET SALARY = SALARY * 1.1
                WHERE DEPT_CODE = ?
                """;
        int result = 0;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, deptCode);
            result = ps.executeUpdate();
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public List<EmployeeVO> getEmployeesWithoutPhone() {
        List<EmployeeVO> list = new ArrayList<>();
        String sql = """
                SELECT E.EMP_NAME,
                       IFNULL(E.PHONE, '없음') AS PHONE,
                       D.DEPT_TITLE
                FROM EMPLOYEE E
                LEFT JOIN DEPARTMENT D ON E.DEPT_CODE = D.DEPT_ID
                WHERE E.PHONE IS NULL
                ORDER BY E.EMP_NAME DESC
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                EmployeeVO vo = new EmployeeVO();
                vo.setEmpName(rs.getString("EMP_NAME"));
                vo.setPhone(rs.getString("PHONE"));
                vo.setDeptTitle(rs.getString("DEPT_TITLE"));
                list.add(vo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}