class Vehicle{
            String brand;
            int year;
}
class Car extends Vehicle{
            int seats;
}
public class MainApp{
            public static void main(String [] args){
                Car car = new Car ();
                car.brand = "Mazda";
                car.year = 2019;
                car.seats = 4;
                System.out.println("Brand:" + " " + car.brand);
                System.out.println("Year:" + " " + car.year);
                System.out.println("Seats:" + " " + car.seats);
            }
}
            
    
    