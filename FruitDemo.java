class Fruit {
    String name;
    String taste;
    String size;
    Fruit(String name, String taste, String size) {
        this.name = name;
        this.taste = taste;
        this.size = size;
    }
    void eat() {
        System.out.println("Fruit name: " + name);
        System.out.println("Fruit taste: " + taste);
    }
}
class Apple extends Fruit {
    Apple(String name, String taste, String size) {
        super(name, taste, size);
    }
    void eat() {
        System.out.println("Apple is " + taste + " in taste");
    }
}
class Orange extends Fruit {
    Orange(String name, String taste, String size) {
        super(name, taste, size);
    }
    void eat() {
        System.out.println("Orange is " + taste + " in taste");
    }
}
public class FruitDemo {
    public static void main(String[] args) {
        Apple apple = new Apple( "Apple","sweet","medium");
        Orange orange = new Orange("Orange","sour", "medium"  );
        apple.eat();
        orange.eat();
    }
}
