class Bank {
    float getInterestRate() {
        return 0;
    }
}

class SBI extends Bank {
    float getInterestRate() {
        return 7.5f;
    }
}

class HDFC extends Bank {
    float getInterestRate() {
        return 8.0f;
    }
}

class ICICI extends Bank {
    float getInterestRate() {
        return 7.8f;
    }
}
public class BankOverride {
    public static void main(String[] args) {
        Bank b1 = new SBI();
        Bank b2 = new HDFC();
        Bank b3 = new ICICI();

        System.out.println("SBI interest rate: " + b1.getInterestRate());
        System.out.println("HDFC interest rate: " + b2.getInterestRate());
        System.out.println("ICICI interest rate: " + b3.getInterestRate());
    }
}