package ro.mycode.employeemanagement.View;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import ro.mycode.employeemanagement.dtos.EmployeeCreateRequest;
import ro.mycode.employeemanagement.mapper.EmployeeMapper;
import ro.mycode.employeemanagement.models.Employee;
import ro.mycode.employeemanagement.repository.EmployeeRepository;

import java.util.Scanner;

@Component
public class View {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final Scanner scanner;

    public View(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
        this.scanner = new Scanner(System.in);

        this.play();
    }

    private void play() {
        boolean running = true;
        while (running) {
            displayMenu();
            String option = scanner.nextLine();

            switch (option) {
                case "1" -> addEmployee();
                case "2" -> showAllEmployees();

                default -> System.out.println("Opțiune invalidă! Încearcă din nou.");
            }
        }
    }

    private void displayMenu() {

        System.out.println("1. Adaugă un angajat nou");
        System.out.println("2. Afișează toți angajații");

        System.out.print("-> ");
    }

    @Transactional
    public void addEmployee() {
        try {
            System.out.print("Prenume: ");
            String firstName = scanner.nextLine();
            System.out.print("Nume: ");
            String lastName = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Salariu: ");
            double salary = Double.parseDouble(scanner.nextLine());

            EmployeeCreateRequest request = new EmployeeCreateRequest(firstName, lastName, email, salary);

            Employee employeeSaved = employeeRepository.save(employeeMapper.toEntity(request));

            System.out.println("\n Angajatul a fost salvat cu ID-ul: " + employeeSaved.getId());
            System.out.println("Detalii: " + employeeMapper.toDto(employeeSaved));

        } catch (NumberFormatException e) {
            System.out.println(" Salariul trebuie să fie un număr valid (ex: 3500 sau 3500.5)!");
        } catch (Exception e) {
            System.out.println(" A apărut o problemă la salvare: " + e.getMessage());
        }
    }

    private void showAllEmployees() {
        System.out.println("\n--- Lista angajați ---");
        var employees = employeeRepository.findAll();

        if (employees.isEmpty()) {
            System.out.println("Nu există angajați în baza de date.");
        } else {
            employees.forEach(emp -> System.out.println(employeeMapper.toDto(emp)));
        }
    }
}