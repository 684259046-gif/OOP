public class BankAccountDemo {

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        acc1.setAccount("Alice", "111-2-33333-4", "Savings", 1000);

        acc1.showInfo();
        System.out.println("ยอดเงินเริ่มต้น: " + acc1.getBalance());

        acc1.deposit(500);
        System.out.println("หลังฝาก 500: " + acc1.getBalance());

        acc1.withdraw(300);
        System.out.println("หลังถอน 300: " + acc1.getBalance());

        acc1.withdraw(2000); // ทดสอบถอนเกินยอดที่มี
        System.out.println("ยอดเงินคงเหลือ: " + acc1.getBalance());
    }
}