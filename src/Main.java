interface Movable {
    void move();
}

abstract class Animal1 implements Movable {
    private int _age;
    private int _size;

    abstract int toHumanAge();

    public int getAge() {
        return _age;
    }

    public void setAge(int age) {
        _age = age;
    }

    public int getSize() {
        return _size;
    }

    public void setSize(int size) {
        _size = size;
    }

    public void move() {
        System.out.println("Animal is moving");
    }
}

class Dog1 extends Animal1 {
    public Dog1(int age, int size) {
        setAge(age);
        setSize(size);
    }

    public int toHumanAge() {
        return getAge() * 7;
    }

    public void move() {
        System.out.println("Dog is moving");
    }
}

class Sheep1 extends Animal1 {
    public Sheep1(int age, int size) {
        setAge(age);
        setSize(size);
    }

    public int toHumanAge() {
        return getAge() * 5;
    }

    public void move() {
        System.out.println("Sheep is moving");
    }
}

abstract class Animal2 {
    private int _age;
    private int _size;



    abstract int toHumanAge();

    public int getAge() {
        return _age;
    }

    public void setAge(int age) {
        _age = age;
    }

    public int getSize() {
        return _size;
    }

    public void setSize(int size) {
        _size = size;
    }
}

class Dog2 extends Animal2 implements Movable {
    public Dog2(int age, int size) {
        setAge(age);
        setSize(size);
    }

    public int toHumanAge() {
        return getAge() * 7;
    }

    public void move() {
        System.out.println("Dog is moving");
    }
}

class Sheep2 extends Animal2 implements Movable {
    public Sheep2(int age, int size) {
        setAge(age);
        setSize(size);
    }

    public int toHumanAge() {
        return getAge() * 5;
    }

    public void move() {
        System.out.println("Sheep is moving");
    }
}

public class Main {
    public static void task1() {
        Dog1 dog1 = new Dog1(2, 50);
        Sheep1 sheep1 = new Sheep1(3, 30);

        dog1.move();
        System.out.println(dog1.toHumanAge());

        sheep1.move();
        System.out.println(sheep1.toHumanAge());

        Dog2 dog2 = new Dog2(3, 25);
        Sheep2 sheep2 = new Sheep2(5, 15);

        dog2.move();
        System.out.println(dog1.toHumanAge());

        sheep2.move();
        System.out.println(sheep2.toHumanAge());
    }

    public static void main(String[] args) {
        task1();
    }
}