class BankAccount {

    private String accountName; // ชื่อเจ้าของบัญชี
    private double balance; // ยอดเงินในบัญชี
    private String accountNumber; // เลขบัญชี
    private String accountType; // ประเภทบัญชี

    void setAccount(String name, String number, String type, double money) {
        accountName = name;
        accountNumber = number;
        accountType = type;
        balance = money;
    }

    void deposit(double amount) {
        balance = balance + amount;
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("ถอนไม่ได้ ยอดเงินไม่พอ");
        }
    }

    double getBalance() {
        return balance;
    }

    void showInfo() {
        System.out.println("ชื่อ: " + accountName + " | เลขบัญชี: " + accountNumber + " | ประเภท: " + accountType);
    }
}