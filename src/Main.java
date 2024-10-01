interface Movable {
    void move();
}

abstract class Animal1 implements Movable {
    private int _age;
    private int _size;

    public Animal1(int age, int size) {
        this._age = age;
        this._size = size;
    }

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

    @Override
    public abstract void move();
}

class Dog1 extends Animal1 {
    public Dog1(int age, int size) {
        super(age, size);
    }

    @Override
    public int toHumanAge() {
        return getAge() * 7;
    }

    @Override
    public void move() {
        System.out.println("Dog is moving");
    }
}

class Sheep1 extends Animal1 {
    public Sheep1(int age, int size) {
        super(age, size);
    }

    @Override
    public int toHumanAge() {
        return getAge() * 5;
    }

    @Override
    public void move() {
        System.out.println("Sheep is moving");
    }
}

abstract class Animal2 {
    private int _age;
    private int _size;

    public Animal2(int age, int size) {
        this._age = age;
        this._size = size;
    }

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
        super(age, size);
    }

    @Override
    public int toHumanAge() {
        return getAge() * 7;
    }

    @Override
    public void move() {
        System.out.println("Dog is moving");
    }
}

class Sheep2 extends Animal2 implements Movable {
    public Sheep2(int age, int size) {
        super(age, size);
    }

    @Override
    public int toHumanAge() {
        return getAge() * 5;
    }

    @Override
    public void move() {
        System.out.println("Sheep is moving");
    }
}

abstract class QuadraticEquationSolver {
    private double _a;
    private double _b;
    private double _c;

    public QuadraticEquationSolver(double a, double b, double c) {
        this._a = a;
        this._b = b;
        this._c = c;
    }

    public double getA() {
        return _a;
    }

    public double getB() {
        return _b;
    }

    public double getC() {
        return _c;
    }

    public abstract double[] solve();
}

class Solver extends QuadraticEquationSolver {
    public Solver(double _a, double _b, double _c) {
        super(_a, _b, _c);
    }

    @Override
    public double[] solve() {
        double discriminant = getB()*getB() - 4*getA()*getC();

        if (discriminant < 0) {
            return new double[0];
        } else if (discriminant == 0) {
            double root = -getB() / (2*getA());
            return new double[]{root};
        } else {
            double root1 = (-getB() + Math.sqrt(discriminant)) / (2*getA());
            double root2 = (-getB() - Math.sqrt(discriminant)) / (2*getA());
            return new double[]{root1, root2};
        }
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
        System.out.println(dog2.toHumanAge());

        sheep2.move();
        System.out.println(sheep2.toHumanAge());
    }

    public static void task2() {
        Solver solver = new Solver(1, -3, 2);
        double[] roots = solver.solve();

        if (roots.length == 0) {
            System.out.println("No quadratic equation.");
        } else {
            System.out.println("Quadratic equation(s):");
            for (double root : roots) {
                System.out.println(root);
            }
        }
    }

    public static void main(String[] args) {
        // task1();
        task2();
    }
}