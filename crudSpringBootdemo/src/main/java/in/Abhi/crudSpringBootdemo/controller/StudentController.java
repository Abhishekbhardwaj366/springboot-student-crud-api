package in.Abhi.crudSpringBootdemo.controller;

import in.Abhi.crudSpringBootdemo.dto.CreateStudentRequestDto;
import in.Abhi.crudSpringBootdemo.dto.CreateStudentRespDto;
import in.Abhi.crudSpringBootdemo.dto.UpdateStudentRequestDto;
import in.Abhi.crudSpringBootdemo.dto.UpdateStudentResponseDto;
import in.Abhi.crudSpringBootdemo.entity.Student;
import in.Abhi.crudSpringBootdemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;
    public  StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    @PostMapping
    public ResponseEntity<CreateStudentRespDto> createStudent(
            @RequestBody CreateStudentRequestDto studentRequestDto){
      CreateStudentRespDto createdStudent = studentService.createStudent(studentRequestDto);

       return ResponseEntity
               .status(HttpStatus.CREATED)
               .body(createdStudent);
    }
    @GetMapping("/{id}")
    public  ResponseEntity<CreateStudentRespDto>getStudent(@PathVariable Long id){
        CreateStudentRespDto studentResp=studentService.getStudent(id);
        return ResponseEntity.ok(studentResp);

    }

    @GetMapping
    public  ResponseEntity<List<CreateStudentRespDto>>getAllStudent(){
     List<CreateStudentRespDto> studentList=studentService.getAllStudent();
        if(studentList.isEmpty()){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentList);

    }

    @PutMapping
    public  ResponseEntity<UpdateStudentResponseDto>updateStudent(@PathVariable Long id, @RequestBody UpdateStudentRequestDto studentReq){
        UpdateStudentResponseDto studentResp=
                studentService.updateStudent(id, studentReq);
        if(studentResp == null){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentResp);

    }

    @DeleteMapping

    public ResponseEntity<String>  deleteStudent(@PathVariable Long id){
        Boolean isDeleted = studentService.deleteStudent(id);
        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok("Record is deleted");
    }
    @PatchMapping("/delete-softly/{id}")
    public  ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id){
        Boolean isDeleted= studentService.deleteStudentSoftly(id);
        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok("Record is deleted");
    }

}
