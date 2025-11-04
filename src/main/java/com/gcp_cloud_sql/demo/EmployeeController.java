package com.gcp_cloud_sql.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/employee")
    public class EmployeeController {

        @Autowired
        private EmployeeRepository employeeRepository;
        @GetMapping
        public String info() {
            return "Hello World NR";
        }

        @GetMapping("/about")
        public String about(){
            return "cloud run is executing";
        }

        @PostMapping
        public Employee registerEmployee(@RequestBody Employee employee){
            return employeeRepository.save(employee);
        }


    }

