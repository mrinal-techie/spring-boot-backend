package com.javaguides.ems_backend.controller;

import com.javaguides.ems_backend.dto.EmployeeDto;
import com.javaguides.ems_backend.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The EmployeeController class is a REST controller responsible for handling HTTP requests
 * related to employee operations in the EMS (Employee Management System) backend.
 * This class uses the @RestController annotation, which combines @Controller and @ResponseBody
 * to simplify the creation of RESTful web services.
 *
 * The class provides endpoints for CRUD operations (Create, Read, Update, Delete)
 * on employee data. It utilizes the EmployeeService for business logic and operates
 * primarily with the EmployeeDto data transfer object.
 */
@RestController // Marks this class as a REST controller, simplifying REST API development with JSON responses.
@RequestMapping("/api/employees") // Specifies the base URL for all endpoints in this controller
public class EmployeeController {

    // The EmployeeService dependency is marked as private for encapsulation
    // and final to ensure the reference cannot be reassigned after initialization.
    private final EmployeeService employeeService;

    // Constructor for dependency injection
    // The EmployeeService object is automatically created as a Spring Bean (a managed object) due to the @Service annotation.
    // It is managed by the Spring container and made available for injection wherever needed.
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    /**
     * Endpoint to create a new employee.
     * @param employeeDto The employee data to be created (received in JSON format).
     * @return A ResponseEntity containing the saved EmployeeDto object and an HTTP status of CREATED (201).
     */
    @PostMapping // Maps HTTP POST requests to this method
    public ResponseEntity<Map<String, String>> createEmployee(@RequestBody EmployeeDto employeeDto) {
        // Ensure the service layer handles the creation of the employee
        EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto);

        // Validate that the savedEmployee is not null to prevent NullPointerException
        if (savedEmployee == null) {
            // Return an appropriate HTTP status code and message if creation fails
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Employee creation failed.");
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        // Log the details of the saved employee
        System.out.println("Saved Employee Controller:");
        System.out.println("First Name: " + savedEmployee.getFirstName());
        System.out.println("Last Name: " + savedEmployee.getLastName());
        System.out.println("Email: " + savedEmployee.getEmail());
        System.out.println("ID: " + savedEmployee.getId());

        // Extract first name and last name from the saved employee object
        String firstName = savedEmployee.getFirstName();
        String email = savedEmployee.getEmail();

        // Create a response map to send back to the client
        Map<String, String> response = new HashMap<>();
        response.put("firstName", firstName);
        response.put("Email",email );

        // Return the response entity with the map and status code CREATED (201)
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    /**
     * Endpoint to fetch the details of a specific employee by ID.
     * @param employeeId The unique identifier of the employee (provided in the URL path).
     * @return A ResponseEntity containing the EmployeeDto object and an HTTP status of OK (200).
     */
    @GetMapping("/{id}") // Maps HTTP GET requests with a dynamic "id" segment to this method
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId) {
        // Fetch the employee details using the service layer
        EmployeeDto employeeDto = employeeService.getEmployeeById(employeeId);

        // Return the employee details wrapped in a ResponseEntity with status 200 (OK)
        return ResponseEntity.ok(employeeDto);
    }

    /**
     * Endpoint to retrieve a list of all employees.
     * @return A ResponseEntity containing a list of EmployeeDto objects and an HTTP status of OK (200).
     */
    @GetMapping // Maps HTTP GET requests to this method (base URL without path variables)
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        // Retrieve the list of all employees from the service layer
        List<EmployeeDto> employees = employeeService.getAllEmployees();

        // Return the list of employees wrapped in a ResponseEntity with status 200 (OK)
        return ResponseEntity.ok(employees);
    }

    /**
     * Endpoint to update an existing employee's information.
     * @param employeeId The unique identifier of the employee to be updated (provided in the URL path).
     * @param updatedEmployee The updated employee data (received in JSON format).
     * @return A ResponseEntity containing the updated EmployeeDto object and an HTTP status of OK (200).
     */
    @PutMapping("/{id}") // Maps HTTP PUT requests with a dynamic "id" segment to this method
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") Long employeeId,
                                                      @RequestBody EmployeeDto updatedEmployee) {
        // Update the employee details using the service layer
        EmployeeDto employeeDto = employeeService.updateEmployee(employeeId, updatedEmployee);

        // Return the updated employee details wrapped in a ResponseEntity with status 200 (OK)
        return ResponseEntity.ok(employeeDto);
    }

    /**
     * Endpoint to delete an employee by ID.
     * @param employeeId The unique identifier of the employee to be deleted (provided in the URL path).
     * @return A ResponseEntity containing a confirmation message and an HTTP status of OK (200).
     */
    @DeleteMapping("/{id}") // Maps HTTP DELETE requests with a dynamic "id" segment to this method
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeId) {
        // Perform the deletion using the service layer
        employeeService.deleteEmployee(employeeId);

        // Return a confirmation message wrapped in a ResponseEntity with status 200 (OK)
        return ResponseEntity.ok("Employee deleted successfully!");
    }
}


//Step-by-Step Execution in the Larger Context

//1. Request Handling in Controller
//A POST request is sent to the API with JSON data.
//The @RequestBody binds the data to EmployeeDto.

// 2. Calling Service Layer
//EmployeeDto is passed to EmployeeServiceImpl.createEmployee.
//In createEmployee:
//DTO is mapped to Employee (entity).
//Entity is saved to the database.
//Saved entity is mapped back to EmployeeDto.

//3. Repository Interaction
//The employeeRepository.save(employee) stores the data in the database and returns the saved entity.

// 4. Returning a Response
//The controller wraps the saved EmployeeDto in a ResponseEntity.
//The response is sent back to the client.