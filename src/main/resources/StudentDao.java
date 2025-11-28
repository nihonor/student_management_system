import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {
    private String jdbc="jdbc:mysql://localhost:3306/studentdb";
    private String username="root";
    private String password="";

    private static final String INSERT_STUDENT_SQL="INSERT INTO student (name,email,course) VALUES (?,?,?)";
    private static final String SELECT_ALL_STUDENT_SQL="SELECT * FROM student";
    private static final String DELETE_STUDENT_SQL="DELETE FROM student where id=?";
    private static final String UPDATE_STUDENT_SQL="UPDATE student SET name=?,email=?,course=? WHERE id=?";

    protected Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbc,username,password);
    }

    public void addStudent(Student student) throws SQLException{
        try(Connection connection=getConnection();
            PreparedStatement statement=connection.prepareStatement(INSERT_STUDENT_SQL)
        ){
            statement.setString(1,student.getName());
            statement.setString(2,student.getEmail());
            statement.setString(3,student.getCourse());
            statement.executeUpdate();

        }
    }

    public List<Student> getAllStudents() throws SQLException{
        List<Student> students=new ArrayList<>();
        try(Connection connection=getConnection();
            PreparedStatement statement=connection.prepareStatement(SELECT_ALL_STUDENT_SQL)
        ) {
            ResultSet rs=statement.executeQuery();
            while (rs.next()){
                int id=rs.getInt("id");
                String name=rs.getString("name");
                String email=rs.getString("email");
                String course=rs.getString("course");
                students.add(new Student(id,name,email,course));

            }

        }
        return students;
    }
    public boolean deleteStudent(int id) throws SQLException{
            try(Connection connection=getConnection();
                PreparedStatement statement=connection.prepareStatement(DELETE_STUDENT_SQL)){
                statement.setInt(1,id);
                return statement.executeUpdate()>0;
            }

    }
}
