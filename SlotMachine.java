import java.util.Scanner;
import java.util.Random;

public class SlotMachine {
    public static void main(String[] args){
        int bet;
        String [] row;
        int balance;
        int payout;
        String playagain;
        System.out.println("*************");

        System.out.println("Welcome To Slot Game !");
        System.out.println("*************");
        System.out.println("Symbol: 🍔 🍗 🍿 🧀 🍚");
        System.out.println("*************");
        Scanner io = new Scanner(System.in);
System.out.println("Please Enter your money :");
balance=io.nextInt();
System.out.println("The you have a balance: "+balance);


        while(balance>0){

            System.out.println("Enter Your Bet Amount :");
            bet=io.nextInt();

            io.nextLine();


            if(bet>balance){
                System.out.println("The Incufficient  balance");
                continue;
            }
            else if(bet<=0){
                System.out.println("The bet amount must be positive");

            }
            else{
                balance-=bet;
            }
            System.out.println("Spinning");
            System.out.println("*************");
            row=spinrow();
            display(row);
            payout=payout(row,bet);
            if(payout>0){
                System.out.println("You Are Winner 😍 !");
                balance+=payout;


            }
            else{
                System.out.println("Sorry you are failed 😥");

            }
            System.out.println("The you have balance : "+balance);
            System.out.println("Do You Want to Try again (press Y/N) ");
            playagain=io.nextLine().toUpperCase();



            if(!playagain.equals("Y")){
                break;

            }

        }
        System.out.println("The you have new  balance : "+balance);
        System.out.println("Thank You For Playing Us");





    }
    static String[] spinrow(){
        String[] symbols ={"🍔","🍗","🍿","🧀","🍚"};
        String[] row= new String[3];
        Random rand = new Random();
        for(int i=0;i<3;i++){
            row[i]=symbols[rand.nextInt(symbols.length)];


        }
        return  row;


    }

    static int payout(String[] row,int bet) {
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "🍔" -> bet *= 2;
                case "🍚" -> bet *= 3;
                case "🍗" -> bet *= 4;
                case "🧀" -> bet *= 5;
                case "🍿" -> bet *= 6;
                default -> 0;


            };

        } else if (row[0].equals(row[1])) {

            return switch (row[0]) {
                case "🍔" -> bet *= 2;
                case "🍚" -> bet *= 2;
                case "🍗" -> bet *= 3;
                case "🧀" -> bet *= 4;
                case "🍿" -> bet *= 5;
                default -> 0;


            };

        } else if (row[1].equals(row[2])) {
            return switch (row[1]) {
                case "🍔" -> bet *= 2;
                case "🍚" -> bet *= 2;
                case "🍗" -> bet *= 3;
                case "🧀" -> bet *= 4;
                case "🍿" -> bet *= 5;
                default -> 0;


            };

        }else if (row[0].equals(row[2])) {
            return switch (row[0]) {
                case "🍔" -> bet *= 1;
                case "🍚" -> bet *= 2;
                case "🍗" -> bet *= 3;
                case "🧀" -> bet *= 4;
                case "🍿" -> bet *= 5;
                default -> 0;


            };

        }
            return 0;

    }
    static void display(String[] row){

        System.out.println(" "+String.join("    | ",row));


    }



}
