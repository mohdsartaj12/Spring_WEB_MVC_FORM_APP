package in.ashokit.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.binding.Student;
import in.ashokit.entity.StudentEntity;
import in.ashokit.repo.StudentRepository;

@Controller
public class StudentController {
	
	// we are Injecting the student repository into rest controller
	@Autowired
	private StudentRepository repo;
	
	// 1 * method to load student form
	
	@GetMapping("/login")
	public String loadForm(Model model) {  //send the data from controller to UI we use the Model object
		
		
		
		// here we remove the boiler plate code the code which is repeated..
		// 1 - we just select the code that is repeated and then right click Refactor -> Extract method and we give a name of that method (like - loadFormData) after that the long code will be change into small method 
		
		loadFormData(model);

		
		return "index";
	}

	// 2 * this method we write to handle the form submission
	
	private void loadFormData(Model model) {
		List<String> coursesList = new ArrayList<>();
		coursesList.add("java");
		coursesList.add("DevOps");
		coursesList.add("AWS");
		coursesList.add("Python");
		
		List<String> timingsList = new ArrayList<>();
		timingsList.add("Morning");
		timingsList.add("Afternoon");
		timingsList.add("Evening");
		
		// To bind the Student data to the form i am sending student object also in the model 
		Student student = new Student();
		// Now to send these ⬆️ Data to UI we use model.addAttribute
		model.addAttribute("courses", coursesList);
		model.addAttribute("timings", timingsList);
		model.addAttribute("student", student);
	}
	
	// 3 * method to save student form data
	
	@PostMapping("/save")
	public String handleSubmit(Student s, Model model) {	// Student is find binding Object and i am taking as a method parameter and model is used to send the data from controller to UI   			
		
		// Logic to save 
		
		StudentEntity entity = new StudentEntity();
		
		//copy data from binding object to entity object
		BeanUtils.copyProperties(s, entity);
		
		entity.setTimings(Arrays.toString(s.getTimings()));
		
		
		repo.save(entity); 
		
		model.addAttribute("msg", "Student Saved");
		
		loadFormData(model);

		
		//u can see that we are writing this ⬆️code in the upper class method ( public String loadForm(Model model) ) so we remove the boiler plate code by doing some steps see a the method.  
		
		return "index"; 
		
	} 
	
	// method to display saved student data
	
	@GetMapping("/viewStudents")
	public String getStudentsData(Model model) {
		
		// logic to fetch and send student data
		
		List<StudentEntity> studentsList = repo.findAll(); // here i use the repo.findall it means i want all the students here..it will give list of students 
		
		model.addAttribute("students", studentsList);  //here .. to send the data to UI we use model.addattribute
		
		return "data";
	}

}

// model - model is a interface it is a map which is used to send the data form controller to UI 
// once the data is send to UI we go to the data.jsp page and add some tag for that 















