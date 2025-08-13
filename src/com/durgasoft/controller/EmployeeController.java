package com.durgasoft.controller;

import com.durgasoft.beans.Employee;
import com.durgasoft.factory.EmployeeServiceFactory;
import com.durgasoft.service.EmployeeService;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;

public class EmployeeController {

    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
    EmployeeService employeeService=EmployeeServiceFactory.getEmployeeService();

    public void addEmployee(){
        try {
            System.out.println("Enter employee id: ");
            int eno= Integer.parseInt(bufferedReader.readLine());
            Employee employee=employeeService.searchEmployee(eno);
            if(employee==null) {
                System.out.println("Enter employee name: ");
                String ename = bufferedReader.readLine();
                System.out.println("Enter employee salary: ");
                Float esal = Float.parseFloat(bufferedReader.readLine());
                System.out.println("Enter employee address: ");
                String eaddr = bufferedReader.readLine();
                employee = new Employee();
                employee.setEno(eno);
                employee.setEname(ename);
                employee.setEsal(esal);
                employee.setEaddr(eaddr);
                String status = employeeService.addEmployee(employee);
                System.out.println("status :" + status);
            }
            else{
                System.out.println("status : employee already exist");
            }
        }
        catch (Exception exception){
            exception.printStackTrace();
        }


    }
    public void searchEmployee(){

        try{
            System.out.print("Enter employee id: ");
            int eno=Integer.parseInt(bufferedReader.readLine());
            Employee employee=employeeService.searchEmployee(eno);
            if(employee==null){
                System.out.println("employeee does not exists");
            }
            else{
                System.out.println("employee details");
                System.out.println("=======================");
                System.out.println("employee id: "+employee.getEno());
                System.out.println("employee name: "+employee.getEname());
                System.out.println("employee salary: "+employee.getEsal());
                System.out.println("employee address: "+employee.getEaddr());
            }
        }
        catch (Exception exception){
            exception.printStackTrace();
        }

    }

    public void getAllEmployees(){
        List<Employee> employeeList=employeeService.getAllEmployees();
        Iterator<Employee> iterator=employeeList.iterator();
        System.out.println("ENO\tENAME\tEsal\tEaddress");
        System.out.println("------------------------");
        while(iterator.hasNext()){
            Employee employee=iterator.next();
            System.out.print(employee.getEno()+"\t");
            System.out.print(employee.getEname()+"\t");
            System.out.print(employee.getEsal()+"\t");
            System.out.print(employee.getEaddr()+"\n");
        }

    }
    public void updateEmployee(){

    }
    public void deleteEmployee(){

    }
}
