public class EmployeeBook {
    // инициализирую поля класса, с внутренней областью видимости
    private final Employee[] employees = new Employee[Employees_Size];
    private static final int Employees_Size = 10;
    private int index = 0; // счетчик

    // Метод для добавления сотрудника
    public boolean addEmployee(String fullName, int salary, int departmentId) {
        int index = idIndex();
        if (index == -1){
            System.out.println("Нет места! Максимум " + employees.length + " сотрудников");
            return false;
        }
        employees[index] = new Employee(fullName, departmentId, salary);
        return true;
    }
    // метод для перебора массива работников по Id, для получения нового ID (не занятого)
    private int idIndex(){
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null){
                return i;
            }
        }
        return -1;
    }

    // метод вывода заполненой информации о сотрудниках
    public void printAllEmployees(){
        //for-each (ТипПеременной имяПеременной: массивИлиКоллекция) {
        for (Employee employee : employees) {
            if (employee != null){
                System.out.println(employee);
            }
        }
    }

    // метод вывода заполненой информации о отделах
    public void printAllDepartmen(){
        //for-each (ТипПеременной имяПеременной: массивИлиКоллекция) {
        for (Employee employee : employees) {
            if (employee != null){
                System.out.println(employee);
            }
        }
    }

    // метод расчета средней зарплаты сотрудников
    public float calcAvgSalary(){
        float sumSalary = 0; // сумма зарплат
        int countEmployees = 0; // количество сотрудников в массиве

        for (Employee employee : employees){
            if (employee != null){
                countEmployees++;
                sumSalary = sumSalary + employee.getSalary();
            }
        }
    return sumSalary / countEmployees;

    }
    // метод выбора расчета налоговой ставки
    public double calcTaxByEmployees(Employee employee, String taxType){
        switch (taxType.toUpperCase()){
            case "PROPORTIONAL":
                return employee.getSalary() * 0.13;

            case "PROGRESSIVE":
                int salary = employee.getSalary();
                if (salary <= 150){
                    return salary * 0.13;
                }
                if (salary <= 350){
                    return salary * 0.17;
                }
                if (salary > 350){
                    return salary * 0.21;
                }

            default:
                System.out.println("Не изветсный метод расчета!");
                return 0.0;

        }
    }
    // метод выбора способа расчета
    public void calcTaxes(String taxType){
        System.out.println("Вывод расчета по шкале - " + taxType);

        for (Employee employee : employees){
            if (employee != null){
                double tax = calcTaxByEmployees(employee, taxType);
                System.out.println("Работник: " + employee.getFullName() +
                        ", ЗП: " + employee.getSalary() +
                        ", налог: " + tax);
                }
            }
        }

    // метод расчета индексации зарплаты по индексу отдела
    public void indexingSalaryDepartment (int departmentId, int persent) {
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartmentId() == departmentId) {
                int currentSalary = employee.getSalary();
                employee.setSalary((int) (currentSalary * (persent / 100f + 1)));
            }
        }
    }
    // метод расчета максимальной зарплаты в отделе
    public void maxSalaryDepartmen(int department, int minSalary){
        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];
            if (employee != null &&
                    employee.getDepartmentId() == department &&
                    employee.getSalary() > minSalary){
                System.out.printf("Найден работник с индексом %d%n",i);
                employee.printShortInfo();
                break;
            }
        }
    }
    // метод получения не фиксированной зарабатной платы
    public void findEmployeesWithWageSalary (int wage, int employeeNamber){
        int count = 0;
        int index = 0;
        while (index < employees.length && count < employeeNamber){
            Employee employee = employees[index];
            if (employee != null && employee.getSalary() < wage){
                count++;
            }
            index++;
            if (count == employeeNamber){
                break;
            }
        }
        if (count == 0){
            System.out.println("С такими критериями поиска работников нет");
        }
    }
    // метод для получения логического значения есть ли такой сотрудник
    public boolean conteinstsEmployeeBySlsry(Employee targetEmployee){
        for (Employee employee : employees){
            if (employee != null && employee.equals(targetEmployee)){
                return true;
            }
        }
        return false;
    }
    // метод для получения сотрудника по ID
    public Employee getEmployeeById(int id){
        for (Employee employee : employees){
            if (employee != null && employee.getId() == id){
                return employee;
            }
        }
        return null;
    }

    public void printAllDepartmenId(int id) {

            for (Employee employee : employees) {
                if (employee != null && employee.getDepartmentId() == id){
                    employee.printShortInfo();
                }
            }
    }

    public void printFullNames() {
        for (Employee employee : employees) {
            if (employee != null) {
                employee.printShortInfo();
            }
        }
    }

    // метод вывода сотрудников по отделам (группировка)
    public void printAllDepartments() {
        // Находим все существующие отделы
        java.util.Set<Integer> departments = new java.util.HashSet<>();
        for (Employee employee : employees) {
            if (employee != null) {
                departments.add(employee.getDepartmentId());
            }
        }

        // Выводим сотрудников по каждому отделу
        for (int deptId : departments) {
            System.out.println("Отдел " + deptId + ":");
            for (Employee employee : employees) {
                if (employee != null && employee.getDepartmentId() == deptId) {
                    System.out.println("  " + employee);
                }
            }
            System.out.println();
        }
    }

}


