package courier.model;

import java.util.ArrayList;

public class DefaultEmployees {

    /**
     * Returns a list of 20 pre-defined default employees.
     * These are loaded at startup only if no employees.txt file exists yet.
     * Availability states: FREE (available for assignment) or ON_LEAVE
     * Default state: FREE
     */
    public static ArrayList<Employee> getDefaultEmployees() {
        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(1,  "Arjun Kumar",    "12 MG Road, Chennai",       9876543210L, "arjun.k",    600001));
        list.add(new Employee(2,  "Priya Sharma",   "45 Anna Nagar, Chennai",    9876543211L, "priya.s",    600040));
        list.add(new Employee(3,  "Ravi Patel",     "78 Vadapalani, Chennai",    9876543212L, "ravi.p",     600026));
        list.add(new Employee(4,  "Sneha Reddy",    "23 T Nagar, Chennai",       9876543213L, "sneha.r",    600017));
        list.add(new Employee(5,  "Karthik Raj",    "56 Adyar, Chennai",         9876543214L, "karthik.r",  600020));
        list.add(new Employee(6,  "Meena Iyer",     "90 Velachery, Chennai",     9876543215L, "meena.i",    600042));
        list.add(new Employee(7,  "Suresh Nair",    "34 Tambaram, Chennai",      9876543216L, "suresh.n",   600045));
        list.add(new Employee(8,  "Divya Menon",    "67 Porur, Chennai",         9876543217L, "divya.m",    600116));
        list.add(new Employee(9,  "Arun Babu",      "11 Chromepet, Chennai",     9876543218L, "arun.b",     600044));
        list.add(new Employee(10, "Lakshmi Devi",   "88 Pallavaram, Chennai",    9876543219L, "lakshmi.d",  600043));
        list.add(new Employee(11, "Vijay Anand",    "55 Sholinganallur, Chennai",9876543220L, "vijay.a",    600119));
        list.add(new Employee(12, "Kavitha Singh",  "29 Perungudi, Chennai",     9876543221L, "kavitha.s",  600096));
        list.add(new Employee(13, "Murugan Das",    "72 Guindy, Chennai",        9876543222L, "murugan.d",  600032));
        list.add(new Employee(14, "Anitha Pillai",  "18 Saidapet, Chennai",      9876543223L, "anitha.p",   600015));
        list.add(new Employee(15, "Bala Krishna",   "44 West Mambalam, Chennai", 9876543224L, "bala.k",     600033));
        list.add(new Employee(16, "Rekha Varma",    "63 Nungambakkam, Chennai",  9876543225L, "rekha.v",    600034));
        list.add(new Employee(17, "Senthil Kumar",  "37 Kilpauk, Chennai",       9876543226L, "senthil.k",  600010));
        list.add(new Employee(18, "Pooja Krishnan", "82 Royapettah, Chennai",    9876543227L, "pooja.k",    600014));
        list.add(new Employee(19, "Dinesh Babu",    "15 Mylapore, Chennai",      9876543228L, "dinesh.b",   600004));
        list.add(new Employee(20, "Geetha Raman",   "49 Triplicane, Chennai",    9876543229L, "geetha.r",   600005));

        return list;
    }

    /**
     * Default passwords for each employee (index 0 = emp 1, etc.)
     * Used by AuthSystem to register login credentials.
     */
    public static String[] getDefaultPasswords() {
        return new String[] {
            "arjun123",   "priya123",   "ravi123",    "sneha123",   "karthik123",
            "meena123",   "suresh123",  "divya123",   "arun123",    "lakshmi123",
            "vijay123",   "kavitha123", "murugan123",  "anitha123",  "bala123",
            "rekha123",   "senthil123", "pooja123",   "dinesh123",  "geetha123"
        };
    }
}
