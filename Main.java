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
    public static void main (String [] args){
        Car[] cars ={
        new Car(123,"BMW","F70",2004,"white","AA001A"),
        new Car(124,"BMW","G26",2014,"grey","AA002A"),
        new Car(128,"Toyota","Supra A90",2017,"red","BB001A"),
        new Car(198,"Chevrolet","Camaro",1996,"white","BB992A"),
        };
        Car[] markcars = getCarByBrend(cars, "Lamborghini");
        for (Car car : markcars){
            System.out.println(car.getmodel());
        }
    }
 


}
