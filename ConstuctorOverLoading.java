class Laptop {
    String brand;
    int price;
    int ram;
    int storage;
    Laptop(){
        brand="unknown";
        price=0;
        ram=0;
        storage=0;

    }
    Laptop(String brand){
        this.brand=brand;
    }
    Laptop(String brand,int price){
        this.brand=brand;
        this.price=price;
    }
    Laptop(String brand,int ram,int storage){
        this.brand=brand;
        this.ram=ram;
        this.storage=storage;
    }
    void displayDetail(){
        System.out.println("Laptop Detail ");
        System.out.printf("Brand name %s\n",brand);
        System.out.printf("Price %d\n",price);
        System.out.printf("RAM %d GB\n",ram);
        System.out.printf("Storage %d GB\n",storage);
        System.out.println();
    }
    
}
class Rectangle {

    
}
public class ConstuctorOverLoading {
    public static void main(String[] args) {
        Laptop l1= new Laptop("Dell");
        Laptop l2=new Laptop("Dell",25000);
        Laptop l3= new Laptop("Dell",16,80);
        l1.displayDetail();
        l2.displayDetail();
        l3.displayDetail();
    }
}
