
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    try {
      Service s = new Service();

      while (true) {
        System.out.println();
        System.out.println("1 - dodaj studenta");
        System.out.println("2 - wypisz wszystkich studentow");
        System.out.println("3 - wyszukaj studenta po imieniu");
        System.out.println("0 - wyjscie");
        System.out.print("Wybierz: ");
        String choice = scanner.nextLine().trim();

        if (choice.equals("1")) {
          System.out.print("Imie: ");
          String name = scanner.nextLine().trim();
          System.out.print("Nazwisko: ");
          String surname = scanner.nextLine().trim();
          System.out.print("Wiek: ");
          String ageText = scanner.nextLine().trim();
          System.out.print("Kierunek: ");
          String field = scanner.nextLine().trim();
          System.out.print("Data urodzenia: ");
          String birthDate = scanner.nextLine().trim();

          if (name.isEmpty() || surname.isEmpty() || field.isEmpty()
              || birthDate.isEmpty()
              || name.contains(";") || surname.contains(";")
              || field.contains(";") || birthDate.contains(";")) {
            System.out.println("Pola nie moga byc puste ani zawierac znaku ;");
            continue;
          }

          try {
            int age = Integer.parseInt(ageText);
            s.addStudent(new Student(name, surname, age, field, birthDate));
            System.out.println("Dodano studenta.");
          } catch (NumberFormatException e) {
            System.out.println("Wiek musi byc liczba calkowita.");
          }

        } else if (choice.equals("2")) {
          try {
            var students = s.getStudents();
            for (Student current : students) {
              System.out.println(current.GetName() + " " + current.GetSurname()
                  + ", wiek: " + current.GetAge()
                  + ", kierunek: " + current.GetField()
                  + ", data urodzenia: " + current.GetBirthDate());
            }
          } catch (FileNotFoundException e) {
            System.out.println("Baza jest pusta.");
          }

        } else if (choice.equals("3")) {
          System.out.print("Podaj imie studenta: ");
          String searchName = scanner.nextLine().trim();

          try {
            Student found = s.findStudentByName(searchName);

            if (found != null) {
              System.out.println(found.GetName() + " " + found.GetSurname()
                  + ", wiek: " + found.GetAge()
                  + ", kierunek: " + found.GetField()
                  + ", data urodzenia: " + found.GetBirthDate());
            } else {
              System.out.println("Nie znaleziono studenta.");
            }
          } catch (FileNotFoundException e) {
            System.out.println("Baza jest pusta.");
          }

        } else if (choice.equals("0")) {
          break;
        } else {
          System.out.println("Nieznana opcja.");
        }
      }
    } catch (IOException e) {
      System.out.println("Blad pliku: " + e.getMessage());
    }
  }
}
