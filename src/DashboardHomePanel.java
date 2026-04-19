import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class DashboardHomePanel extends JPanel {
    private JLabel carCountLabel;
    private JLabel employeeCountLabel;
    private JLabel customerCountLabel;
    private JLabel inspectionCountLabel;
    private JLabel financeLabel;

    public DashboardHomePanel(CarDealerManagementSystem data) {
        setLayout(new GridLayout(5, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        LinkedList<Car> cars = new LinkedList<>(data.cars);
        LinkedList<Employee> employees = new LinkedList<>(data.employees);
        LinkedList<Customer> customers = new LinkedList<>(data.customers);
        LinkedList<Inspection> inspections = new LinkedList<>(data.inspections);

        carCountLabel = new JLabel("Cars: " + cars.size());
        employeeCountLabel = new JLabel("Employees: " + employees.size());
        customerCountLabel = new JLabel("Customers: " + customers.size());
        inspectionCountLabel = new JLabel("Inspections: " + inspections.size());
        financeLabel = new JLabel("Finance: " + (data.finance.getCashInBank() + data.finance.getCashInBank()));

        // Set font and alignment for labels
        Font labelFont = new Font(Font.SANS_SERIF, Font.BOLD, 16);
        carCountLabel.setFont(labelFont);
        employeeCountLabel.setFont(labelFont);
        customerCountLabel.setFont(labelFont);
        inspectionCountLabel.setFont(labelFont);
        financeLabel.setFont(labelFont);

        carCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        employeeCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        customerCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        inspectionCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        financeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Add labels to the panel
        add(carCountLabel);
        add(employeeCountLabel);
        add(customerCountLabel);
        add(inspectionCountLabel);
        add(financeLabel);
    }
}
