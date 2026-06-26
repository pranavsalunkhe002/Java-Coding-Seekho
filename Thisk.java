class Simple {
    int x, y;

    void f1(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println("f1()");
    }

    void f1(int x) {
        System.out.println("A(int)");
        System.out.println(this.y);
    }
}

class Simple2 extends Simple {
    int x, y;

    void f3() {
        this.f3(10);
        System.out.println("f3()");
    }

    void f3(int x) {
        System.out.println("B(int)");
    }
}

public class Thisk {
    public static void main(String[] args) {
        Simple2 s1 = new Simple2();
        s1.f3();
    }
}