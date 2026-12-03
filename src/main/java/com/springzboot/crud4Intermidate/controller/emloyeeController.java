package com.springzboot.crud4Intermidate.controller;

import com.springzboot.crud4Intermidate.DtoEmployees.employeeRequestDto;
import com.springzboot.crud4Intermidate.DtoEmployees.employeeResponseDto;
import com.springzboot.crud4Intermidate.Entity.Employee;
import com.springzboot.crud4Intermidate.Service.employeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class emloyeeController {

    private employeeService employeeService;

    public emloyeeController(employeeService employeeServiceReq) {
        this.employeeService = employeeServiceReq;
    }

    @PostMapping("/create")
    public ResponseEntity<employeeResponseDto> createEmployee(@Valid @RequestBody employeeRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createData(request));

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<employeeResponseDto> getDataEmployee(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getDataid(id));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<employeeResponseDto>> dataEmployeeAll() {
        return ResponseEntity.ok(employeeService.getBackDataAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<employeeResponseDto> updateData(@PathVariable Long id, @Valid @RequestBody employeeRequestDto requestDto) {
        return ResponseEntity.ok(employeeService.updateId(requestDto, id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployeeBYID(@PathVariable Long id) {
        employeeService.deleteid(id);
        return ResponseEntity.ok("Employee Details Permenenatly Deleted");
    }

    @PatchMapping("/soft-delete/{id}")
    public ResponseEntity<String> softlyDelete(@PathVariable Long id) {
        employeeService.softDeleteEmployeeById(id);
        return ResponseEntity.ok("Softly Deleted Data ");
    }

    @PatchMapping("/restore/{id}")
    public ResponseEntity<employeeResponseDto> restoreData(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.restoreDataById(id));
    }
    @GetMapping("/Deleted")
    public ResponseEntity<List<employeeResponseDto>> deletedDataa(){
        return ResponseEntity.ok(employeeService.deletedDataShow());
    }
}


