public class CoopItem{
    private String name;
    private double price;
    private int stock;
    
    public CoopItem(String name, double price, int stock){
    this.name = name;
    this.price = price;
    this.stock = stock;
    }
    
    public void setPrice(double price){
        if (price > 0) {
            this.price = price;
        }
    }
    public void showInfo(){
        System.out.printf("Item: %s%n", name);
        System.out.printf("Price: P%.2f%n", price);
        System.out.printf("Stock: %d%n", stock);
    }
}