package Lab10;

public class Student {

    public String name;
    public String lastName;
    public String speciality;
    public int course;
    public int group;
    public int meanMark;

    public Student(String name, String lastName, String speciality, int course, int group, int meanMark){
        this.name = name;
        this.lastName = lastName;
        this.speciality = speciality;
        this.course = course;
        this.group = group;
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

    public String getSpeciality() {

        return speciality;
    }

    public void setSpeciality(String speciality) {

        this.speciality = speciality;
    }

    public int getCourse() {

        return course;
    }

    public void setCourse(int course) {

        this.course = course;
    }

    public int getGroup() {
        return group;
    }

    public void setGroup(int group) {
        this.group = group;
    }

    public int getMeanMark() {
        return meanMark;
    }

    public void setMeanMark(int meanMark) {
        this.meanMark = meanMark;
    }
}
