import javax.swing.*;
import java.time.ZoneId;
import java.util.LinkedList;
import java.util.Date;

public class CarDealerManagementSystem {
    public LinkedList<Car> cars;
    public LinkedList<Customer> customers; // stack
    public LinkedList<Employee> employees; // stack
    public LinkedList<Inspection> inspections;
    public LinkedList<Sale> sales;
    public LinkedList<Receipt> receipts;
    public Finance finance;
    public Employee currentobj;

    public CarDealerManagementSystem() {
        cars = new LinkedList<>();
        customers = new LinkedList<>();
        employees = new LinkedList<>();
        inspections = new LinkedList<>();
        sales = new LinkedList<>();
        receipts = new LinkedList<>();
        finance = new Finance();
    }

    // Add Car to the system
    public void addCar(Car car) {
        cars.add(car);
    }

    // Add Customer to the system
    public void addCustomer(Customer customer) {
        customers.push(customer); // Push the customer onto the stack
    }

    // Pop a Customer from the stack
    public Customer popCustomer() {
        if (!customers.isEmpty()) {
            return customers.pop();
        }
        return null;
    }

    // Add Employee to the system
    public void addEmployee(Employee employee) {
        employees.push(employee); // Push the employee onto the stack
    }

    // Pop an Employee from the stack
    public Employee popEmployee() {
        if (!employees.isEmpty()) {
            return employees.pop();
        }
        return null;
    }

    // Add Inspection to the system
    public void addInspection(Inspection inspection) {
        inspections.add(inspection);
    }

    // Add Sale to the system
    public void addSale(Sale sale) {
        sales.add(sale);
    }

    // Add Receipt to the system
    public void addReceipt(Receipt receipt) {
        receipts.add(receipt);
    }

    // Add Finance transaction to the system
    public void addFinanceTransaction(double amount, boolean isCashInHand) {
        finance.recordTransaction(amount, isCashInHand);
    }

    public void logout() {
        this.employees = null;
    }

    // Other methods for managing the system

    public Finance getFinance() {
        return finance;
    }

    public void setLogin(Employee emp) {
        this.currentobj = emp;
    }

    public static void main(String[] args) {
        CarDealerManagementSystem system = new CarDealerManagementSystem();

        Employee employee1 = new Employee("1", "Zohaib Ahmed", "Admin", 100000, "Park View Lahore", "zohaib", "096");
        Employee employee2 = new Employee("2", "Muhammad Faizan", "Manager", 50000, "Dream Garden Lahore", "faizan", "136");
        Employee employee3 = new Employee("3", "Muhammad Umer", "Manager", 50000, "Township Lahore", "umer", "152");
        Employee employee4 = new Employee("4", "Ahmed Raza", "Manager", 500000, "Central Park", "ahmed", "123");
        Employee employee5 = new Employee("5", "Fatima Zahoor", "Senior Manager", 1000000, "Jade Block", "tata", "789");

        system.addEmployee(employee1);
        system.addEmployee(employee2);
        system.addEmployee(employee3);
        system.addEmployee(employee4);
        system.addEmployee(employee5);

        Customer customer1 = new Customer("01", "Ahmed Arslan", "DHA Rahbar", "3331873588", "arslan@gmail.com");
        Customer customer2 = new Customer("02", "Ali Khan", "Model Town", "3331234567", "ali@gmail.com");
        Car car1 = new Car("Honda", "2020", "1.5 Aspire", "1", "LEA20-4425", "RED", 9.7, "", true, 3500000);
        Car car2 = new Car("Toyota", "2016", "Grande", "2", "LE16-5625", "White", 7.2, "", true, 2500000);
        Sale s1 = new Sale("001", car1, customer1, employee1, new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), 3400000);
        Sale s2 = new Sale("002", car2, customer2, employee2, new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), 2400000);
        Inspection ins1 = new Inspection("001", "LEA20-4425", new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), "Excellent Condition", 100, 100, false, "First", "Original");
        Inspection ins2 = new Inspection("002", "LE16-5625", new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), "Good Condition", 85, 90, false, "Second", "Original");

        customer1.setActive(true);

        system.addCustomer(customer1);
        system.addCustomer(customer2);
        system.addCar(car1);
        system.addCar(car2);
        system.addSale(s1);
        system.addSale(s2);
        system.addInspection(ins1);
        system.addInspection(ins2);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            LoginForm login = new LoginForm(system);
            login.setVisible(true);
        });
    }
}
