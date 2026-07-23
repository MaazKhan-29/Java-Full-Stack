package A_Stream_API.Implementation;

public class Employee {

    private int id;
    private String name;
    private String department;
    private double salary;
    private int age;
    private String gender;
    private int experience;
    private String city;

    public Employee(int id, String name, String department,
                    double salary, int age, String gender,
                    int experience, String city) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
        this.gender = gender;
        this.experience = experience;
        this.city = city;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public int getExperience() {
        return experience;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", experience=" + experience +
                ", city='" + city + '\'' +
                '}';
    }
}
