package week2;
public class Car {
    private String make;
    private int horsepower;
    private String vin;


    /**
     * @param make
     * @param horsepower
     * @param vin
     */

    public Car(String make, int horsepower, String vin){
        this.horsepower = horsepower;
        this.make = make;
        this.vin = vin;

    }

    @Override
    public String toString(){
        return "This is a " + make + ", " + "the brand of which is " + vin + ". " + "It has " + horsepower + " of horsepower ";
    }

    public Car(String vin){
        this("Ferrari", 1184, vin);
    }

    public static void main(String[] args) {
        Car c1 = new Car("Ferrari", 1184, "F80" );
        Car c2 = new Car("Corvette", 490, "C8");
        Car c3 = new Car("I70");
        System.out.println(c1.equals(c3));
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
        public void setMake(String make){
            this.make = make;
        }
        public String getMake(){
            return this.make;
        }

        public void setVin(String vin){    
            this.vin = vin;
        }

        public String getVin(){
            return this.vin;
        }
        public boolean canDrive(Days day) {
            return day.getLetter() != 'P'; 
        }

    @Override
    public boolean equals(Object o){
        if (o instanceof Car){
            Car other = (Car)o;
            return (this.horsepower == other.horsepower) && 
            (this.make).equals((other.getMake())) && 
            (this.vin).equals(other.getVin());
        }
        else return false;
    }
}

