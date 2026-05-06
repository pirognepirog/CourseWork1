import java.util.Objects;

public class Employee {

// инициализирую поля класса, с внутренней областью видимости
    private String fullName; //ФИО
    private int salary; // зарплата
    private int departmentId; // код департамента
    private final int id; // код работника (уникальный по final)

    private static int counterId = 1; // поле счетчика с точкой старта = 1
                                      //Оно переносится из счетчика, и затем
                                      // счетчик увеличивает свое значение.
//создаю контруктор
    public Employee (String fullName, int salary, int departmentId){
        this.id = counterId++;
        this.fullName = fullName;
        this.salary = salary;
        this.departmentId = departmentId;
    }

// инициализация геттеров для чтения данных
    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getSalary() {
        return salary;
    }

    public int getDepartmentId() {
        return departmentId;
    }

// инициализация сеттеров для изменения данных (зарплата и номер отдела по условию)
    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

//контракт equals Для бухгалтерского учета сравнение должно проходить только по значению зарплаты.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // если класс равен объекту
        if (this == null || getClass() != obj.getClass()) return false;  // если класс равен Null или не равен объекту
        Employee employee = (Employee) obj; // Привожу Object к Employee, чтобы получить доступ к полям Employee
        return Objects.equals(salary, employee.salary);// провожу сравнение зарплаты
    }

//Вывод всех данных — через переопределение метода toString
    @Override
    public String toString() {
        return "Код работника: " + id +
                ", ФИО: " + fullName +
                ", заработная плата - " + salary +
                ", код отдела - " + departmentId;
    }
//вывод только имени и зарплаты — через вызов System.out.println в отдельном методе

    public void printShortInfo(){
        System.out.printf("ФИО: %s, Зарплата: %d%n", fullName, salary); // выводит данные в формате!!! printf
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(salary);
    }
}
