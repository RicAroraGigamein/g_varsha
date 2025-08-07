// SCENARIO: "SmartCity Automation System"
// You are developing a system for a SmartCity Automation platform that handles:

// Main components:
// People (citizens, employees, visitors)

// City Services (Garbage Collection, Water Supply, Traffic Control, Power Supply)

// Buildings (Hospitals, Schools, Offices)

// Transport (Bus, Metro, Taxi)

// Smart Devices (Sensors, CCTV, Smart Lights)

// 🧠 Your Job:
// For each of the below, decide which type of inheritance fits best, then design your class hierarchy accordingly.

// 🧩 Design Challenges:
// 1. 🧍‍♂️ People
// All types of people share name, age, and ID.

// Citizens have an address and utility bills.

// Employees (like municipal workers) have departments.

// Visitors have a purpose and entry duration.

// 🔍 Ask yourself: Are all these "People"? Do they need to inherit from a base Person class?

// 2. 🏢 Buildings
// All buildings have a name and location.

// Hospitals have doctors and patients.

// Schools have students and teachers.

// Offices have employees and departments.

// 🔍 Are these all specialized types of buildings? What does that suggest?

// 3. 🚎 Transport System
// All transport types have vehicle number and route.

// Metro and Bus have different schedules.

// Taxi has a driver and fare meter.

// Metro trains have automated driving systems that are common in advanced cities.

// 🔍 Can you go from Transport → Metro → AutoMetro? (Multilevel?)

// 4. ⚙️ City Services
// All services have service ID and department.

// GarbageCollection, WaterSupply, TrafficControl are managed by different service types.

// All of them report to a single system dashboard.

// 🔍 Do they behave similarly but have individual logic? Would hierarchical inheritance help?

// 5. 📡 Smart Devices
// All devices have device ID, location, and status.

// SmartLights adjust brightness.

// CCTV records footage.

// Sensors monitor temperature, pollution, etc.



public class SmartCitySystem {

    // ========== PEOPLE SECTION ==========

    // Base Class
    static class Person {
        String name;
        int age;
        String id;

        public Person(String name, int age, String id) {
            this.name = name;
            this.age = age;
            this.id = id;
        }

        public void introduce() {
            System.out.println("Name: " + name + ", Age: " + age + ", ID: " + id);
        }
    }

    // Single Inheritance
    static class Citizen extends Person {
        String address;
        double utilityBill;

        public Citizen(String name, int age, String id, String address, double utilityBill) {
            super(name, age, id);
            this.address = address;
            this.utilityBill = utilityBill;
        }

        public void showCitizenDetails() {
            introduce();
            System.out.println("Address: " + address + ", Utility Bill: ₹" + utilityBill);
        }
    }

    // Hierarchical Inheritance
    static class Visitor extends Person {
        String purpose;
        int durationInDays;

        public Visitor(String name, int age, String id, String purpose, int durationInDays) {
            super(name, age, id);
            this.purpose = purpose;
            this.durationInDays = durationInDays;
        }

        public void showVisit() {
            introduce();
            System.out.println("Purpose: " + purpose + ", Duration: " + durationInDays + " days");
        }
    }

    static class Employee extends Person {
        String department;

        public Employee(String name, int age, String id, String department) {
            super(name, age, id);
            this.department = department;
        }

        public void showJob() {
            introduce();
            System.out.println("Department: " + department);
        }
    }

    // ========== BUILDING SECTION ==========

    static class Building {
        String name;
        String location;

        public Building(String name, String location) {
            this.name = name;
            this.location = location;
        }

        public void showBuilding() {
            System.out.println("Building: " + name + " at " + location);
        }
    }

    static class Hospital extends Building {
        int doctors;
        int patients;

        public Hospital(String name, String location, int doctors, int patients) {
            super(name, location);
            this.doctors = doctors;
            this.patients = patients;
        }

        public void showHospital() {
            showBuilding();
            System.out.println("Doctors: " + doctors + ", Patients: " + patients);
        }
    }

    static class School extends Building {
        int students;
        int teachers;

        public School(String name, String location, int students, int teachers) {
            super(name, location);
            this.students = students;
            this.teachers = teachers;
        }

