package in.Abhi.crudSpringBootdemo.service;

import in.Abhi.crudSpringBootdemo.dto.CreateStudentRequestDto;
import in.Abhi.crudSpringBootdemo.dto.CreateStudentRespDto;
import in.Abhi.crudSpringBootdemo.dto.UpdateStudentRequestDto;
import in.Abhi.crudSpringBootdemo.dto.UpdateStudentResponseDto;
import in.Abhi.crudSpringBootdemo.entity.Student;
import in.Abhi.crudSpringBootdemo.exception.DuplicateResourceException;
import in.Abhi.crudSpringBootdemo.exception.ResourceNotFoundException;
import in.Abhi.crudSpringBootdemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    public  StudentService(StudentRepository studentRepository){

        this.studentRepository=studentRepository;
    }
    public CreateStudentRespDto createStudent(CreateStudentRequestDto studentReqDto){
      Student student= mapToentity(studentReqDto);

      if(emailExists(student)){
          throw new DuplicateResourceException( student.getEmail() + "  EmailId already exists");
      }
       Student studentResp= studentRepository.save(student);
       return  mapToDto(studentResp);

    }
    public  CreateStudentRespDto getStudent(Long id){
     Student studentResp = studentRepository
             .findById(id)
             .orElseThrow(()->new ResourceNotFoundException("Student with id "+ id + " not found"));

     return  mapToDto(studentResp);
    }
    public List<CreateStudentRespDto> getAllStudent(){
       List<Student>studentList= studentRepository.findByDeletedIsFalse();


       return studentList.stream()
               .map(this::mapToDto)
               .toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentReq){
        Optional<Student> exsistingStudent=
                studentRepository.findByIdAndDeletedFalse(id);
        if(exsistingStudent.isEmpty()){
            return null;
        }

        Student studentToSave=exsistingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setRollNo(studentReq.getRollNo());;

        studentToSave.setDeleted(false);
        studentToSave.setUpdatedAt(LocalDateTime.now());

       Student savedStudent = studentRepository.save(studentToSave);
       return  mapToUpdateDto(savedStudent);
    }
    public  Boolean deleteStudent(Long id){
        Boolean isStudent= studentRepository.existsById(id);
        if(!isStudent) return  false;
        studentRepository.deleteById(id);
        return  true;
    }

    public  Boolean deleteStudentSoftly(Long id){
       Optional<Student>existingStudent =  studentRepository.findByIdAndDeletedFalse(id);

       if(existingStudent.isEmpty()){
           return  false;
       }
       Student studentToSave=existingStudent.get();
       studentToSave.setDeleted(true);
       studentRepository.save(studentToSave);
       return  true;
    }
    private Student mapToentity(CreateStudentRequestDto studentRequestDto){
        Student student=new Student();
        student.setName(studentRequestDto.getName());
        student.setEmail(studentRequestDto.getEmail());
        student.setAge(studentRequestDto.getAge());
        student.setRollNo(studentRequestDto.getRollNo());
        student.setSubject(studentRequestDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);
        return student;
    }
    private CreateStudentRespDto mapToDto(Student student){
        CreateStudentRespDto reponseDto=new CreateStudentRespDto();
        reponseDto.setId(student.getId());
        reponseDto.setName(student.getName());
        reponseDto.setAge(student.getAge());
        reponseDto.setEmail(student.getEmail());
        reponseDto.setSubject(student.getSubject());
        reponseDto.setRollNo(student.getRollNo());
        reponseDto.setMessage("student saved successfully");
        reponseDto.setCreatedAt(student.getCreatedAt());
        reponseDto.setUpdatedAt(student.getUpdatedAt());

        return  reponseDto;


    }
    private UpdateStudentResponseDto mapToUpdateDto(Student student){
        UpdateStudentResponseDto  reponseDto=new UpdateStudentResponseDto();

        reponseDto.setId(student.getId());
        reponseDto.setName(student.getName());
        reponseDto.setAge(student.getAge());
        reponseDto.setRollNo(student.getRollNo());
        reponseDto.setSubject(student.getSubject());
        reponseDto.setEmail(student.getEmail());
        reponseDto.setMessage("student updated successfully");
        reponseDto.setUpdatedAt(student.getUpdatedAt());
        return reponseDto;
    }

    private  boolean emailExists(Student student){
       return studentRepository.existByEmail(student.getEmail());
    }

}
