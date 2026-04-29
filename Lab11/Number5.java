package Lab11;


public class Number5 {
    public static void main(String[] args) {
        ToKnowTheTime time = new ToKnowTheTime();

        time.setArray();
        time.setLinked();

        time.addInlinkedList();
        time.addInArrayList();
        System.out.println();
        time.addAtStartOfLinkedList();
        time.addAtStartOfArrayList();
        System.out.println();
        time.deleteFromLinkedList();
        time.deleteFromArrayList();
        System.out.println();
        time.deleteFromStartOfLinkedList();
        time.deleteFromStartOfArrayList();
        System.out.println();
        time.addInMiddleOfLinkedList();
        time.addInMiddleOfArrayList();
        System.out.println();
        time.deleteFromMiddleOfLinkedList();
        time.deleteFromMiddleOfArrayList();
        System.out.println();
        time.findInLinkedListByIndex();
        time.findInArrayListByIndex();
        System.out.println();
        time.findInLinkedListByValue();
        time.findInArrayListByValue();
    }
}
