package Lab19;

public class Student {
    public String name;
    public String lastName;
    public int course;
    public int meanMark;

    public Student(String name, String lastName, int course, int meanMark){
        this.name = name;
        this.lastName = lastName;
        this.course = course;
        this.meanMark = meanMark;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {

        return lastName;
    }

    public void setLastName(String lastName) {

        this.lastName = lastName;
    }

    public int getCourse() {

        return course;
    }

    public void setCourse(int course) {

        this.course = course;
    }

    public int getMeanMark() {
        return meanMark;
    }

    public void setMeanMark(int meanMark) {
        this.meanMark = meanMark;
    }
}
