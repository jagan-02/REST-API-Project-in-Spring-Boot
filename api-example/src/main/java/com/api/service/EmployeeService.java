package com.api.service;

import com.api.dto.EmployeeDto;
import com.api.entity.Employee;
import com.api.exception.NotFound;
import com.api.repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private EmployeeRepository employeeRepository;

//  Constructor based dependency --> to make Junit process easier
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

//    public EmployeeDto saveEmployee(EmployeeDto employeeDto){
//        Employee employee=new Employee();
//        BeanUtils.copyProperties(employeeDto,employee);
//        Employee emp = employeeRepository.save(employee);
//        BeanUtils.copyProperties(emp,employeeDto);
//        return employeeDto;
//    }

    public Employee saveEmployee(EmployeeDto employeeDto){
        Employee employee=new Employee();
        BeanUtils.copyProperties(employeeDto,employee);
        employeeRepository.save(employee);
        return employee;
    }

    public void deleteEmployee(Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if(employee.isPresent()){
            employeeRepository.deleteById(id);
        }else {
            throw new NotFound("No record found with ID= "+ id);
        }
    }

    public Employee updateEmployee(Long id, EmployeeDto employeeDto) {
        Employee employee = employeeRepository.findById(id).get();
        employee.setName(employeeDto.getName());
        employee.setEmail(employeeDto.getEmail());
        employee.setMobile(employeeDto.getMobile());
        Employee save = employeeRepository.save(employee);
        return save;
    }

//    public List<Employee> getAll(int pageNo, int pageSize, String sortBy) {
//        Pageable page = PageRequest.of(pageNo, pageSize, Sort.by(sortBy));
//        Page<Employee> employees = employeeRepository.findAll(page);
//        List<Employee> all = employees.getContent();
//        return all;
//    }

    public List<Employee> getAll(int pageNo, int pageSize, String sortBy, String direction) {

        //        Ternary Operator --> class variable = condition ? value1 : value2
        Sort sort = direction.equalsIgnoreCase("desc")  // desc
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Employee> page = employeeRepository.findAll(pageable);
        List<Employee> employees = page.getContent();
        return employees;
    }
}
