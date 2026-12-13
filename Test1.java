package Abstraction;

class Car{
    int no_of_tyres = 4;
    public void displayTyres(){
        System.err.println("noof tyres is:" + no_of_tyres);
    }
    public void start(){
        System.out.println("start with key");
    }
}
class Scooter{
    int no_of_tyres = 2;
    public void displayTyres(){
        System.out.println("no of tyres is:"+ no_of_tyres);

    }
    public void start(){
        System.out.println(" start with key");
    }
}
public class Test1 {
    public static void main(String[] args) {
        // object craeting for class scooter
        Scooter sc = new Scooter();
        //metod calling/accesing
        sc.displayTyres();
        sc.start();

        // object creating class car
        Car c = new Car();
        c.displayTyres();
        c.start();
    }
}
// there are so problem in this code 
// to solve this problem we us 
//abstractioon concept