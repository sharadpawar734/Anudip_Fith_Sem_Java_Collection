public class Demo1 {

    static int amount = 6000;
    static int withdraw = 700;

    public static void main(String[] args) {
        m1();
    }

    public static void m1() {

        if (amount < withdraw) {
            throw new Bank("Insufficient balance");
        } else {
            System.out.println("Withdraw Successful");
        }
    }
}
