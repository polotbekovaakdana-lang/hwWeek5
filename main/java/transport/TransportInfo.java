package transport;

public class TransportInfo {
    public static void main(String[] args) {
        Transport transport = new Transport();

        Transport boat = new Boat();
        boat.transportMotion();

        Transport car = new Car();
        car.transportMotion();

        Transport plane = new Plane();
        plane.transportMotion();
    }
}