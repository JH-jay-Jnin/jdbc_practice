package edu.common;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class JDBCUtil {
    // 수업 JDBCUtil 참고하여 작성함
    private static Connection conn = null;

    static {
        try {
            Properties properties = new Properties();
            properties.load(JDBCUtil.class.getResourceAsStream("/application.properties"));

            String driver = properties.getProperty("driver");
            String url = properties.getProperty("url");
            String id = properties.getProperty("id");
            String password = properties.getProperty("password");

            Class.forName(driver);
            conn = DriverManager.getConnection(url, id, password);
            conn.setAutoCommit(false); // 오토커밋 끄기
        } catch (Exception e) {
            // 연결 실패 시 스택 트레이스 출력
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        return conn;
    }

    /**
     * 데이터베이스 연결을 종료하는 메서드
     * - 애플리케이션 종료 시 또는 명시적인 연결 종료 시 호출
     * - 연결이 이미 닫혀있거나 null인 경우 안전하게 처리
     */
    public static void close() {
        try {
            if (conn != null) {
                conn.close();  // 연결 종료
                conn = null;   // 객체 참조 제거
            }
        } catch (SQLException e) {
            // 연결 종료 중 오류 발생 시 스택 트레이스 출력
            e.printStackTrace();
        }
    }
}