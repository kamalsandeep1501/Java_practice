class Vehical{
    int vehicalId;
    String brand;
    String model;
    double rentalPricePerDay;

    void displayDetail(){
        System.out.println("Vehical Id "+vehicalId);
        System.out.println("Brand "+brand);
        System.out.println("Model "+model);
        System.out.println("Price per day "+rentalPricePerDay);

    }
    double calculateRental(int days){
        return days*rentalPricePerDay;

    }
}
class Car extends Vehical{
    int seatCapacity;
    String fuelType;
}
class LuxuryCar extends Car{
    double calculateRental(int days,int extraCharge){
        return days*extraCharge*rentalPricePerDay;
    }
    
}
class Bike extends Vehical{

    double calculateRental(int days){

        if(days<=3){
           double discountPrice=rentalPricePerDay*((double)days/10);
            return days*discountPrice;
        }
        else{
            return days*rentalPricePerDay;
        }
    }
}
class Truck extends Vehical{
     double calculateRental(int days,int load){

        if(load>=20){
            double newPrice=rentalPricePerDay+load;
            return days*newPrice;
        }
        else{
            return days*rentalPricePerDay;
        }
    }

}

public class Inheritance {
    public static void main(String[] args) {

        Bike b1=new Bike();
        b1.vehicalId=101;
        b1.brand="Honda";
        b1.model="unicon";
        b1.rentalPricePerDay=300;
        b1.displayDetail();
        System.out.println("Rental Price of bike "+b1.calculateRental(2));
        
    }
    
}
