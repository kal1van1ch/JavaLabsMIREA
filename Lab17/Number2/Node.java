package Lab17.Number2;

public class Node {

    private Node prev;
    private Student studentInfo;
    private Node next;

    public Node(Node prev, Student studentInfo, Node next){
        this.prev = prev;
        this.studentInfo = studentInfo;
        this.next = next;
    }

    public Student getStudentInfo() {
        return studentInfo;
    }

    public void setStudentInfo(Student studentInfo) {
        this.studentInfo = studentInfo;
    }

    public Node getPrev() {
        return prev;
    }

    public void setPrev(Node prev) {
        this.prev = prev;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
