package test;

import domain.Customer;

public class CustomerTest {

    public static void main(String[] args) {
        Customer myCustomer = new Customer();

        System.out.println("Default customer info:");
        myCustomer.displayCustomerInfo();

        myCustomer.setID(121); 
        myCustomer.setIsNew(false);
        myCustomer.setTotal(5500.50);

        System.out.println("Updated customer info:");
        myCustomer.displayCustomerInfo();
    }
}