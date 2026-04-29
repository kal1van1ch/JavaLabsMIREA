package Lab27;

public class Tester {
    public static void main(String[] args) {
        HashMethod hashTab = new HashMethod(10);
        hashTab.hashtabInit();
//        hashTab.hashtabLookUp();
        hashTab.hashtabAdd("elem1");
        hashTab.hashtabAdd("elem2");
        hashTab.hashtabAdd("elem3");
        hashTab.hashtabAdd("elem4");
        hashTab.hashtabAdd("elem5");
        hashTab.hashtabAdd("elem6");
        hashTab.hashtabAdd("elem7");
        hashTab.hashtabAdd("elem8");
        hashTab.hashtabAdd("elem9");
        hashTab.hashtabAdd("elem10");
        hashTab.hashtabShow();
//        System.out.println(hashTab.hashtabLookUp("elem15"));
        hashTab.hashtabDelete("elem2");
        hashTab.hashtabShow();
        System.out.println(hashTab.hashtabLookUp("elem5"));
//        System.out.println(hashTab.hashtabLookUp("elem11"));
    }
}
