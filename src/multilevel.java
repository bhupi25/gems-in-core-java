class Vehicles{
    public void start(){
        System.out.println("Vehicle is starting");
    }
}

class cars extends Vehicles{
    public void drive(){
        System.out.println("Car is driving");
    }
}

class sportsCar extends cars{
    public void street(){
        System.out.println("Street mode is on");
    }
}
class multilevel{
    public static void main(String[] args){
        sportsCar S1=new sportsCar();
        S1.start();
        S1.drive();
        S1.street();
    }
}