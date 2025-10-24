public class Main{
    public static Car[] getCarByBrend(Car[] cars,String brend){
        int c = 0;
        for (Car car : cars){
            if (car.getmark().equalsIgnoreCase(brend)){
                c++;
            }
        }
        Car[] res = new Car[c];
        int i = 0;
        for (Car car : cars){
            if (car.getmark().equalsIgnoreCase(brend)){
                res[i]= car;
                i++;
            }
        }
        return res;
    }
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend,int years){
        int c = 0;
        int y=2025;
        for (Car car:cars){
            int age = y - car.getyear();
            if (car.getmark().equalsIgnoreCase(brend)&&age>years){
                c++;
            }
        }
        Car[] res = new Car[c];
        int i = 0;
        for (Car car : cars){
            int age = y - car.getyear();
            if (car.getmark().equalsIgnoreCase(brend)&&age>years){
                res[i]=car;
                i++;
            }
        }
        return res;
    }
    public static void main (String [] args){
        Car[] cars ={
        new Car(123,"BMW","F70",2004,"white","AA001A"),
        new Car(124,"BMW","G26",2014,"grey","AA002A"),
        new Car(128,"Toyota","Supra A90",2017,"red","BB001A"),
        new Car(198,"Chevrolet","Camaro",1996,"white","BB992A"),
        new Car(98698,"Lada","Granta",2011,"white","SI893U"),
        new Car(98691,"Lada","vesta",2015,"black","SI893O"),
        };
        Car[] markcars = getCarByBrend(cars, "Toyota");
        for (Car car : markcars){
            System.out.println(car.getmodel());
        }
        Car[] markandyearofuse = getCarByBrendAndYearOperational(cars,"lAdA", 10);
        for (Car car : markandyearofuse){
            System.out.println(car.getmodel());
        }
    }
 


}
