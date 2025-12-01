package vn.truongngo.ptit.oop.exercise;

import java.util.Scanner;

public class ExerciseO3002 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String gender = sc.nextLine();
        String dob = sc.nextLine();
        String address = sc.nextLine();
        String taxCode = sc.nextLine();
        String signedDate = sc.nextLine();

        Employee emp = new Employee(name, gender, dob, address, taxCode, signedDate);
        System.out.println(emp);
    }

    static class Employee {
        private String code;
        private String name;
        private String gender;
        private String dob;
        private String address;
        private String taxCode;
        private String signedDate;

        public Employee(String name, String gender, String dob, String address, String taxCode, String signedDate) {
            code = "00001";
            this.name = name;
            this.gender = gender;
            this.dob = dob;
            this.address = address;
            this.taxCode = taxCode;
            this.signedDate = signedDate;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }

        public String getDob() {
            return dob;
        }

        public void setDob(String dob) {
            this.dob = dob;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getTaxCode() {
            return taxCode;
        }

        public void setTaxCode(String taxCode) {
            this.taxCode = taxCode;
        }

        public String getSignedDate() {
            return signedDate;
        }

        public void setSignedDate(String signedDate) {
            this.signedDate = signedDate;
        }

        @Override
        public String toString() {
            return code + " " + name + " " + gender + " " + dob + " " + address + " " + taxCode + " " + signedDate;
        }
    }
}
