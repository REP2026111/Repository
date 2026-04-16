public class Salary {
    void main java{
        float salary = Float.parseFloat(IO.readln("Type your salary"));
        float percent = Float.parseFloat(IO.readln("Type the percent"));
        float nsalary = salary + (salary * percent/100);
        IO.println("The new salary is " + nsalary);
    }
}