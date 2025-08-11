// public class InterfaceDemo {
    
// // }
// // Scenario: Smart Home Automation System
// // Imagine you are building a Smart Home App.
// // Different devices — Lights, Fans, and Air Conditioners — can be turned ON or OFF remotely.

// // Common things for all devices:

// // Every device has an ID

// // Every device can be turned ON

// // Every device can be turned OFF

// // But…

// // The way they turn ON/OFF is different —

// // A Light changes brightness.

// // A Fan changes speed.

// // An AC changes temperature.

// // We don’t want to create an object of a generic "Device" class — instead, each specific device implements the behavior in its own way.


// // Step 1: Define an Interface
// interface SmartDevice {
//     void turnOn();
//     void turnOff();
//     String getDeviceId();
// }

// // Step 2: Implement the Interface for Light
// class Light implements SmartDevice {
//     private String deviceId;

//     Light(String deviceId) {
//         this.deviceId = deviceId;
//     }

//     public void turnOn() {
//         System.out.println("Light " + deviceId + " is ON with brightness set to 70%.");
//     }

//     public void turnOff() {
//         System.out.println("Light " + deviceId + " is OFF.");
//     }

//     public String getDeviceId() {
//         return deviceId;
//     }
// }

// // Step 3: Implement the Interface for Fan
// class Fan implements SmartDevice {
//     private String deviceId;

//     Fan(String deviceId) {
//         this.deviceId = deviceId;
//     }

//     public void turnOn() {
//         System.out.println("Fan " + deviceId + " is ON at speed level 3.");
//     }

//     public void turnOff() {
//         System.out.println("Fan " + deviceId + " is OFF.");
//     }

//     public String getDeviceId() {
//         return deviceId;
//     }
// }

// // Step 4: Implement the Interface for Air Conditioner
// class AirConditioner implements SmartDevice {
//     private String deviceId;

//     AirConditioner(String deviceId) {
//         this.deviceId = deviceId;
//     }

//     public void turnOn() {
//         System.out.println("AC " + deviceId + " is ON at 24°C cooling mode.");
//     }

//     public void turnOff() {
//         System.out.println("AC " + deviceId + " is OFF.");
//     }

//     public String getDeviceId() {
//         return deviceId;
//     }
// }

// // Step 5: Test the system
// public class InterfaceDemo {
//     public static void main(String[] args) {
//         SmartDevice livingRoomLight = new Light("L1");
//         SmartDevice bedroomFan = new Fan("F1");
//         SmartDevice hallAC = new AirConditioner("AC1");

//         livingRoomLight.turnOn();
//         bedroomFan.turnOn();
//         hallAC.turnOn();

//         livingRoomLight.turnOff();
//         bedroomFan.turnOff();
//         hallAC.turnOff();
//     }
// }
