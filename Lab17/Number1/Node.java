package Lab17.Number1;

public class Node {

    private Student studentInfo;
    private Node next;

    public Node(Student studentInfo, Node next){
        this.studentInfo = studentInfo;
        this.next = next;
    }

    public Student getStudentInfo() {
        return studentInfo;
    }

    public void setStudentInfo(Student studentInfo) {
        this.studentInfo = studentInfo;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
