//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    // создаю отделы с сотрудниками
        EmployeeBook employeeBook = new EmployeeBook();

        employeeBook.addEmployee("Иванов Иван Иванович",1,50_000);
        employeeBook.addEmployee("Петров Петр Петрович",2,60_000);
        employeeBook.addEmployee("Сидоров Сидр Сидорович",3,70_000);
        employeeBook.addEmployee("Грачев Олег Иванович",1,80_000);
        employeeBook.addEmployee("Попугаев Даниил Васильевич",2,90_000);

        System.out.println("Вывод информации о сотрудниках:");
        employeeBook.printAllEmployees();

        System.out.println("Вывод информации о отделах:");
        employeeBook.printAllDepartmen();

        System.out.println("Вывод информации о отделах по ID № 1:");
        employeeBook.printAllDepartmenId(1);

        System.out.println("Вывод информации о полном имени сотрудников:");
        employeeBook.printFullNames();

        System.out.println("Вывод по отделам:");
        employeeBook.printAllDepartments();

        System.out.println("Вывод информации в соответствии с систомой налогооблажения:");
        employeeBook.calcTaxes("PROPORTIONAL");
        employeeBook.calcTaxes("PROGRESSIVE");

        System.out.println("Средняя зарплата по отделам " + employeeBook.calcAvgSalary());
        employeeBook.indexingSalaryDepartment(1, 13);
        System.out.println("Индексация зарплат для отдела 1 выполнена");
        employeeBook.printAllDepartmen();

        System.out.println("Вывод информации о сотруднике с максимальной ЗП:");
        employeeBook.maxSalaryDepartmen(1,70);

        System.out.println("Вывод информации о не фиксированной ЗП:");
        employeeBook.findEmployeesWithWageSalary(50000,1);



    }
}