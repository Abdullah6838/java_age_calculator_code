import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

//Take full date of birth calculate age
class a
{
    public static void main(String arg[])
    {
        System.out.print("Enter Date of birth (YYYY-MM-DD): ");
        Scanner input = new Scanner(System.in);
        String birth_year = input.nextLine();
        input.close();

        LocalDate birthDate = LocalDate.parse(birth_year);

        LocalDate currentDate = LocalDate.now();

        Period age = Period.between(birthDate, currentDate);

        System.out.println("You Age is: " + age.getYears());
    }
}
