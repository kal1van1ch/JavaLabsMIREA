package Lab6;

public class Number3{
    public static void main(String[] args) {
        Nameable planet = new Planet("Earth");
        Nameable animal = new Animal("dog");
        Nameable flower = new Flower("romashka");
        System.out.println(planet.getName());
        System.out.println(animal.getName());
        System.out.println(flower.getName());
    }
}
