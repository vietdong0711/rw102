package com.vti.testing_system.controller;

import com.vti.testing_system.entity.Department;
import com.vti.testing_system.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")// cho các domain khác call API tới
public class DepartmentController {

    @Autowired
    private IDepartmentService departmentService; // = new DepartmentServiceImpl()

    // lay ra toàn bộ department
    @GetMapping("api/v1/departments")
    public List<Department> findAll() {
        return departmentService.findAll();
    }

    // tìm kiem theo id   do id là khóa chính nên chỉ trả về 1 department\
    @GetMapping("api/v1/departments/{id}")//   localhost:8080/api/v1/departments/1
    public Department findById(@PathVariable(name = "id") Integer id) {
        return departmentService.findById(id);
    }

    // tìm kiem gần đúng theo ten phong ban    -> có thể trả ra nhiều kết quả nên -> list
    @GetMapping("api/v1/departments/search")//    localhost:8080/api/v1/departments/search?name=sa
    public List<Department> findByName(@RequestParam(name = "name") String name) {
        return departmentService.findByName(name);
    }

    // xóa theo id
    @DeleteMapping("api/v1/departments/{id}")
    public void deleteById(@PathVariable(name = "id") Integer id) {
        departmentService.deleteById(id);
    }

    // tạo department
    @PostMapping("api/v1/departments")
    public void create(@RequestBody Department department) {
        departmentService.create(department);
    }

    // update thông tin(name) department theo id
    @PutMapping("api/v1/departments/{id}")
    public void update(@PathVariable Integer id
            , @RequestBody Department departmentUpdate) {
        departmentService.update(id, departmentUpdate);
    }
}
