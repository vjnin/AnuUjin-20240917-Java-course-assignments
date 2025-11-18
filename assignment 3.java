package assignment3;

import java.util.Scanner;

public class checkcard1{
	
    static class Account {
        private String name;
        private String accountNo;
        private int money;

        public Account(String name, String accountNo, int money) {
            this.name = name;
            this.accountNo = accountNo;
            this.money = money;
        }

        public void deposit(int amount) {
            if (amount > 0) {
                money += amount;
                System.out.println(amount + "won has been deposited.");
            } else {
                System.out.println("Deposit amount must be greater than 0.");
            }
        }
        
        public void withdraw(int amount) {
            if (amount <= 0) {
                System.out.println("The withdrawal amount must be greater than 0.");
            } else if (amount > money) {
                System.out.println("balance is insufficient (잔액이 부족합니다).");
            } else {
                money -= amount;
                System.out.println(amount + "won has been withdrawn.");
            }
        }

        public void info() {
            System.out.println("Customer's name: " + name);
            System.out.println("acc num : " + accountNo);
            System.out.println("balance: " + money + "won");
        }

        public String getAccountNo() {
            return accountNo;
        }
        
        public String getName() {
        	return name;
        }

        public int getMoney() {
            return money;
        }
    }

    static class CheckCard extends Account {
        private String cardNumber;
        private String cardPassword;

        public CheckCard(String name, String accountNo, int money, String cardNumber, String cardPassword) {
            super(name, accountNo, money);
            this.cardNumber = cardNumber;
            this.cardPassword = cardPassword;
        }
        
        public void withdraw(int amount, String inputCardNumber, String inputCardPassword) {
            if (!this.cardNumber.equals(inputCardNumber) || !this.cardPassword.equals(inputCardPassword)) {
                System.out.println("카드번호 또는 비밀번호가 틀립니다. (Wrong card number or password)");
                return;
            }
            
            super.withdraw(amount);
        }
        
        @Override
        public void info() {
            super.info();
            System.out.println("체크카드번호: " + cardNumber + ", 비밀번호 : " + cardPassword);
        }

        public String getCardNumber() {
            return cardNumber;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CheckCard account = null;

        while (true) {
            System.out.println("\n********** Select the transaction you want **********");
            System.out.println("1. Open an account 2. Deposit 3. Withdrawal (CheckCard) 4. Balance inquiry 5. Close");
            System.out.print("choose: ");

            int choice;
            
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Customer name : ");
                String name = sc.nextLine();
                System.out.print("Account no (~ 123-456-78910): ");
                String acc = sc.nextLine();
                System.out.print("CheckCard Number (~ 50-50-51): ");
                String cardNo = sc.nextLine();
                System.out.print("Card Password (~ 1234): ");
                String cardPw = sc.nextLine();
                System.out.print("Initial Deposit (0 if none): ");
                int money = Integer.parseInt(sc.nextLine());

                account = new CheckCard(name, acc, money, cardNo, cardPw);
                System.out.println(name + "Your CheckCard account has been created.");
                account.info();

            } else if (choice == 2) {
                if (account == null) {
                    System.out.println("You don't have an account. Please open one first.");
                    continue;
                }
                System.out.print("Deposit amount: ");
                int amt = Integer.parseInt(sc.nextLine());
                account.deposit(amt);
                account.info();

            } else if (choice == 3) {
                if (account == null) {
                    System.out.println("You don't have an account. Please open one first.");
                    continue;
                }
                System.out.print("Enter CheckCard Number: ");
                String inputCardNo = sc.nextLine();
                System.out.print("Enter Card Password: ");
                String inputCardPw = sc.nextLine();
                System.out.print("Withdrawal amount: ");
                int amt = Integer.parseInt(sc.nextLine());
                
                account.withdraw(amt, inputCardNo, inputCardPw);
                account.info();

            } else if (choice == 4) {
                if (account == null) {
                    System.out.println("You don't have an account. Please open one first.");
                    continue;
                }
                account.info();

            } else if (choice == 5) {
                System.out.println("Exit."); 
                break;

            } else {
                System.out.println("Wrong choice.");
            }
        }

        sc.close();
    }
}
