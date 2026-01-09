package org.example.springCore;

public class Employee {
        private int id;
        private String name;
        private Address address;

        public Employee() {
        }
        public Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }
        public int getId() {
            return id;
        }
        public void setId(int id) {
            this.id = id;
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
        public Address getAddress() {
            return address;
        }
        public void setAddress(Address address) {
            this.address = address;
        }

        public void display() {
            System.out.println("Id: " + id);
            System.out.println("Name: " + name);
            System.out.println("Address: " + address);
        }

        public void init() {
            System.out.println("Employee bean initialized");
        }
        public void destroy() {
            System.out.println("Employee bean destroyed");
        }
}


