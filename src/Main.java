import com.durgasoft.controller.EmployeeController;
import com.durgasoft.factory.EmployeeControllerFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        System.out.println("welcome to employee management system");
        try{
            BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(System.in));
            EmployeeController employeeController= EmployeeControllerFactory.getEmployeeController();
            while(true){
                System.out.println("1. add employee");
                System.out.println("2. search employee");
                System.out.println("3. getAll employee");
                System.out.println("4. update employee");
                System.out.println("5. delete employee");
                System.out.println("6. exit");

                System.out.print("please enter the option : ");
                int userOption= Integer.parseInt(bufferedReader.readLine());

                switch(userOption){
                    case 1:
                        System.out.println(" ADD MODULE ");
                        System.out.println("--------------------");
                        employeeController.addEmployee();
                        break;
                    case 2:
                        System.out.println("SEARCH MODULE  ");
                        System.out.println("--------------------");
                        employeeController.searchEmployee();
                        break;
                    case 3:
                        System.out.println("getALL module ");
                       System.out.println("--------------------");
                        employeeController.getAllEmployees();
                        System.out.println();
                        break;
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                        System.out.println("thankyou for using employee management system");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("invalid option please choose 1,2,3,4 and 5");
                        break;
                }

            }
        }
        catch (Exception exception){
            exception.printStackTrace();
        }

    }
}