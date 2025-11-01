package com.api.controller;

import com.api.dto.ApiResponse;
import com.api.dto.EmployeeDto;
import com.api.entity.Employee;
import com.api.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.naming.Binding;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

//    @PostMapping("/save")
//    public String saveEmployee(@RequestBody EmployeeDto employeeDto){
//        employeeService.saveEmployee(employeeDto);
//        return "Saved";
//    }

    @PostMapping("/save")
    public ResponseEntity<ApiResponse<?>> saveRecord(@Valid @RequestBody EmployeeDto employeeDto, BindingResult result){

        if(result.hasErrors()){
            ApiResponse<String> response = new ApiResponse<>();
            response.setMessage(result.getFieldError().toString());
            response.setStatus(500);
            response.setData("Invalid Input");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        Employee response = employeeService.saveEmployee(employeeDto);
        ApiResponse<Employee> apiResponse = new ApiResponse<>();
        apiResponse.setMessage("Your Data is Saved Successfully, THANK YOU SO MUCH, APPRECIATE IT😊😊");
        apiResponse.setStatus(200);
        apiResponse.setData(response);
        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }

//    http://localhost:8080/api/v1/employee/1
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        ApiResponse<String> response = new ApiResponse<>();
        response.setMessage("Data is Deleted");
        response.setStatus(200);
        response.setData("Deleted");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //    http://localhost:8080/api/v1/employee/delete?id=1
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteEmployeeByQueryParameter(@RequestParam Long id){
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }

    //    http://localhost:8080/api/v1/employee/update?id=1
    @PutMapping("/update")
    public ResponseEntity<ApiResponse<Employee>> updateEmployee(@RequestParam Long id, @RequestBody EmployeeDto employeeDto, @Valid BindingResult result){
        Employee employee = employeeService.updateEmployee(id, employeeDto);
        ApiResponse<Employee> apiResponse = new ApiResponse<>();
        apiResponse.setMessage("Your Data is Updated Successfully, THANK YOU SO MUCH, APPRECIATE IT😊😊");
        apiResponse.setStatus(200);
        apiResponse.setData(employee);
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }

//    http://localhost:8080/api/v1/employee/all?pageNo=0&pageSize=2&sortBy=name&direction=desc
//    @GetMapping("/all")
//    public ResponseEntity<ApiResponse<List<Employee>>> getAllEmployees(
//            @RequestParam(value="pageNo", defaultValue = "0",required = false) int pageNo,
//            @RequestParam(value="pageSize", defaultValue = "3",required = false) int pageSize,
//            @RequestParam(value="sortBy", defaultValue = "id",required = false) String sortBy
//    ){
//        List<Employee> employees = employeeService.getAll(pageNo, pageSize, sortBy);
//        ApiResponse<List<Employee>> apiResponse = new ApiResponse<>();
//        apiResponse.setMessage("You Got Your Data, THANK YOU SO MUCH, ENJOY😊😊");
//        apiResponse.setStatus(200);
//        apiResponse.setData(employees);
//        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
//    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Employee>>> getAllEmployees(
            @RequestParam(value="pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value="pageSize", defaultValue = "3", required = false) int pageSize,
            @RequestParam(value="sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value="direction", defaultValue = "asc", required = false) String direction
    ){
        List<Employee> employees = employeeService.getAll(pageNo, pageSize, sortBy, direction);
        ApiResponse<List<Employee>> apiResponse = new ApiResponse<>();
        apiResponse.setMessage("You Got Your Data, THANK YOU SO MUCH, ENJOY😊😊");
        apiResponse.setStatus(200);
        apiResponse.setData(employees);
        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

}
