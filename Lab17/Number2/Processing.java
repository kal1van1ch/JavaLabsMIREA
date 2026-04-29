package Lab17.Number2;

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

        Node newElem = new Node(null, info, null);

        if(isEmpty()){
            point = newElem;
            return;
        }

        Node current = point;

        while(current.getNext() != null){
            current = current.getNext();
        }

        current.setNext(new Node(current, info, null));
    }

    public void appendAtStart(Student info){

        Node newElem = new Node(null, info, null);

        if(isEmpty()){
            point = newElem;
            return;
        }

        point = new Node(null, info, point);
    }

    public void remove(){

        if(isEmpty()){
            System.out.println("Список пуст");
            return;
        }

        if(point.getNext() == null){
            point = null;
        }

        Node current = point;

        while(current.getNext() != null){
            current = current.getNext();
        }

        current = current.getPrev();
        current.setNext(null);
    }

    public void removeFromStart(){

        if(isEmpty()){
            System.out.println("Список пуст");
            return;
        }

        if(point.getNext() == null){
            point = null;
            return;
        }

        point = point.getNext();
    }

    public void clear(){
        point = null;
    }

    public void show(){
        if(isEmpty()){
            System.out.println("Список пуст");
            return;
        }

        Node current = point;

        while(current != null){
            System.out.println(current.getStudentInfo().getName());
            System.out.println(current.getStudentInfo().getAge());
            System.out.println(current.getStudentInfo().getSpeciality());
            System.out.println();
            current = current.getNext();
        }
        System.out.println("\n\n");
    }


}
