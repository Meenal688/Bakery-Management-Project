import java.util.*;

public class bakery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalBill = 0; 
        boolean shopping=true;
        System.out.println("\n                                            **  Bakery Shop  **");
        while(shopping){
        System.out.println("\nHello food lover! Our oven is ready - what treat shall we bring to you?");
        System.out.println("\n1.Cakes \n2.Cookies \n3.Snacks \n0.Exit");
        System.out.println("\nYour cravings, your choice! Select 1, 2, or 3 to continue");

        int sl = sc.nextInt();

        switch (sl) {
            case 1:
                System.out.println("Yohoo ! you choose cakes :)");
                System.out.println("\nWhat do you want in cakes \n1.Cakes \n2.Pastry");
                System.out.println("\nChoose number 1 or 2 to move forward");
                int se = sc.nextInt();

                switch (se) {
                    case 1:
                        boolean repeat = true;
                        while (repeat) {
                            System.out.println("\nSo here is the list of all cakes :)");
                            System.out.println("1.Butterscotch cake : Rs.350/-");
                            System.out.println("2.Chocolate cake : Rs.400/-");
                            System.out.println("3.Strawberry cake : Rs.300/-");
                            System.out.println("4.Pineapple cake : Rs.450/-");
                            System.out.println("5.Red Velvet cake : Rs.500/-");
                            System.out.println("6.Black Forest cake : Rs.250/-");
                            System.out.println("7.Rasmalai cake : Rs.600/-");
                            System.out.println("8.Vanilla cake : Rs.200/-");
                            System.out.println("0.Exit");

                            System.out.println("\nChoose the number according to your taste!!");
                            int see = sc.nextInt();
                            int price = 0;
                            String cakeName = "";

                            switch (see) {
                                case 0:
                                    repeat = false;
                                    continue; 
                                case 1: cakeName = "Butterscotch Cake"; price = 350; break;
                                case 2: cakeName = "Chocolate Cake"; price = 400; break;
                                case 3: cakeName = "Strawberry Cake"; price = 300; break;
                                case 4: cakeName = "Pineapple Cake"; price = 450; break;
                                case 5: cakeName = "Red Velvet Cake"; price = 500; break;
                                case 6: cakeName = "Black Forest Cake"; price = 250; break;
                                case 7: cakeName = "Rasmalai Cake"; price = 600; break;
                                case 8: cakeName = "Vanilla Cake"; price = 200; break;
                                default:
                                    System.out.println("Invalid choice !!");
                                    continue;
                            }

                            System.out.print("How many pounds of " + cakeName + " do you need? ");
                            int pounds = sc.nextInt();
                            int cost = pounds * price;

                            System.out.println("You selected " + pounds + " pound(s) " + cakeName + " : Rs." + cost + "/-");
                            totalBill += cost;

                        
                            System.out.println("\nDo you want one more cake? (Press 9) or Exit (Press 0)");
                            int choice = sc.nextInt();

                            if (choice == 9) {
                                continue;
                            } else if (choice == 0) {
                                repeat = false;
                            } else {
                                System.out.println("Invalid choice, exiting by default...");
                                repeat = false;
                            }
                        }
                        System.out.println("\n Your Total Bill: Rs." + totalBill + "/-");
                        break;

                    case 2:
                        System.out.println("Yoho !! you want pastry ");
                        System.out.println("\nWhat do you want in pastries?");
                        System.out.println("1.Black Forest : Rs.20 each \n2.Vanilla : Rs.10 each \n3.Pineapple : Rs.25 each \n4.Strawberry : Rs.35 each \n0.Back to main menu");
                        System.out.println("Choose from 1 to 4 according to your taste!!");

                        int choosePastry=sc.nextInt();
                        int pastryPrice=0;
                        String pastryName="";
                
                switch(choosePastry){
                    case 1 : pastryName="Black Forest"; pastryPrice=20;
                    break;
                    case 2 : pastryName="Vanilla"; pastryPrice=10;
                    break;
                    case 3 : pastryName="Pineapple"; pastryPrice=25;
                    break;
                    case 4 : pastryName="Strawberry"; pastryPrice=35;
                    break;
                    case 0 : break;
                    default : System.out.println("Invalid choice !! choose from 1 to 4");
                    continue;
                }
                if(choosePastry!=0){
                    System.out.println("How many "+pastryName+" do you want need?");
                    int qty=sc.nextInt();
                    int cost = qty*pastryPrice;
                     System.out.println("You selected "+qty+" "+pastryName+ " : Rs."+cost+"/-");
                    totalBill = totalBill+cost;
                }
                break;

                    default:
                        System.out.println("Invalid choice !! choose 1 or 2");
                        break;
                }
                break;

            case 2:
                System.out.println("Yohoo ! you choose cookies :)");
                System.out.println("\nWhat do you want in cookies?");
                System.out.println("1.Choco Chips Cookies : Rs.200 per packet \n2.Butter Cookies : Rs.250 per packet \n3.Jeera Cookies : Rs.300 per packet \n4.Nuts Cookies : Rs.400 per packet \n0.Back to main menu");
                System.out.println("Choose from 1 to 4 according to your taste!!");

                int chooseCookies=sc.nextInt();
                int cookiePrice=0;
                String cookieName="";
                
                switch(chooseCookies){
                    case 1 : cookieName="Choco Chips Cookies"; cookiePrice=200;
                    break;
                    case 2 : cookieName="Butter Cookies"; cookiePrice=250;
                    break;
                    case 3 : cookieName="Jeera Cookies"; cookiePrice=300;
                    break;
                    case 4 : cookieName="Nuts Cookies"; cookiePrice=400;
                    break;
                    case 0 : break;
                    default : System.out.println("Invalid choice !! choose from 1 to 4");
                    continue;
                }
                if(chooseCookies!=0){
                    System.out.println("How many packets do you want of "+cookieName);
                    int qty=sc.nextInt();
                    int cost = qty*cookiePrice;
                    System.out.println("You selected "+qty+" packets of "+cookieName+" : Rs."+cost+"/-");
                    totalBill = totalBill+cost;
                }
                break;

            case 3:
                System.out.println("Yohoo ! you choose snacks :)");
                System.out.println("\nWhat do you want in snacks?");
                System.out.println("1.Chips : Rs.50/- each \n2.Chocolates : Rs.100/- each \n3.Patties : Rs.30/- each \n4.Sandwhich : Rs.40/- each \n5.Pizza Slice : Rs.50/- each \n0.Back to main menu");
                System.out.println("Choose from 1 to 5 according to your taste!!");

                int chooseSnacks=sc.nextInt();
                int snacksPrice=0;
                String snackName="";
                
                switch(chooseSnacks){
                    case 1 : snackName="Chips"; snacksPrice=50;
                    break;
                    case 2 : snackName="Chocolates"; snacksPrice=100;
                    break;
                    case 3 : snackName="Patties"; snacksPrice=30;
                    break;
                    case 4 : snackName="Sandwhich"; snacksPrice=40;
                    break;
                    case 5 : snackName="Pizza Slice"; snacksPrice=50;
                    break;
                    case 0 :
                    break;
                    default : System.out.println("Invalid choice !! choose from 1 to 5");
                    continue;
                }
                if(chooseSnacks!=0){
                    System.out.println("How many "+snackName+"do you need?");
                    int qty=sc.nextInt();
                    int cost = qty*snacksPrice;
                    System.out.println("You selected "+qty+" "+snackName+ " : Rs."+cost+"/-");
                    totalBill = totalBill+cost;
                }
                break;

                case 0 :
                shopping=false;
                break;

            default:
                System.out.println("Invalid choice !! Please make your choice from 1 to 3");
        }
    }
     System.out.println("\nYour Final Total Bill: Rs." + totalBill + "/-");
        System.out.println("Thank you for shopping with us! Visit Again");
    }
}
