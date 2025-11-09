package repositories;
import java.lang.*;
import java.util.*;
import entities.*;
import interfaces.*;
public class EmployeeRepo implements IEmployeeRepo
{
	public void addEmployee(Employee e)
	{
		Employee[] EmployeeList=this.getAllEmployee();
		
		for(int i=0;i<EmployeeList.length;i++)
		{
			if(EmployeeList[i]==null)
			{
				EmployeeList[i]=e;
				break;
			}
		}
		
		this.write(EmployeeList);
	}
	public void removeEmployee(String key)
	{
		Employee[] EmployeeList=this.getAllEmployee();
		
		for(int i=0;i<EmployeeList.length;i++)
		{
			if(EmployeeList[i]!=null)
			{
				if(EmployeeList[i].getUserId().equals(key))
				{
					EmployeeList[i]=null;
					break;
				}
			}
			
		}
		
		this.write(EmployeeList);
	}
	public void updateEmployee(Employee e)
	{
		Employee[] EmployeeList=this.getAllEmployee();
		
		for(int i=0;i<EmployeeList.length;i++)
		{
			if(EmployeeList[i]!=null)
			{
				if(EmployeeList[i].getUserId().equals(e.getUserId()))
				{
					EmployeeList[i]=e;
					break;
				}
			}
			
		}
		
		this.write(EmployeeList);
	}
	public Employee searchEmployeeByUserId(String id)
	{
		Employee[] EmployeeList=this.getAllEmployee();
		
		for(int i=0;i<EmployeeList.length;i++)
		{
			if(EmployeeList[i]!=null)
			{
				if(EmployeeList[i].getUserId().equals(id))
				{
					return EmployeeList[i];
				}
			}
			
		}

		return null;
	}
	public Employee[] getAllEmployee()
	{
		FileIO fio=new FileIO();
		String[] data= fio.readFile("repositories/data/Employee.txt");
		
		
		Employee e=new Employee();
		Employee[] EmployeeList=new Employee[100];
		int i=0;
		for(String str:data)
		{
			
			if(str!=null)
			{
				System.out.println(str);
				EmployeeList[i]=e.formEmployee(str);
				
			}
			
			i++;
		}
		
		return EmployeeList;
	}
	
	public void write(Employee[] EmployeeList)
	{
		String[] data=new String[100];
		for(int i=0;i<100;i++)
		{
			if(EmployeeList[i]!=null)
			{
				data[i]=EmployeeList [i].toStringEmployee();
			}
			
		}
		FileIO fio=new FileIO();
		fio.writeFile(data, "repositories/data/Employee.txt");
	}
}