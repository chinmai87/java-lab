class DisplayDemo {

    void display(String text) {
        System.out.println("String value: " + text );
    }

    void display(int number) {
        System.out.println("Integer value: " + number);
    }

    public static void main(String[] args) {
        DisplayDemo obj = new DisplayDemo();

        obj.display("Hello");
        obj.display(100);
    }
}

