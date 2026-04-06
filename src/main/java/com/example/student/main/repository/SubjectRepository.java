package com.example.student.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.student.main.skeleton.Subjects;

@Repository
public interface SubjectRepository extends JpaRepository<Subjects, Integer>{}

	/*@Autowired
	private DataSource dataSource;

	public Subjects insertData(Subjects subjects) throws SQLException {
		String sql = "INSERT INTO subjects (id, name) VALUES (?, ?)";

		try (Connection conn = dataSource.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

			ps.setInt(1, subjects.getId());
			ps.setString(2, subjects.getName());

			ResultSet rs = ps.getGeneratedKeys();
			if (rs.next()) {
				subjects.setId(rs.getInt(1));
			}
			int rows = ps.executeUpdate();
			System.out.println(rows);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return subjects;
	}

	public List<Subjects> displayData() {

		List<Subjects> subjects = new ArrayList<>();
		String sql = "SELECT * FROM subjects";

		try (Connection conn = dataSource.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				Subjects s = new Subjects();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				subjects.add(s);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return subjects;
	}

	public void deleteById(Integer id) throws SQLException {
		String sql = "DELETE FROM subjects WHERE id = ?";
		try (Connection c = dataSource.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	public void update(Subjects s) throws SQLException {
		String sql = "UPDATE subjects SET name=?, age=? WHERE id=?";
		try (Connection c = dataSource.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, s.getId());
			ps.setString(2, s.getName());
			ps.executeUpdate();
		}
	}
}*/
