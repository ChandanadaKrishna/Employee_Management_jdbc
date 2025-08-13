package com.durgasoft.dao;

import com.durgasoft.beans.Employee;
import com.durgasoft.factory.ConnectionFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {
    Connection connection= ConnectionFactory.getConnection();
    @Override
    public String add(Employee employee) {
        String status="";

        try{
            Statement statement=connection.createStatement();
            int rowCount=statement.executeUpdate("insert into emp1 values("+employee.getEno()+",'"+employee.getEname()+"',"+employee.getEsal()+",'"+employee.getEaddr()+"')");
            if (rowCount==1){
                status="success";
            }
            else{
                status="fail";
            }
        }catch (Exception exception){
            exception.printStackTrace();
        }
        return status;
    }

    @Override
    public Employee search(int eno) {
        Employee employee=null;
        try{
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery("select * from emp1 where eno="+eno);
            boolean b=resultSet.next();
            if(b==true){
                employee=new Employee();
                employee.setEno(resultSet.getInt("eno"));
                employee.setEname(resultSet.getString("ename"));
                employee.setEsal(resultSet.getInt("esal"));
                employee.setEaddr(resultSet.getString("eaddr"));
            }
            else{
                employee=null;
            }
        }
        catch (Exception exception){
            exception.printStackTrace();
        }
        return employee;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employeeList=null;
        try{
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery("select * from emp1");
             employeeList=new ArrayList<>();
            while(resultSet.next()){
                Employee employee=new Employee();
                employee.setEno(resultSet.getInt(1));
                employee.setEname(resultSet.getString(2));
                employee.setEsal(resultSet.getInt(3));
                employee.setEaddr(resultSet.getString(4));
                employeeList.add(employee);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return employeeList;
    }

    @Override
    public String update(Employee employee) {
        return "";
    }

    @Override
    public String delete(int eno) {
        return "";
    }
}
