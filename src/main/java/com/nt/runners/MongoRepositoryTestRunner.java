package com.nt.runners;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.document.Employee;
import com.nt.service.IEmployeeMgmtService;

@Component
public class MongoRepositoryTestRunner implements CommandLineRunner {

    
	@Autowired
	private IEmployeeMgmtService empService;


	@Override
	public void run(String... args) throws Exception {
		
		  try 
		  {
			  Employee emp=new Employee("Lata", "Chennai", 8900.0);
		  emp.setCompany("TechMahindra"); 
		  //use service 
		  String msg=empService.saveEmployee(emp);
		  System.out.println(msg);
		 
		 } 
		  catch (Exception e) { e.printStackTrace(); }
		
		/*
		 * try { Iterable<Employee> it=empService.showAllEmployees();
		 * it.forEach(System.out::println); } catch (Exception e) { e.printStackTrace();
		 * }
		 */
		/*
		 * try { String msg=empService.showEmployeeById("693e83b4d3fcdd825442fca52");
		 * System.out.println(msg); } catch (Exception e) { e.printStackTrace(); }
		 */
		/*
		 * try { String
		 * msg=empService.updateEmployeeSalary("693e83b4d3fcdd825442fca5",10.0);
		 * System.out.println(msg); } catch (Exception e) { e.printStackTrace(); }
		 */
		/*
		 * try { String
		 * msg=empService.deleteEmployeesByIds(List.of("693e83b4d3fcdd825442fca5",
		 * "693e84d635cef399dfc658db")); System.out.println(msg); } catch (Exception e)
		 * { e.printStackTrace(); }
		 */
	}

}
