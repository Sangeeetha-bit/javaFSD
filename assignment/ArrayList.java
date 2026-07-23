import java.until.ArrayList;

class Order{
    String product;
    int quantity;

    //Constructor
    Order(String product, int quality) {
        this.product = product;
        this.quantity =quantity;
    }
 
 //isplay order
 void display(){
    System.out.println("Product:" + product +,"Quantity:" + quantity);
 }
}

public class EcommerceOrder{
    public static void main(Sring[] args){
        //Create ArrayList
        ArrayList<Order>orders = new
    ArrayList<>();
    //Add orders
    orders.add(new Order("Laptop",1));
    orders.add(new Order("Mouse",2));
    orders.add(new Order("Keyboard", 1));

    try {
        System.out.print("Customer Orders:");
        //Display all orders
        for (Order o:orders) {
            o.dispaly();
        }
        // Display a selected order
        System.out.println("/nSelected Orders:");
        order.get(o).display();
    }

    //Access an invalid order 
    System.out.println("\nChecking another order...");
    orders.get(5).display();

}catch
(IndexOutOfBoundsException e){
    Syste.out.println("Error:order not found")
}
System.out.println("\")
}
