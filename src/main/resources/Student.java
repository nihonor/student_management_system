public class Student {
    private int id;
    private string name;
    private string email;
    private string course;



    public Student(int id, string name, string email, string course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }
    public int getId() {
        return id;
    }

    public string getCourse() {
        return course;
    }

    public string getEmail() {
        return email;
    }

    public string getName() {
        return name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(string name) {
        this.name = name;
    }

    public void setEmail(string email) {
        this.email = email;
    }

    public void setCourse(string course) {
        this.course = course;
    }

}
