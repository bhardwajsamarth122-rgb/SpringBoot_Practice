package in.learning.CrudSQLDemo.service;

import in.learning.CrudSQLDemo.dto.CreateStudentRequestDTO;
import in.learning.CrudSQLDemo.dto.StudentResponseDTO;
import in.learning.CrudSQLDemo.dto.UpdateStudentRequestDTO;
import in.learning.CrudSQLDemo.dto.UpdateStudentResponseDTO;
import in.learning.CrudSQLDemo.entity.Student;
import in.learning.CrudSQLDemo.exception.DuplicateResourceException;
import in.learning.CrudSQLDemo.exception.ResourceNotFoundException;
import in.learning.CrudSQLDemo.repository.StudentRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    //Constructor !
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // <------------------------------- POST Function ------------------------------->

    public StudentResponseDTO addStudent(CreateStudentRequestDTO createStudentRequestDto) {

        Student student = mapToEntity(createStudentRequestDto);

        Optional<Student> studentResp = studentRepository.findByEmail(student.getEmail());
        if (studentResp.isPresent()) {
            throw new DuplicateResourceException("Student with Email " + student.getEmail() + " Already Exists !!");
        }

        Student StudentResponse = studentRepository.save(student);

        return mapToDto(StudentResponse);

    }

    private StudentResponseDTO mapToDto(Student studentResponse) {
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setId(studentResponse.getId());
        studentResponseDTO.setAge(studentResponse.getAge());
        studentResponseDTO.setRollNo(studentResponse.getRollNo());
        studentResponseDTO.setName(studentResponse.getName());
        studentResponseDTO.setEmail(studentResponse.getEmail());
        studentResponseDTO.setSubject(studentResponse.getSubject());
        studentResponseDTO.setMessage("student saved successfully");

        return studentResponseDTO;
    }

    private Student mapToEntity(CreateStudentRequestDTO createStudentRequestDto) {
        Student student = new Student();
        student.setName(createStudentRequestDto.getName());
        student.setAge(createStudentRequestDto.getAge());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setRollNo(createStudentRequestDto.getRollNo());
        student.setSubject(createStudentRequestDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);


        return student;
    }


    // <------------------------------- GET Function ------------------------------->

    public StudentResponseDTO getStudent(Long id) {

        Student studentResp = studentRepository
                .findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Student with id " + id + " not Found")
                );

        return mapToDto(studentResp);
    }

    // <------------------------------- GET ALL Function ------------------------------->

    public List<StudentResponseDTO> getAll() {
        List<Student> lst = studentRepository.findAllByDeletedFalse();
        List<StudentResponseDTO> StudentRespList = new ArrayList<>();
        getResponseList(lst, StudentRespList);
        return StudentRespList;
    }

    public void getResponseList(@NonNull List<Student> lst, List<StudentResponseDTO> StudentRespList) {
        for (Student student : lst) {
            StudentResponseDTO studentResp = new StudentResponseDTO();
            studentResp.setId(student.getId());
            studentResp.setName(student.getName());
            studentResp.setEmail(student.getEmail());
            studentResp.setSubject(student.getSubject());
            studentResp.setAge(student.getAge());
            studentResp.setRollNo(student.getRollNo());
            studentResp.setMessage("Hello " + studentResp.getName() + " these are your details");
            StudentRespList.add(studentResp);
        }
    }

    // <------------------------------- PUT (Update) Function ------------------------------->

    public UpdateStudentResponseDTO updateStudent(Long id, UpdateStudentRequestDTO studentReq) {
        Student student = studentRepository.findByIdAndDeletedIsFalse(id).orElseThrow(
                () -> new ResourceNotFoundException("Student with id " + "< " + id + " >" + " not Found")
        );
        Student updatedStudent = student;
        fillUpdatedDetails(updatedStudent, studentReq);

        Student student1 = studentRepository.save(updatedStudent);
        return mapTOUpdatedDTO(student1);
    }

    private void fillUpdatedDetails(Student updatedStudent, UpdateStudentRequestDTO studentReq) {
        updatedStudent.setName(studentReq.getName());
        updatedStudent.setAge(studentReq.getAge());
        updatedStudent.setSubject(studentReq.getSubject());
        updatedStudent.setRollNo(studentReq.getRollNo());
        updatedStudent.setDeleted(false);
        updatedStudent.setUpdatedAt(LocalDateTime.now());
    }

    private UpdateStudentResponseDTO mapTOUpdatedDTO(Student student1) {
        UpdateStudentResponseDTO studentResponseDTO = new UpdateStudentResponseDTO();

        studentResponseDTO.setAge(student1.getAge());
        studentResponseDTO.setName(student1.getName());
        studentResponseDTO.setSubject(student1.getSubject());
        studentResponseDTO.setAge(student1.getAge());
        studentResponseDTO.setRollNo(student1.getRollNo());
        studentResponseDTO.setUpdateAt(LocalDateTime.now());
        studentResponseDTO.setMessage("student updated successfully");

        return studentResponseDTO;

    }

    // <-------------------------------  DELETE Function ------------------------------->

    // Hard Delete !
    public void deleteStudent(Long id) {
        Student studentToDelete = studentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Student with id " + "< " + id + " >" + " not Found")
        );

        studentRepository.delete(studentToDelete);
    }

    //Soft Delete !
    public void softDelete(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Student with id " + id + " not Found")
        );

        Student softDeleteStudent = student;
        softDeleteStudent.setDeleted(true);
        studentRepository.save(softDeleteStudent);
        return;
    }

}
