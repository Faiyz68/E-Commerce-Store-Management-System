package main; // 📌 Packages requirement

// Importing our custom classes from the other folder
import products.Product;
import products.Electronics;
import products.Clothing;


// Importing Java tools
import java.util.ArrayList;
import java.util.Scanner;


public class Main{
    void main(){
        ArrayList<Product> shoppingcart = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;
        System.out.println("WELCOME TO E COMMERCE STORE ! ");
        while (isRunning) {
            System.out.println("MAIN MENU ");
            System.out.println("1. Add Smartphone (Electronics - $500.00)");
            System.out.println("2. Add Jacket (Clothing - $50.00)");
            System.out.println("3. View Cart & Checkout");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
        

        try{
            int choice =scanner.nextInt();
            if(choice == 1){
                shoppingcart.add(new Electronics("SMART PHONE", 500));
                System.out.println("SMART PHONE ADDED TO CART");
            }
            else if(choice == 2){
                shoppingcart.add(new Clothing("Jacket", 50));
                System.out.println("Jacket added to cart");
            }
            else if(choice==3){
                double total = 0;
                System.out.println("YOUR CART");
            
            for (Product item : shoppingcart){
                System.out.println("- "+item.getName()+" FINAL PRICE : $" + item.calculateFinalprice() );
                total+=item.calculateFinalprice();
            }
            System.out.println("TOTAL PRICE : " +total);
        }
            else if (choice==4){
                System.out.println("THANK YOU FOR SHOPPING WITH US!");
                isRunning=false;
            }
            else {
                System.out.println("INVALID OPTION. PLEASE CHOOSE 1-4");
            }
        } catch (Exception e){
            System.out.println("INVALID INPUT PLEASE ENTER A NUMBER ");
            scanner.next();
        }
    }
        
        scanner.close();
        
    }
}