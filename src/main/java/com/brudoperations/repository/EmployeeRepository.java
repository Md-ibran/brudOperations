package com.brudoperations.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.brudoperations.entity.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Long>{
	
	Optional<Employee>findByEmail(String email);
	Optional<Employee>findByMobile(String mobile);
	Optional<Employee>findByEmailAndMobile(String email, String mobile);
	List<Employee>findByEmailOrMobile(String email, String mobile);
	boolean existsByEmail(String email);
	boolean existsByMobile(String mobile);
	List<Employee>findByFirstNameContaining(String prefix);
	List<Employee>findByLastNameContaining(String suffix);
	
	@Query("select e from Employee e where e.email = :x")
	Optional<Employee>getEmployeeByEmail(@Param("x")String email);
	
	
	@Query("select e from Employee e where e.mobile = :y" )
	Optional<Employee>getEmployeeByMobile(@Param("y")String mobile);
	
	
	@Query("select e from Employee e where e.email= :email or e.mobile =:mobile ")
	List<Employee>getAllEmployeeByEmailOrMobile(@Param("email")String email, @Param("mobile")String mobile);
	
	@Query("select e from Employee e where e.email = :email and e.mobile = :mobile")
	Optional<Employee>getEmployeeByEmailAndMobile(@Param("email")String email , @Param("mobile")String mobile);
	
	@Query(value = "select * from employees where email = ?1" , nativeQuery = true)
	Optional<Employee>findByEmailUsingSql(String email);

}
