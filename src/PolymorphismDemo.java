// public class PolymorphismDemo {
    
// }

// Scenario
// We are building a Smart Home Automation System that can control different kinds of devices (Lights, Thermostats, Security Cameras, etc.).

// Each device type responds differently to commands like turnOn(), turnOff(), and performSelfCheck().

// A DeviceManager should manage all devices using polymorphism, meaning it does not need to know the exact type of device — it just calls the same method, and the device itself decides how to execute it.

// We will also add an interface for UpgradableDevice so that some devices (e.g., SecurityCamera, Thermostat) can receive firmware updates, while others (like basic LightBulbs) cannot.

// Code

// Interface for devices that can be upgraded
interface UpgradableDevice {
    void upgradeFirmware();
}

// Base abstract class
abstract class SmartDevice {
    private String deviceName;

    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceName() {
        return deviceName;
    }

    // Common actions that each device must implement
    public abstract void turnOn();
    public abstract void turnOff();
    public abstract void performSelfCheck();
}

// LightBulb class
class LightBulb extends SmartDevice {
    public LightBulb(String deviceName) {
        super(deviceName);
    }

    @Override
    public void turnOn() {
        System.out.println(getDeviceName() + " is now glowing warmly.");
    }

    @Override
    public void turnOff() {
        System.out.println(getDeviceName() + " is now switched off.");
    }

    @Override
    public void performSelfCheck() {
        System.out.println(getDeviceName() + " is checking bulb filament… OK.");
    }
}

// Thermostat class (Upgradable)
class Thermostat extends SmartDevice implements UpgradableDevice {
    public Thermostat(String deviceName) {
        super(deviceName);
    }

    @Override
    public void turnOn() {
        System.out.println(getDeviceName() + " is adjusting temperature to optimal settings.");
    }

    @Override
    public void turnOff() {
        System.out.println(getDeviceName() + " is shutting down heating/cooling.");
    }

    @Override
    public void performSelfCheck() {
        System.out.println(getDeviceName() + " is calibrating temperature sensors… OK.");
    }

    @Override
    public void upgradeFirmware() {
        System.out.println(getDeviceName() + " firmware updated to version 2.1.");
    }
}

// SecurityCamera class (Upgradable)
class SecurityCamera extends SmartDevice implements UpgradableDevice {
    public SecurityCamera(String deviceName) {
        super(deviceName);
    }

    @Override
    public void turnOn() {
        System.out.println(getDeviceName() + " is starting live stream.");
    }

    @Override
    public void turnOff() {
        System.out.println(getDeviceName() + " is shutting down and saving last recording.");
    }

    @Override
    public void performSelfCheck() {
        System.out.println(getDeviceName() + " is testing lens focus and motion detection… OK.");
    }

    @Override
    public void upgradeFirmware() {
        System.out.println(getDeviceName() + " firmware updated to version 5.4.");
    }
}

// Device Manager
class DeviceManager {
    private SmartDevice[] devices;

    public DeviceManager(SmartDevice[] devices) {
        this.devices = devices;
    }

    public void turnAllOn() {
        System.out.println("\n--- Turning all devices ON ---");
        for (SmartDevice device : devices) {
            device.turnOn();
        }
    }

    public void turnAllOff() {
        System.out.println("\n--- Turning all devices OFF ---");
        for (SmartDevice device : devices) {
            device.turnOff();
        }
    }

    public void performSystemCheck() {
        System.out.println("\n--- Performing system check on all devices ---");
        for (SmartDevice device : devices) {
            device.performSelfCheck();
        }
    }

    public void upgradeAllPossible() {
        System.out.println("\n--- Upgrading firmware where possible ---");
        for (SmartDevice device : devices) {
            if (device instanceof UpgradableDevice) {
                ((UpgradableDevice) device).upgradeFirmware();
            }
        }
    }
}

// Main class
public class PolymorphismDemo {
    public static void main(String[] args) {
        SmartDevice[] devices = {
            new LightBulb("Living Room Light"),
            new Thermostat("Bedroom Thermostat"),
            new SecurityCamera("Front Door Camera"),
            new LightBulb("Kitchen Light")
        };

        DeviceManager manager = new DeviceManager(devices);

        manager.turnAllOn();
        manager.performSystemCheck();
        manager.upgradeAllPossible();
        manager.turnAllOff();
    }
}

