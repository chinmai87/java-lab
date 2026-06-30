class Rectangle1 {
    int length;
    int width;


    Rectangle1(int length, int width) {
        this.length = length;
        this.width = width;
    }


    Rectangle1(Rectangle1 oldRectangle) {
        this.length = oldRectangle.length;
        this.width = oldRectangle.width;
    }

    void display() {
        System.out.println("Rectangle1: " + length + " x " + width);
    }
}

public class Copyconst {
    public static void main(String[] args) {

        Rectangle1 rect1 = new Rectangle1(10, 20);


        Rectangle1 rect2 = new Rectangle1(rect1);

        System.out.println("Original Object:");
        rect1.display();

        System.out.println("---");

        System.out.println("Copied Object:");
        rect2.display();
    }
}