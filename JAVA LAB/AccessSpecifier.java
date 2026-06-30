class AccessExample {
    public int publicVar = 10;
    private int privateVar = 20;
    protected int protectedVar = 30;
    int defaultVar = 40;

    public void displayValues() {
        System.out.println("Public Variable: " + publicVar);
        System.out.println("Private Variable: " + privateVar);
        System.out.println("Protected Variable: " + protectedVar);
        System.out.println("Default Variable: " + defaultVar);
    }
}

public class AccessSpecifier {
    public static void main(String[] args) {
        AccessExample obj = new AccessExample();

        System.out.println("Public Variable: " + obj.publicVar);
//         System.out.println(obj.privateVar);
        System.out.println("Protected Variable: " + obj.protectedVar);
        System.out.println("Default Variable: " + obj.defaultVar);

        obj.displayValues();
    }
}
