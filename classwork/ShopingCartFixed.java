public class ShoppingCarFixed {
     public static void main(string\[] args){
        try {
        int quantity = Integer.parseInt("abc");
        double price = 100.0;
        double total = quantity \* price;
        system.out.ptintln("Total: $" + total);
        }catch (NumberFormatExpection e) {
            system.out,println("invalid quantity entered. please enter a number.");
            system.out.println(" using default quantity: 1");
            double total = 100.0; //Fallback value 
            system.out.println("Total: $" + total);
        }
       system.out.println(" checkout completed successfully!");
     }
}