        public void showSchool() {
            showBuilding();
            System.out.println("Students: " + students + ", Teachers: " + teachers);
        }
    }

    static class Office extends Building {
        int employees;

        public Office(String name, String location, int employees) {
            super(name, location);
            this.employees = employees;
        }

        public void showOffice() {
            showBuilding();
            System.out.println("Employees: " + employees);
        }
    }

    // ========== TRANSPORT SECTION ==========

    static class Transport {
        String vehicleNo;
        String route;

        public Transport(String vehicleNo, String route) {
            this.vehicleNo = vehicleNo;
            this.route = route;
        }

        public void showTransport() {
            System.out.println("Vehicle: " + vehicleNo + " on Route: " + route);
        }
    }

    static class Metro extends Transport {
        String schedule;

        public Metro(String vehicleNo, String route, String schedule) {
            super(vehicleNo, route);
            this.schedule = schedule;
        }

        public void showMetro() {
            showTransport();
            System.out.println("Schedule: " + schedule);
        }
    }

    // Multilevel Inheritance
    static class AutoMetro extends Metro {
        boolean autoDriveEnabled;

        public AutoMetro(String vehicleNo, String route, String schedule, boolean autoDriveEnabled) {
            super(vehicleNo, route, schedule);
            this.autoDriveEnabled = autoDriveEnabled;
        }

        public void showAutoMetro() {
            showMetro();
            System.out.println("Auto-Driving: " + (autoDriveEnabled ? "Enabled" : "Disabled"));
        }
    }

    // ========== SMART DEVICES SECTION ==========

    static class SmartDevice {
        String deviceId;
        String location;

        public SmartDevice(String deviceId, String location) {
            this.deviceId = deviceId;
            this.location = location;
        }

        public void showDevice() {
            System.out.println("Device ID: " + deviceId + ", Location: " + location);
        }
    }

    // Hierarchical Inheritance
    static class SmartLight extends SmartDevice {
        int brightness;

        public SmartLight(String deviceId, String location, int brightness) {
            super(deviceId, location);
            this.brightness = brightness;
        }

        public void showLight() {
            showDevice();
            System.out.println("Brightness: " + brightness + "%");
        }
    }

    static class CCTV extends SmartDevice {
        int resolution;

        public CCTV(String deviceId, String location, int resolution) {
            super(deviceId, location);
            this.resolution = resolution;
        }

        public void showCCTV() {
            showDevice();
            System.out.println("Resolution: " + resolution + "p");
        }
    }

    static class Sensor extends SmartDevice {
        String sensorType;

        public Sensor(String deviceId, String location, String sensorType) {
            super(deviceId, location);
            this.sensorType = sensorType;
        }

        public void showSensor() {
            showDevice();
            System.out.println("Sensor Type: " + sensorType);
        }
    }

    // ========== MAIN METHOD ==========

    public static void main(String[] args) {
        System.out.println("==== PEOPLE ====");
        Citizen c = new Citizen("Ravi", 30, "C001", "Sector 45", 1200.50);
        c.showCitizenDetails();

        Visitor v = new Visitor("Ali", 28, "V100", "Tourism", 3);
        v.showVisit();

        Employee e = new Employee("Neha", 40, "E200", "Water Department");
        e.showJob();

        System.out.println("\n==== BUILDINGS ====");
        Hospital h = new Hospital("City Hospital", "Sector 12", 50, 200);
        h.showHospital();

        School s = new School("Greenwood High", "Sector 20", 800, 40);
        s.showSchool();

        Office o = new Office("TechCorp", "IT Park", 500);
        o.showOffice();

        System.out.println("\n==== TRANSPORT ====");
        AutoMetro metro = new AutoMetro("M-123", "Red Line", "Every 10 mins", true);
        metro.showAutoMetro();

        System.out.println("\n==== SMART DEVICES ====");
        SmartLight light = new SmartLight("SL001", "Park", 75);
        light.showLight();

        CCTV cam = new CCTV("CCTV101", "Mall Entrance", 1080);
        cam.showCCTV();

        Sensor airSensor = new Sensor("SEN400", "Central Square", "Air Quality");
        airSensor.showSensor();
    }
}

