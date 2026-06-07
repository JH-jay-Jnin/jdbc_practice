package edu.employee.service;

import edu.employee.dao.EmployeeDao;
import edu.employee.dao.EmployeeDaoImpl;
import edu.employee.vo.EmployeeVO;

import java.util.List;
import java.util.Scanner;

public class EmployeeService {

    private Scanner sc = new Scanner(System.in);
    private EmployeeDao dao = new EmployeeDaoImpl();

    public void displayMenu() {
        int menu = 0;

        do {
            try {
                System.out.println("[직원 관리 시스템]");
                System.out.println("1. 마케팅부 직원 정보 조회");
                System.out.println("2. 부서·직급별 평균 급여 조회");
                System.out.println("3. 재직 중인 직원 목록 조회");
                System.out.println("4. 부서 급여 10% 인상");
                System.out.println("5. 휴대폰 번호 없는 직원 조회");
                System.out.println("0. 종료");
                System.out.print("메뉴 선택 >> ");

                menu = sc.nextInt();
                sc.nextLine();
                System.out.println();

                switch (menu) {
                    case 1: getDepartmentEmployees(); break;
                    case 2: getDepartmentAvgSalary(); break;
                    case 3: getWorkingEmployees(); break;
                    case 4: increaseSalary(); break;
                    case 5: getEmployeesWithoutPhone(); break;
                    case 0: System.out.println("[프로그램 종료]"); break;
                    default: System.out.println("잘못 입력하셨습니다. 메뉴를 다시 선택해주세요.");
                }

            } catch (Exception e) {
                sc.nextLine();
                e.printStackTrace();
            }
        } while (menu != 0);
    }

    private void getDepartmentEmployees() {
        System.out.print("부서명 입력 >> ");
        String deptTitle = sc.nextLine();
        List<EmployeeVO> list = dao.getDepartmentEmployees(deptTitle);
        System.out.println("사원명\t\t부서명\t\t직급명\t\t보너스율\t\t재직여부");
        for (EmployeeVO vo : list) {
            System.out.println(vo.getEmpName() + "\t\t" + vo.getDeptTitle() + "\t\t"
                    + vo.getJobName() + "\t\t" + vo.getBonus() + "\t\t" + vo.getEntYn());
        }
    }

    private void getDepartmentAvgSalary() {
        List<EmployeeVO> list = dao.getDepartmentAvgSalary();
        System.out.println("부서명\t\t직급명\t\t사원수\t\t평균급여");
        for (EmployeeVO vo : list) {
            System.out.println(vo.getDeptTitle() + "\t\t" + vo.getJobName() + "\t\t"
                    + vo.getEmployeeCount() + "\t\t" + vo.getAvgSalary());
        }
    }

    private void getWorkingEmployees() {
        List<EmployeeVO> list = dao.getWorkingEmployees();
        System.out.println("부서명\t\t직급명\t\t사원명\t\t급여");
        for (EmployeeVO vo : list) {
            String deptTitle = vo.getDeptTitle() != null ? vo.getDeptTitle() : "<null>"; // !!삼항 연산자 주의!!
            System.out.println(deptTitle + "\t\t" + vo.getJobName() + "\t\t"
                    + vo.getEmpName() + "\t\t" + vo.getSalary());
        }
    }

    private void increaseSalary() {
        System.out.print("부서코드 입력 >> ");
        String deptCode = sc.nextLine();
        int result = dao.increaseSalary(deptCode);
        System.out.println(result + "명의 급여가 10% 인상되었습니다.");
    }

    private void getEmployeesWithoutPhone() {
        List<EmployeeVO> list = dao.getEmployeesWithoutPhone();
        System.out.println("사원명\t\t휴대폰번호\t\t부서명");
        for (EmployeeVO vo : list) {
            System.out.println(vo.getEmpName() + "\t\t" + vo.getPhone() + "\t\t" + vo.getDeptTitle());
        }
    }
}