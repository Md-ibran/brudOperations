package com.brudoperations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.brudoperations.entity.Bus;
import com.brudoperations.entity.Comment;
import com.brudoperations.entity.Course;
import com.brudoperations.entity.Employee;
import com.brudoperations.entity.Hotel;
import com.brudoperations.entity.Post;
import com.brudoperations.entity.Profile;
import com.brudoperations.entity.Review;
import com.brudoperations.entity.Stop;
import com.brudoperations.entity.Student;
import com.brudoperations.entity.User;
import com.brudoperations.repository.BusRepository;
import com.brudoperations.repository.CommentRepository;
import com.brudoperations.repository.CourseRepository;
import com.brudoperations.repository.EmployeeRepository;
import com.brudoperations.repository.HotelRepository;
import com.brudoperations.repository.PostRepository;
import com.brudoperations.repository.ReviewRepository;
import com.brudoperations.repository.StudentRepository;
import com.brudoperations.repository.UserRepository;

import jakarta.transaction.Transactional;

@SpringBootTest
class BrudoperationsApplicationTests {
	
    @Autowired
	private EmployeeRepository employeeRepository;
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private CommentRepository commentRepository;
    
    @Autowired
    private HotelRepository hotelRepository;
    
    @Autowired
    private BusRepository busRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    
  
	
	@Test
	void saveEmployee() {
		Employee emp = new Employee();
		emp.setFirstName("Azam");
		emp.setLastName("Ansarii");
		emp.setEmail("azamalam@gmail.com");
		emp.setMobile("3748329428");
		
		employeeRepository.save(emp);
		
	}
	
