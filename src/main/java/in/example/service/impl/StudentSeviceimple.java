package in.example.service.impl;

import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.example.dto.AddStudentRequestDto;
import in.example.dto.StudentDto;
import in.example.entity.Student;
import in.example.repository.StudentRepository;
import in.example.service.StudentService;

@Service
public class StudentSeviceimple implements StudentService {

	@Autowired
	private StudentRepository repository;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public List<StudentDto> getAllStudent() {
		List<Student> students = repository.findAll();
		List<StudentDto> studentDtoList = students.stream()
				.map(student -> new StudentDto(student.getId(), student.getName(), student.getEmail())).toList();
		return studentDtoList;
	}

	@Override
	public StudentDto getStudentById(Integer id) {
		Student stud = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found"));
		StudentDto studentDto = modelMapper.map(stud, StudentDto.class);
		return studentDto;
	}

	@Override
	public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
		Student newstudent = modelMapper.map(addStudentRequestDto, Student.class);
		Student student = repository.save(newstudent);
		return modelMapper.map(student, StudentDto.class);
	}

	@Override
	public void deleteStudentById(Integer id) {
		if (!repository.existsById(id)) {
			throw new IllegalArgumentException("Student does not exist by id:" + id);
		}
		repository.deleteById(id);

	}

	@Override
	public StudentDto updateStudent(Integer id, AddStudentRequestDto addStudentRequestDto) {
		Student student = repository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student not found id" + id));
		modelMapper.map(addStudentRequestDto, student);
		repository.save(student);
		return modelMapper.map(student, StudentDto.class);
	}

	@Override
	public StudentDto updatePartialStudent(Integer id, Map<String, Object> updates) {
		Student student = repository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student not found id" + id));
		updates.forEach((field, value) -> {
			switch (field) {
			case "name":
				student.setName((String) value);
				break;
			case "email":
				student.setEmail((String) value);
				break;
			default:
				throw new IllegalArgumentException("Field id not supported");
			}
		});

		repository.save(student);
		return modelMapper.map(student, StudentDto.class);
	}

}
