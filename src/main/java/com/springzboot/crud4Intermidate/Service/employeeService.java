package com.springzboot.crud4Intermidate.Service;

import com.springzboot.crud4Intermidate.DtoEmployees.employeeRequestDto;
import com.springzboot.crud4Intermidate.DtoEmployees.employeeResponseDto;
import com.springzboot.crud4Intermidate.Entity.Employee;
import com.springzboot.crud4Intermidate.Exceptions.ResourceNotFoundException;
import com.springzboot.crud4Intermidate.Repostory.employeeRepostroy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class employeeService {
    private final employeeRepostroy employeeRepostroy;

    public employeeService(employeeRepostroy repostroyReq) {
        this.employeeRepostroy = repostroyReq;
    }

    public employeeResponseDto createData(employeeRequestDto requestDto) {
        if (employeeRepostroy.existsByEmailAndDeletedFalse(requestDto.getEmail())) {
            throw new IllegalArgumentException("Already this mail is using ");
        }
        if (employeeRepostroy.existsByEmployeeCodeAndDeletedFalse(requestDto.getEmployeeCode())) {
            throw new IllegalArgumentException("This Employee is Already Exists ");
        }
        Employee employee = new Employee();
        copyToEntity(requestDto, employee);
        employee.setDeleted(false);
        return toResponse(employeeRepostroy.save(employee));
    }

    public employeeResponseDto getDataid(Long id) {
        return toResponse(findActive(id));
    }

    public List<employeeResponseDto> getBackDataAll() {
        List<Employee> employeeList = employeeRepostroy.findAllByDeletedFalse();
        if (employeeList.isEmpty()) {
            throw new IllegalArgumentException("No Employee Data ");
        }
        return employeeList.stream().map(this::toResponse).toList();
    }

    public employeeResponseDto updateId(employeeRequestDto requestDto, Long id) {
        Employee employee = findActive(id);
        if (employeeRepostroy.existsByEmailAndIdNotAndDeletedFalse(requestDto.getEmail(), id)) {
            throw new IllegalArgumentException("Email Already in data Base");
        }
        if (employeeRepostroy.existsByEmployeeCodeAndIdNotAndDeletedFalse(requestDto.getEmployeeCode(), id)) {
            throw new IllegalArgumentException("Employee Code Already Using");
        }
        copyToEntity(requestDto,employee);
        return toResponse(employeeRepostroy.save(employee));
    }
    public void deleteid(Long id){
        if(!employeeRepostroy.existsById(id)){
            throw new IllegalArgumentException("Employee not found with id");
            }
            employeeRepostroy.deleteById(id);
    }
    public void softDeleteEmployeeById(Long id){
        Employee employee = findActive(id);
        employee.setDeleted(true);
        employeeRepostroy.save(employee);
    }
    public employeeResponseDto restoreDataById(Long id){
        Employee employee = employeeRepostroy.findByIdAndDeletedTrue(id);
        if(employee == null){
            throw new IllegalArgumentException("No True Data in dataBase");
        }
        if(employeeRepostroy.existsByEmailAndDeletedFalse(employee.getEmail())){
            throw  new IllegalArgumentException("Cannot Restore: email is used to active ");
        }
        if(employeeRepostroy.existsByEmployeeCodeAndDeletedFalse(employee.getEmployeeCode())){
            throw new IllegalArgumentException("Cannot Restore: employee code is used by an action employee");
        }
        employee.setDeleted(false);
        return toResponse(employeeRepostroy.save(employee));
    }

    private Employee findActive(Long id){
        Employee employee = employeeRepostroy.findByIdAndDeletedFalse(id);
        if(employee == null){
            throw new ResourceNotFoundException( "Employee is not founded with id" + id);
        }
        return employee;
    }
    public List<employeeResponseDto> deletedDataShow() {
        List<Employee> employees = employeeRepostroy.findByDeletedTrue();
        if (employees.isEmpty()) {
            throw new ResourceNotFoundException("No deleted employees found");
        }
        return employees.stream().map(this::toResponse).toList();
    }

    // Request to Entity
    private void copyToEntity(employeeRequestDto requestDto ,Employee employee){
        employee.setEmployeeCode(requestDto.getEmployeeCode());
        employee.setFirstname(requestDto.getFirstName());
        employee.setLastname(requestDto.getLastName());
        employee.setEmail(requestDto.getEmail());
        employee.setPhonenNo(requestDto.getPhoneNo());
        employee.setDepartment(requestDto.getDepartment());
        employee.setDesignation(requestDto.getDesignation());
        employee.setSalary(requestDto.getSalary());
        employee.setDateOfJoining(requestDto.getDataOfJoining());
        employee.setStatus(requestDto.getStatus());
    }
    //Entity to ResponseDto
    private  employeeResponseDto  toResponse(Employee employee){
        employeeResponseDto response = new employeeResponseDto();
        response.setId(employee.getId());
        response.setEmployeeCode(employee.getEmployeeCode());
        response.setFirstName(employee.getFirstname());
        response.setLastName(employee.getLastname());
        response.setEmail(employee.getEmail());
        response.setPhoneNo(employee.getPhonenNo());
        response.setDepartment(employee.getDepartment());
        response.setDesignation(employee.getDesignation());
        response.setSalary(employee.getSalary());
        response.setDateOfJoining(employee.getDateOfJoining());
        response.setStatus(employee.getStatus());
        response.setCreatedAt(employee.getCreatedAt());
        response.setUpdatedAt(employee.getUpdatedAt());
        return response;
    }


}