	@Test
	void FindEmployee() {
		Optional<Employee> byId = employeeRepository.findById(1L);
		if(byId.isPresent()) {
			Employee employee = byId.get();
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getMobile());
			System.out.println(employee.getMobile());
			
		}else {
			System.out.println("Data Is nOt PResent");
		}
	}
	
	@Test
	void deleteEmployee() {
		employeeRepository.deleteById(6L);
	}
	
	@Test
	void updateEmployee() {
		
		Optional<Employee> opemp = employeeRepository.findById(5L);
		if(opemp.isPresent()) {
			Employee emp = opemp.get();
			emp.setFirstName("Tazam");
			emp.setLastName("Alamu");
			emp.setEmail("tazamu@gmail.com");
			emp.setMobile("7364883923");
			
			employeeRepository.save(emp);
		}else {
			System.out.println("Data IS not present");
		}
	}
	
	@Test
	void findAllEmployee() {
		Iterable<Employee> employee = employeeRepository.findAll();
		for(Employee employees: employee) {
			System.out.println(employees.getId());
			System.out.println(employees.getFirstName());
			System.out.println(employees.getLastName());
			System.out.println(employees.getEmail());
			System.out.println(employees.getMobile());
		}
			
		}
	
	@Test
	void findById() {
		Optional<Employee> opemp = employeeRepository.findById(1L);
		if(opemp.isPresent()) {
			Employee employee = opemp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}else {
			System.out.println("Data Is Not Present");
		}
		
		
		
	}
	
	@Test
	void findByEmail() {
		Optional<Employee> opemp = employeeRepository.findByEmail("devilkhan0024@gmail.com");
		if(opemp.isPresent()) {
		Employee employee = opemp.get();
		System.out.println(employee.getFirstName());
		System.out.println(employee.getLastName());
		System.out.println(employee.getEmail());
		System.out.println(employee.getMobile());
		
		
		}else {
			System.out.println("Data Is not present");
		}
	}
	
	
	@Test
	void findByMobile() {
		Optional<Employee> opemp = employeeRepository.findByMobile("9905212784");
		if(opemp.isPresent()) {
			Employee employee = opemp.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}else {
			System.out.println("Data Is Not Present");
		}
		
		
	}
	
	@Test
	void findByEmailAndMobile() {
		Optional<Employee> opemp = employeeRepository.findByEmailAndMobile("devilkhan0024@gmail.com", "9905212784");
	    if(opemp.isPresent()) {
	    	Employee employee = opemp.get();
	    	System.out.println(employee.getId());
	    	System.out.println(employee.getFirstName());
	    	System.out.println(employee.getLastName());
	    	System.out.println(employee.getEmail());
	    	System.out.println(employee.getMobile());
	    	
	    }else {
	    	System.out.println("Data Is Not Present");
	    }
		
		
	}
	
	@Test
	void findByEmailOrMobile() {
		 List<Employee> employee = employeeRepository.findByEmailOrMobile("devilkhan0024@gmail.com", "7992259085");
		 for(Employee employees:employee) {
			System.out.println(employees.getId());
			System.out.println(employees.getFirstName());
			System.out.println(employees.getLastName());
			System.out.println(employees.getEmail());
			System.out.println(employees.getMobile());
		 }
		
		
	}
	
	@Test
	void existsByEmail() {
		boolean opemp = employeeRepository.existsByEmail("devilkhan0024@gmail.com");
		System.out.println(opemp);
	}
	
	@Test
	void existsByMobile() {
		boolean byMobile = employeeRepository.existsByMobile("7992349085");
		System.out.println(byMobile);
	}
	
	@Test
	void findByFirstNameContaining() {
		List<Employee> opemp = employeeRepository.findByFirstNameContaining("taz");
		for(Employee employee:opemp) {
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}
	}
	
	@Test
	void findByLastNameContaining() {
		List<Employee> employee = employeeRepository.findByLastNameContaining("A");
		for(Employee employees:employee) {
			System.out.println(employees.getId());
			System.out.println(employees.getFirstName());
			System.out.println(employees.getLastName());
			System.out.println(employees.getEmail());
			System.out.println(employees.getMobile());
		}
	}
	
	@Test
	void getEmployeeByEmail() {
		Optional<Employee> empl = employeeRepository.getEmployeeByEmail("devilkhan0024@gmail.com");
		if(empl.isPresent()) {
			Employee employee = empl.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}else {
			System.out.println("Data Is not Present");
		}
		
	}
	
	@Test
	void getEmployeeByMobile() {
		Optional<Employee> empl = employeeRepository.getEmployeeByMobile("7992259085");
		if(empl.isPresent()) {
			Employee employee = empl.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}else {
			System.out.println("Data Is not Present Sorry Sir");
		}
	}
	
	@Test
	void getAllEmployeeByEmailOrMobile() {
		Iterable<Employee> empl = employeeRepository.getAllEmployeeByEmailOrMobile("devilkhan0024@gmail.com", "7992259085");
		for(Employee employee : empl) {
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}
	}
	
	@Test
	void getEmployeeByEmailAndMobile() {
		Optional<Employee> empl = employeeRepository.getEmployeeByEmailAndMobile("devilkhan0024@gmail.com", "9905212784");
		if(empl.isPresent()) {
			Employee employee = empl.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}else {
			System.out.println("Data Is not Present");
		}
	}
	
	@Test
	void findByEmailUsingSql() {
		Optional<Employee> empl = employeeRepository.findByEmailUsingSql("devilkhan0024@gmail.com");
		if(empl.isPresent()) {
			Employee employee = empl.get();
			System.out.println(employee.getId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getMobile());
		}else {
			System.out.println("Data Is not present");
		}
	}
	
	@Test
	void savePost() {
		Post post = new Post();
		post.setTitle("Devops Master By PSA");
		postRepository.save(post);
		
		
	}
	
	
	@Test
	void saveComment1() {
		Comment comment = new Comment();
		comment.setDescription("BVery Nice Topic");
		
		Comment comment1 = new Comment();
		comment1.setDescription("WOW PANkAJ SIR YOU ARE GGREAT");
		
		List<Comment> c = new ArrayList<>();
		c.add(comment);
		c.add(comment1);
		
		Optional<Post> byId = postRepository.findById(1L);
		Post post = byId.get();
		post.setComment(c);
		
		postRepository.save(post);
		
		
	}
	
	@Test
	void saveComment2() {
		Comment comment = new Comment();
		comment.setDescription("WOw Sir You Are Awesome");
		
		Comment comment1 = new Comment();
		comment1.setDescription("I LOVE PSA");
		
		List<Comment> c = new ArrayList<>();
		c.add(comment);
		c.add(comment1);
		
		Optional<Post> opost = postRepository.findById(2L);
		Post post = opost.get();
		post.setComment(c);
		
		postRepository.save(post);
		
		
		
	}
	
	@Test
	void getPostById() {
		Optional<Post> byId = postRepository.findById(1L);
		Post post = byId.get();
		System.out.println(post.getTitle());
		List<Comment> comment = post.getComment();
		for(Comment c : comment) {
			System.out.println(c.getId());
			System.out.println(c.getDescription());
		}
		
	}
	

		
	
	@Test
	void getPostForComment() {
		Comment comment = commentRepository.findById(5L).get();
		
	Post post = comment.getPost();
	
	System.out.println(post.getId());
	System.out.println(post.getTitle());
		
		
	}
	@Test
	@Transactional
	 void getPostAndComments() {
		Post post = postRepository.findById(1L).get();
		System.out.println(post.getId());
		System.out.println(post.getTitle());
		
		List<Comment> comment = post.getComment();
		
		for(Comment c : comment) {
			System.out.println(c.getId());
			System.out.println(c.getDescription());
		}
		 
	 }
	
	
	
	
	
	
	
	
	
	
	
	@Test
	void saveHotel() {
		Hotel hotel = new Hotel();
		hotel.setHotelName("BURJ KHALIFA , DUBAI");
		hotelRepository.save(hotel);
		
		
	}
	
	@Test
	void saveReviews() {
		Review reviews = new Review();
		reviews.setHotelReviews("Wahhhhhh Glory");
		
		Review review2 = new Review();
		review2.setHotelReviews("Mauj KArdi BHAiii MAza Aaa Gyaaa");
		
		List<Review> r = new ArrayList<>();
		r.add(reviews);
		r.add(review2);
		
		Optional<Hotel> byId = hotelRepository.findById(1L);
		Hotel hotel = byId.get();
		
		hotel.setReview(r);
		
		hotelRepository.save(hotel);
		
	}
	
	@Test
	void busName() {
		Bus bus = new Bus();
		bus.setBusName("105 , Btm Layout To Jaynagar");
		busRepository.save(bus);
		
	}
	
	@Test
	void busWithStopsName() {
		
		Bus bus = busRepository.findById(1L).get();
		
		Stop stops = new Stop();
		stops.setStopName("UB CIty Bus Stop");
		
		Stop stop1 = new Stop();
		stop1.setStopName("BTM LAyout Last Stage");
		
		Stop stop2 = new Stop();
		stop2.setStopName("Andheri Bus Stop");
		
		Stop stop4 = new Stop();
		stop4.setStopName("YAshvantpur Railway Station");
		
		Stop stop5 =  new Stop();
		stop5.setStopName("Airport BEngalurur");
		
		List<Stop> s = new ArrayList<>();
		s.add(stops);
		s.add(stop1);
		s.add(stop2);
		s.add(stop4);
		s.add(stop5);
		
		bus.setStops(s);
		
		
		
		busRepository.save(bus);
		
	}
	
	@Test
	void AddStudent() {
		Student students = new Student();
		students.setName("Ibran");
		studentRepository.save(students);
		
	
		
	}
	
	@Test
	void courseName() {
		
		Student student = studentRepository.findById(1L).get();
		
		Course courses = new Course();
		courses.setCourseName("Java");
		
		Course courses1 = new Course();
		courses1.setCourseName("Devops");
		
		List<Course> c1 = new ArrayList<>();
		c1.add(courses);
		c1.add(courses1);
		
		student.setCourse(c1);
		
		studentRepository.save(student);
		
		
		
	}
	@Test
	void saveUserAndProfile() {
		Profile profile = new Profile();
		profile.setBio("FAcebook Profile");
		
		User user = new User();
		user.setName("Devil");
		user.setProfile(profile);
		
		userRepository.save(user);
		
		
		
		
	}
	

		
	

	
		
		
	
	


}
