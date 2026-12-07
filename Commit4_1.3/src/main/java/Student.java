
public class Student {

  private String Name;
  private String Surname;
  private int Age;
  private String Field;
  private String BirthDate;

  public Student(String name, String surname, int age, String field, String birthDate) {
    Name = name;
    Surname = surname;
    Age = age;
    Field = field;
    BirthDate = birthDate;
  }

  public String GetName() {return Name;}
  public String GetSurname() {return Surname;}
  public int GetAge() {return Age;}
  public String GetField() {return Field;}
  public String GetBirthDate() {return BirthDate;}

  public String ToString() {
    return Name + ";" + Surname + ";" + Integer.toString(Age)
        + ";" + Field + ";" + BirthDate;
  }

  public static Student Parse(String str) {
    String[] data = str.split(";", -1);

    if (data.length == 4) {
      try {
        return new Student(data[0], data[1],
            Integer.parseInt(data[2]), data[3], "");
      } catch (NumberFormatException e) {
        return new Student("Parse Error", "", -1, "", "");
      }
    }

    if (data.length != 5)
      return new Student("Parse Error", "", -1, "", "");

    try {
      return new Student(data[0], data[1],
          Integer.parseInt(data[2]), data[3], data[4]);
    } catch (NumberFormatException e) {
      return new Student("Parse Error", "", -1, "", "");
    }
  }
}
