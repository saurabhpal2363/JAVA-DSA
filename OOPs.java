class Pen {
    String color;
    String type;

    Pen() {

    }
    Pen(Pen p2) {
        this.color = p2.color;
        this.type = p2.type;
    }

    public void printFunc() {
        System.out.println(this.color);
        System.out.println(this.type);
    }
}

public class OOPs {
    public static void main(String args[]) {
        Pen p1 = new Pen();
        p1.color = "Blue";
        p1.type = "Gel";

        Pen p2 = new Pen(p1);
        p2.printFunc();
    }
}
