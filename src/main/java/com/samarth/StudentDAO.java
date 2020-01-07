package com.samarth;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

public class StudentDAO 
{
	@Autowired
	JdbcTemplate jt;

	public JdbcTemplate getJt() {
		return jt;
	}

	public void setJt(JdbcTemplate jt) {
		this.jt = jt;
	}

	public void getAllDetails() {
		String sql = "select * from student;";
		List<Map<String,Object>> list = jt.queryForList(sql);
		System.out.println(list);
	}

	public void getDetails(int id) {
		String sql = "select * from student where studentId = ?;";
		Student res = jt.queryForObject(sql, new StudentMapper(), id);
		System.out.println(res);
	}

	private static final class StudentMapper implements RowMapper<Student> 
	{
        public Student mapRow(ResultSet rs, int rowNum) throws SQLException        
        {
            Student stud = new Student();
            stud.setStudentId(rs.getInt("studentId"));
            stud.setStudentName(rs.getString("studentName"));
            stud.setStudentAddress(rs.getString("studentAddress"));
            return stud;
        }
    }
}
