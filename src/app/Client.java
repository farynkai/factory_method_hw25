package app;

public class Client {
    public void run() {
        TransportFactory carFactory = new CarFactory();
        Transport car = carFactory.createTransport();

        TransportFactory planeFactory = new PlaneFactory();
        Transport plane = planeFactory.createTransport();

        car.move();
        plane.move();
    }
}
