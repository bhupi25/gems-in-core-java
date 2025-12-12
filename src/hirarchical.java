class vehical{
    public void start(){
        System.out.println("Vehical is ready to go");
    }
}

class car extends vehical{
    public void drive(){
        System.out.println("car is moving fast");
    }
}

class bike extends vehical{
    public void sport(){
        System.out.println("ready to take sport mode");
    }
}

 class hirarchical {
    public static void main(String[] args){
        car c1 = new car();
        c1.start();
        c1.drive();

        bike b1 = new bike();
        b1.start();

        b1.sport();
    }
}
