package Lab9;

public class Student implements Comparable<Student>{

    protected String name;
    protected int age;

    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    @Override
    public int compareTo(Student other) {
        return this.age - other.age;
    }
}
