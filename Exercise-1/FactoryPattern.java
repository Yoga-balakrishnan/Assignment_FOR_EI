// Product
interface Device { void turnOn(); }

// Concrete Products
class Light implements Device {
    public void turnOn() { System.out.println("Light turned ON"); }
}
class Fan implements Device {
    public void turnOn() { System.out.println("Fan started"); }
}
class Camera implements Device {
    public void turnOn() { System.out.println("Camera recording..."); }
}

// Factory
class DeviceFactory {
    public static Device createDevice(String type) {
        switch (type.toLowerCase()) {
            case "light": return new Light();
            case "fan": return new Fan();
            case "camera": return new Camera();
            default: throw new IllegalArgumentException("Unknown device");
        }
    }
}

// Test
public class FactoryPattern {
    public static void main(String[] args) {
        Device light = DeviceFactory.createDevice("light");
        Device fan = DeviceFactory.createDevice("fan");

        light.turnOn();
        fan.turnOn();
    }
}
