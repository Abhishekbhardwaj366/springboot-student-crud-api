package in.Abhi.crudSpringBootdemo.service;

import in.Abhi.crudSpringBootdemo.entity.Student;
import in.Abhi.crudSpringBootdemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    public  StudentService(StudentRepository studentRepository){

        this.studentRepository=studentRepository;
    }
    public Student createStudent(Student studentReq){
        studentReq.setDeleted(false);
        //business logic
        //store to db

       Student studentResp = studentRepository.save(studentReq);

       return  studentResp;
    }
    public  Student getStudent(Long id){
     Optional<Student> studentResp = studentRepository.findByIdAndDeletedFalse(id);

     if(studentResp.isPresent()){
         return studentResp.get();
     }
     return null;
    }
    public List<Student> getAllStudent(){
       List<Student>studentList= studentRepository.findByDeletedIsFalse();
       return studentList;
    }

    public  Student updateStudent(Long id,Student studentReq){
        Optional<Student> exsistingStudent= studentRepository.findByIdAndDeletedFalse(id);
        if(exsistingStudent.isEmpty()){
            return null;
        }

        Student studentToSave=exsistingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setRollNo(studentReq.getRollNo());;
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setDeleted(false);

       return studentRepository.save(studentToSave);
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

}
