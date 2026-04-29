package Lab13;

public class Person {

    private String name;
    private String surname;
    private String patronymic;

    public Person(){
        this.surname = null;
        this.name = null;
        this.patronymic = null;
    }

    public Person(String surname){
        this.surname = surname;
        this.name = null;
        this.patronymic = null;
    }

    public Person(String surname, String name){
        this.surname = surname;
        this.name = name;
        this.patronymic = null;
    }

    public Person(String surname, String name, String patronymic){
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
    }

    public void getFullName(){
        StringBuilder sb = new StringBuilder();

        if(surname != null){
            sb.append(surname);
        }
        else{
            sb.append("Null");
        }

        sb.append(".");

        if(name != null){
            sb.append(name.charAt(0));
        }
        else{
            sb.append("Null");
        }

        sb.append(".");

        if(patronymic != null){
            sb.append(patronymic.charAt(0));
        }
        else{
            sb.append("Null");
        }

        System.out.println(sb);
    }
}
