package com.example.student.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.student.main.skeleton.Students;
import com.example.student.main.user.User;

@Repository
public interface StudentRepository extends JpaRepository<Students, Integer>{

	Optional<Students> findByUser(User user);
	/*
	@Autowired
	private DataSource dataSource;

	public Students insertData(Students student) {
		
        System.out.println(">>> insertData() CALLED");

		String sql = "INSERT INTO students (name, age) VALUES (?, ?)";

		try (Connection conn = dataSource.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
			
            System.out.println(">>> Connected to DB: " + conn.getCatalog());
            //ps.setInt(1, student.getId());
			ps.setString(1, student.getName());
			ps.setInt(2, student.getAge());
			//ps.setBoolean(3, student.isPresent());

			ResultSet rs = ps.getGeneratedKeys();
			if(rs.next()) {
				student.setId(rs.getInt(1));
			}
			int rows = ps.executeUpdate();
            System.out.println("Rows inserted: " + rows);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return student;
	}


	public List<Students> displayData() {

		List<Students> students = new ArrayList<>();
		String sql = "SELECT * FROM students";

		try (Connection conn = dataSource.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				Students s = new Students();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setAge(rs.getInt("age"));
				//s.setPresent(rs.getBoolean("present"));
				students.add(s);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return students;
	}
	
	public void deleteById(Integer id) throws SQLException {
	    String sql = "DELETE FROM students WHERE id = ?";
	    try (Connection c = dataSource.getConnection();
	         PreparedStatement ps = c.prepareStatement(sql)) {
	        ps.setInt(1, id);
	        ps.executeUpdate();
	    }
	}

	public void update(Students s) throws SQLException {
	    String sql = "UPDATE students SET name=?, age=? WHERE id=?";
	    try (Connection c = dataSource.getConnection();
	         PreparedStatement ps = c.prepareStatement(sql)) {
	        ps.setString(1, s.getName());
	        ps.setInt(2, s.getAge());
	        //ps.setBoolean(3, s.isPresent());
	        ps.setInt(4, s.getId());
	        ps.executeUpdate();
	    }
	}
*/
}
