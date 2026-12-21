import java.io.IOException;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try {
            Service s = new Service();
            Scanner scanner = new Scanner(System.in);
            int wybor = -1;

            while (wybor != 0) {
                System.out.println("\n--- MENU ---");
                System.out.println("1 - Dodaj nowego studenta");
                System.out.println("2 - Wypisz wszystkich studentów");
                System.out.println("3 - Wyszukaj studenta po imieniu");
                System.out.println("4 - Usuń studenta");
                System.out.println("5 - Zaktualizuj wiek studenta");
                System.out.println("0 - Wyjście");
                System.out.print("Wybierz opcję: ");

                wybor = scanner.nextInt();
                scanner.nextLine(); // czyści bufor po nextInt()

                switch (wybor) {
                    case 1:
                        System.out.print("Podaj imię: ");
                        String name = scanner.nextLine();
                        System.out.print("Podaj nazwisko: ");
                        String surname = scanner.nextLine();
                        System.out.print("Podaj wiek: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Podaj datę urodzenia (np. 2002-05-14): ");
                        String birthDate = scanner.nextLine();

                        s.addStudent(new Student(name, surname, age, birthDate));
                        System.out.println("Student dodany.");
                        break;

                    case 2:
                        var students = s.getStudents();
                        System.out.println("\nLista studentów:");
                        for (Student current : students) {
                            System.out.println(current.ToString());
                        }
                        break;

                    case 3:
                        System.out.print("Podaj imię do wyszukania: ");
                        String searchName = scanner.nextLine();
                        Student found = s.findStudentByName(searchName);
                        if (found != null) {
                            System.out.println("Znaleziono: " + found.ToString());
                        } else {
                            System.out.println("Nie znaleziono studenta o imieniu: " + searchName);
                        }
                        break;

                    case 4:
                        System.out.print("Podaj imię studenta do usunięcia: ");
                        String delName = scanner.nextLine();
                        System.out.print("Podaj nazwisko studenta do usunięcia: ");
                        String delSurname = scanner.nextLine();

                        if (s.deleteStudent(delName, delSurname)) {
                            System.out.println("Student został usunięty z bazy.");
                        } else {
                            System.out.println("Nie znaleziono takiego studenta.");
                        }
                        break;

                    case 5:
                        System.out.print("Podaj imię studenta: ");
                        String updName = scanner.nextLine();
                        System.out.print("Podaj nazwisko studenta: ");
                        String updSurname = scanner.nextLine();
                        System.out.print("Podaj nowy wiek: ");
                        int newAge = scanner.nextInt();
                        scanner.nextLine();

                        if (s.updateStudentAge(updName, updSurname, newAge)) {
                            System.out.println("Wiek studenta został zaktualizowany.");
                        } else {
                            System.out.println("Nie znaleziono takiego studenta.");
                        }
                        break;

                    case 0:
                        System.out.println("Koniec programu.");
                        break;

                    default:
                        System.out.println("Nieznana opcja.");
                }
            }

            scanner.close();
        } catch (IOException e) {
            System.out.println("Błąd operacji na pliku: " + e.getMessage());
        }
    }
}
