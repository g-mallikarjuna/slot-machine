import java.util.Scanner;
import java.util.Random;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class SlotMachine {
    static public int balance = 0;
    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();
    static String[] rows = new String[3];
    public  static int gamesStarts(int userBalance){
        System.out.print("Place you're bets :");
        int placeBet = sc.nextInt();
        boolean checkBet = placeBet <= userBalance;
        if(!checkBet){
            System.out.println("Sorry! High Bets");
            gamesStarts(balance);
        }
        rows = spinWheel();
        showData(rows);
        int profit = getProfit();
        return ((userBalance-placeBet)+profit);
    }
    public static String[] spinWheel(){
        System.out.println("Spinning....");
        String[] setItem = {"🍉", "🍒", "🍇"} ;
        String[] rows = new String[setItem.length];
        for(int i=0; i<setItem.length; i++){
            rows[i] = setItem[random.nextInt(3)];
        }
        return rows;
    }
    public static void showData(String[] rows){
        System.out.println(" "+String.join(" | ",rows));
    }
    public static int getProfit(){
        int winProfit = 0;
        if(rows[0].equals(rows[1]) && rows[0].equals(rows[2])){
            System.out.println("You Win!");
            System.out.println("+100");
            winProfit+=100;
        }else{
            System.out.println("You lost this round!");
        }
        return winProfit;
    }


    public static void main(String[] args){

        char choice;
        boolean isRunning = true;
        System.out.print("Enter your balance");
        LocalDateTime dateTIme = LocalDateTime.now();
        DateTimeFormatter myFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm:ss");
        String currentTime = dateTIme.format(myFormat);
        balance = sc.nextInt();
        while(isRunning){
            System.out.println("##################");
            System.out.println(" 🍉 | 🍒 | 🍇 ");
            System.out.println("##################");
            System.out.print("Do you want to play 🎰?(y/n)"+currentTime);
            choice = sc.next().toLowerCase().charAt(0);
            switch(choice){
                case ('y'):
                    System.out.println("Balance "+balance);
                    balance = gamesStarts(balance);
                    break;
                case ('n'):
                    System.out.println("Your Exiting...");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Sorry!");
            }
        }
    }


}
