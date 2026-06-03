import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        // ATM SIMULATION

        String[] atm = {"1.Check Balance", "2.Deposit Cash", "3.Withdraw Cash", "4.Exit"};
        double balance = 1000;
        double deposit;
        int pin = 2025;
        int withdraw;
        boolean exit = false;
        int[] choice = {1,2,3,4};

        Scanner scanner = new Scanner(System.in);

        System.out.println("--------------");
        System.out.println("WELCOME TO ATM");
        System.out.println("--------------");

        int choose;
        do {
            for (String a : atm) {
                System.out.println(a);

            }
            System.out.println("---------------------------");
            System.out.print("Enter Your Choice (1/2/3/4) : ");
            choose = scanner.nextInt();

            //Check Balance
            if (choose == choice[0]) {
                System.out.println("Your Current Balance is : ₹" + balance);

            }
            //Deposit Money
            else if (choose == choice[1]) {
                System.out.print("enter deposit amount ₹ : ");
                deposit = scanner.nextInt();
                if (deposit <= 50000) {
                    System.out.println("Money is Deposited Successfully");
                    balance += deposit;
                } else {
                    System.out.println("You can deposit Money UpTo ₹50,000rs !");
                }

                //Withdraw Money
            } else if (choose == choice[2]) {
                System.out.println("Please Enter Your PIN");
                int code = scanner.nextInt();
                if (code == pin) {
                    System.out.print("Enter Amount You Want : ");
                    withdraw = scanner.nextInt();
                    if (withdraw <= balance) {
                        System.out.println("Please Collect Your Money ₹" + withdraw);
                        balance -= withdraw;
                    } else {
                        System.out.println("The amount is Insufficient");
                    }
                } else {
                    System.out.println("WRONG PIN Please enter correct PIN ");
                }
            }

            //Exit
            else if(choose ==choice[3]){
                System.out.println(" Thank you for Using ATM, Please Visit Again ");
                exit=true;
            }

        } while(!exit);
        scanner.close();
        }
    }