package com.javasection2.com.oops;

//Method overriding..
    // Superclass
    class CityService {
        void serviceInfo() {
            System.out.println("General city service information.");
        }
    }

    // Subclass 1: Traffic
    class TrafficService extends CityService {
        @Override
        void serviceInfo() {
            System.out.println("Traffic Service: Monitor traffic signals and public transport.");
        }
    }

    // Subclass 2: Healthcare
    class HealthcareService extends CityService {
        @Override
        void serviceInfo() {
            System.out.println("Healthcare Service: Hospitals, doctors, and emergency services.");
        }
    }

    // Subclass 3: Tourism
    class TourismService extends CityService {
        @Override
        void serviceInfo() {
            System.out.println("Tourism Service: Tourist places, hotels, and sightseeing.");
        }
    }

    // Subclass 4: Women Safety
    class WomenSafetyService extends CityService {
        @Override
        void serviceInfo() {
            System.out.println("Women Safety Service: Emergency alerts and helplines.");
        }
    }

    // Subclass 5: Education
    class EducationService extends CityService {
        @Override
        void serviceInfo() {
            System.out.println("Education Service: Schools, colleges, and learning resources.");
        }
    }

    public class Mainclass {
        public static void main(String[] args) {

            CityService service1 = new TrafficService();
            CityService service2 = new HealthcareService();
            CityService service3 = new TourismService();
            CityService service4 = new WomenSafetyService();
            CityService service5 = new EducationService();


            service1.serviceInfo(); // Traffic Service
            service2.serviceInfo(); // Healthcare Service
            service3.serviceInfo(); // Tourism Service
            service4.serviceInfo(); // Women Safety Service
            service5.serviceInfo(); // Education Service
        }
    }


