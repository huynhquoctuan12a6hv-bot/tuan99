package DAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Model.Students;
import database.DBConnection;

public class StudentDAO {
	public void addStudent(Students s) {
    	try {
    		Connection conn = DBConnection.getConnection();
    		
    		String sql= "INSERT INTO students VALUES(?,?,?,?,?,?)";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
    		
    		ps.setString(1, s.getStudentId());
    		ps.setString(2, s.getFullName());
    		ps.setDate(3, s.getBirthDate());
    		ps.setString(4, s.getMajor());
    		ps.setDouble(5, s.getGpa());
    		ps.setString(6, s.getClassName());
    		ps.executeUpdate();
    		
    		System.out.println("Added student.");
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    
    }
	public void deleteStudent(String id) {

	    String sql = "DELETE FROM students WHERE student_id=?";

	    try (
	        Connection conn = DBConnection.getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql)
	    ) {

	        // gán mã sinh viên cần xóa
	        ps.setString(1, id);

	        // thực thi lệnh DELETE
	        int rows = ps.executeUpdate();

	        // kiểm tra kết quả
	        if (rows > 0) {
	            System.out.println("Xóa sinh viên thành công!");
	        } else {
	            System.out.println("Không tìm thấy sinh viên để xóa.");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	    public List<Students> getAllStudents() {

	        List<Students> list = new ArrayList<>();

	        try (Connection conn = DBConnection.getConnection();
	             Statement st = conn.createStatement()) {

	            ResultSet rs = st.executeQuery("SELECT * FROM students");

	            while (rs.next()) {

	                Students s = new Students(
	                        rs.getString("student_id"),
	                        rs.getString("full_name"),
	                        rs.getDate("birth_date"),
	                        rs.getString("major"),
	                        rs.getDouble("gpa"),
	                        rs.getString("class_name")
	                );

	                list.add(s);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return list;
	    }

	    public List<Students> getStudentsByClass(String className) {

	        List<Students> list = new ArrayList<>();

	        String sql = "SELECT * FROM students WHERE class_name=?";

	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, className);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {

	                Students s = new Students(
	                        rs.getString("student_id"),
	                        rs.getString("full_name"),
	                        rs.getDate("birth_date"),
	                        rs.getString("major"),
	                        rs.getDouble("gpa"),
	                        rs.getString("class_name")
	                );

	                list.add(s);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return list;
	    }

}
