package in.example.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import in.example.dto.AddStudentRequestDto;
import in.example.dto.StudentDto;

@Service
public interface StudentService {
	
	StudentDto getStudentById(Integer id);

	List<StudentDto> getAllStudent();

	StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

	void deleteStudentById(Integer id);

	StudentDto updateStudent(Integer id, AddStudentRequestDto addStudentRequestDto);

	StudentDto updatePartialStudent(Integer id, Map<String, Object> updates);
}
