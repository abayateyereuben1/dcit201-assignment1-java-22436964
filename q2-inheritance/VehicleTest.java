// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] transportList = new Vehicle[4];

        transportList[0] = new Trotro("ER-1234-22", 18, 5.00, "Nkawkaw - Tafo");
       transportList[1] = new Taxi("GW-5678-21", 10.00, true);
       transportList[2] = new IntercityBus("AS-9012-23", 45, 50.00, true);
        transportList[3] = new VipBus("GE-3456-24", 35, 80.00, true, true);

        for (int i = 0; i < transportList.length; i++) {
            System.out.println(transportList[i].getDetails());
            System.out.println("Fare for 20 km: GHS " + transportList[i].calculateFare(20));
        }
    }
}