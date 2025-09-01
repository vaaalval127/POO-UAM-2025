package models;

public class Student {
    // atributos tienen un modificador de acceso (private or public)
    private String firstname;
    private String lastname;
    private String major;
    private float average;

    // modificador de acceso publico
    // Métodos - Constructor

    // el primer constructor se deja vacío
    public Student() {
    }

    // Constructor con parámetros
    public Student(String firstname, float average, String major, String lastname) {
        this.firstname = firstname;
        this.average = average;
        this.major = major;
        this.lastname = lastname;
    }

    // getter y setter

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public float getAverage() {
        return average;
    }

    public void setAverage(float average) {
        this.average = average;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    @Override
    public String toString() {
        return "Student{" +
                "firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", major='" + major + '\'' +
                ", average=" + average +
                '}';
    }
}
