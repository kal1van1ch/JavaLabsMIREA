package Lab17.Number1;

public class Processing {

    private Node point;

    public Processing(){
        this.point = null;
    }

    public boolean isEmpty(){
        if(point == null){
            return true;
        }
        return false;
    }

    public void append(Student info){

        Node newElement = new Node(info, null);

        if(isEmpty()){
            point = newElement;
            return;
        }

        Node current = point;

        while(current.getNext() != null){
            current = current.getNext();
        }

        current.setNext(newElement);
    }

    public void remove(){

        if(isEmpty()){
            System.out.println("Список пуст");
            return;
        }

        if(point.getNext() == null){
            point = null;
            return;
        }

        Node current = point;

        while(current.getNext().getNext() != null){
            current = current.getNext();
        }

        current.setNext(null);
    }

    public void showNode(){
        if(isEmpty()){
            System.out.println("Список пуст");
            return;
        }

        Node current = point;

        while(current != null){
            System.out.println(current.getStudentInfo().getName());
            System.out.println(current.getStudentInfo().getAge());
            System.out.println(current.getStudentInfo().getSpeciality());
            System.out.println("");
            current = current.getNext();
        }
        System.out.println("\n\n");
    }

    public void clear(){
        point = null;
    }
}
