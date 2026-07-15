import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner SC =new Scanner(System.in);
        int totalPrice=0;
        double totalAfterDiscount=0;
        int selected;
        int quantity;
        double discount=0;
        double payment=0;
        int totalCoffee=0;
        int totalTea=0;
        int totalHotChocolate=0;
        int totalWater=0;

        do{
            totalPrice = 0;
            totalAfterDiscount = 0;
            discount = 0;
            payment = 0;

            System.out.println("please select your order");
            System.out.println("1. Coffee - 50 ");
            System.out.println("2. Tea - 35 ");
            System.out.println("3. Hot Chocolate - 60 ");
            System.out.println("4. Water - 20");
            System.out.println("5. Exit");
            selected = SC.nextInt();
            if(selected<1 || selected>5){
                System.out.println("Invalid Option.");
                continue;

            }
            if (selected == 5) {
                System.out.println("Thank you for using our café!");
                break;
            }
            System.out.println("please enter the quantity you want");
            quantity = SC.nextInt();
            if(quantity<=0 ){
                System.out.println("Invalid Quantity.");
                continue;
            }

            switch (selected){
                case 1 :
                    totalPrice = 50* quantity;
                    totalCoffee += quantity;
                    if (quantity>5){
                        totalCoffee += 1;

                    }
                    break;
                case 2 :
                    totalPrice = 35* quantity;
                    totalTea += quantity;
                    break;
                case 3 :
                    totalPrice = 60* quantity;
                    totalHotChocolate += quantity;
                    break;
                case 4 :
                    totalPrice = 20* quantity;
                    totalWater += quantity;
                    break;
                case 5 :
                    break ;
                    
            }
            if (totalPrice>=300){
                discount=.15 * totalPrice;
                totalAfterDiscount = totalPrice - discount;

            } else if (totalPrice>=150) {
                discount=.10 * totalPrice;
                totalAfterDiscount = totalPrice - discount;
            }else {
                totalAfterDiscount = totalPrice;
            }
            while (payment<=0 || payment<totalAfterDiscount){
                System.out.println("your total amount is "+ totalPrice +", After Discount is "+totalAfterDiscount+", please pay.");
                payment= SC.nextInt();
            }
            System.out.println();
            System.out.println("*** Receipt ***");
            switch (selected){
                case 1 :
                    System.out.println("Drink: Coffee");
                    break;
                case 2 :
                    System.out.println("Drink: Tea");
                    break;
                case 3 :
                    System.out.println("Drink: Hot Chocolate");
                    break;
                case 4 :
                    System.out.println("Drink: Water");
                    break;
            }
            System.out.print("Quantity: "+ quantity);
            if (quantity>5 && selected == 1){
                System.out.print(" + you get  1 free Coffee");

            }
            System.out.println();
            System.out.println("Total: "+ totalPrice);
            System.out.println("Discount: "+ discount);
            System.out.println("Final Price: "+ totalAfterDiscount);
            System.out.println("Amount Paid: "+ payment);
            System.out.println("Charge: "+ (payment-totalAfterDiscount));
            System.out.println();
        }while (selected != 5);

        System.out.println();
        System.out.println("*** number of total sales ***");
        System.out.println("Drink Coffee: "+ totalCoffee);
        System.out.println("Drink Tea: "+ totalTea);
        System.out.println("Drink Hot Chocolate: "+ totalHotChocolate);
        System.out.println("Drink Water: "+ totalWater);


    }
}