package in.example.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.example.dto.AddStudentRequestDto;
import in.example.dto.StudentDto;
import in.example.service.StudentService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentService studentService;

	@GetMapping
	public ResponseEntity<List<StudentDto>> getAllStudent() {
		return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudent());
	}

	@GetMapping("/{id}")
	public ResponseEntity<StudentDto> getStudentById(@PathVariable Integer id) {
		return ResponseEntity.ok(studentService.getStudentById(id));
	}

	@PostMapping
	public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<StudentDto> deleteStudent(@PathVariable Integer id) {
		studentService.deleteStudentById(id);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<StudentDto> updateStudent(@PathVariable Integer id,
			@RequestBody  AddStudentRequestDto addStudentRequestDto) {
		return ResponseEntity.ok(studentService.updateStudent(id, addStudentRequestDto));

	}

	@PatchMapping("/{id}")
	public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Integer id,
			@RequestBody Map<String,Object> updates) {
		return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
	}
}
