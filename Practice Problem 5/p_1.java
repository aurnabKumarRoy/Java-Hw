import java.util.Scanner;

public class Car {
    private String owner;
    private String brandName;
    private String serialNumber;
    private double fuelLevel;
    private boolean isRunning;

    public Car(String owner, String brandName, String serialNumber, double fuelLevel) {
        this.owner = owner;
        this.brandName = brandName;
        this.serialNumber = serialNumber;
        this.fuelLevel = fuelLevel;
        this.isRunning = false;
    }

    public void start() {
        if (!isRunning && fuelLevel>0) {
            isRunning=true;
            System.out.println(brandName +" started.");
        } else if (fuelLevel<=0) {
            System.out.println("fuel finished");
        }
    }

    public void stop() {
        if (isRunning) {
            isRunning = false;
            System.out.println(brandName + " stopped.");
        }
    }

    public double checkFuel() {
        return fuelLevel;
    }

    public String getOwner() {
        return owner;
    }

    public String getBrandName() {
        return brandName;
    }

    public String getSerialNumber() {
        return serialNumber;
    }
}