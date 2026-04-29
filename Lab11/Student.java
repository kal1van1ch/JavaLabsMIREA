package Lab11;
import java.util.Date;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Arrays;


public class Student {

    private String name;
    private String lastName;
    private String speciality;
    private int course;
    private int group;
    private int meanMark;
    private String[] fullDate;
    Calendar date = Calendar.getInstance();;

    public Student(String name, String lastName, String speciality, int course, int group, int meanMark, String date){
        this.name = name;
        this.lastName = lastName;
        this.speciality = speciality;
        this.course = course;
        this.group = group;
        this.meanMark = meanMark;
        this.fullDate = date.split("[\\s:\\-]+");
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


    public String toString(String command){
        switch (command){

            case "SHORT":
                date.set(
                        Integer.parseInt(fullDate[2]),
                        Integer.parseInt(fullDate[1]) - 1,
                        Integer.parseInt(fullDate[0])
                );
                return String.format("Short date: %tF%n", date);

            case "MEDIUM":
                date.set(
                        Integer.parseInt(fullDate[2]),
                        Integer.parseInt(fullDate[1]) - 1,
                        Integer.parseInt(fullDate[0]),
                        Integer.parseInt(fullDate[3]),
                        Integer.parseInt(fullDate[4])
                );
                return String.format("Medium date: %tF %tT%n", date, date);

            case "LONG":
                date.set(
                        Integer.parseInt(fullDate[2]),
                        Integer.parseInt(fullDate[1]) - 1,
                        Integer.parseInt(fullDate[0]),
                        Integer.parseInt(fullDate[3]),
                        Integer.parseInt(fullDate[4])
                );
                return String.format("Long date: %tc", date);

            default:
                return "Неверная команда";
        }
    }
}
