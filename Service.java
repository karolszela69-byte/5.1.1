import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Service {

    public void addStudent(Student student) throws IOException {
        var f = new FileWriter("db.txt", true);
        var b = new BufferedWriter(f);
        b.append(student.ToString());
        b.newLine();
        b.close();
    }

    public Collection<Student> getStudents() throws IOException {
        var ret = new ArrayList<Student>();
        var f = new FileReader("db.txt");
        var reader = new BufferedReader(f);
        String line = "";
        while (true) {
            line = reader.readLine();
            if (line == null) break;
            if (!line.trim().isEmpty()) {
                ret.add(Student.Parse(line));
            }
        }
        reader.close();
        return ret;
    }

    
    public Student findStudentByName(String name) throws IOException {
        var students = getStudents();
        for (Student current : students) {
            if (current.GetName().equalsIgnoreCase(name)) {
                return current;
            }
        }
        return null;
    }

    
    public boolean deleteStudent(String name, String surname) throws IOException {
        var students = getStudents();
        var updatedList = new ArrayList<Student>();
        boolean removed = false;

        for (Student current : students) {
            if (!removed && current.GetName().equalsIgnoreCase(name) && current.GetSurname().equalsIgnoreCase(surname)) {
                removed = true; // pomijamy tego studenta (usuwamy pierwszą pasującą linię)
                continue;
            }
            updatedList.add(current);
        }

        if (removed) {
            saveAllStudents(updatedList);
        }
        return removed;
    }

    
    public boolean updateStudentAge(String name, String surname, int newAge) throws IOException {
        var students = getStudents();
        boolean updated = false;

        for (Student current : students) {
            if (current.GetName().equalsIgnoreCase(name) && current.GetSurname().equalsIgnoreCase(surname)) {
                current.SetAge(newAge);
                updated = true;
                break;
            }
        }

        if (updated) {
            saveAllStudents(students);
        }
        return updated;
    }

    
    private void saveAllStudents(Collection<Student> students) throws IOException {
        var f = new FileWriter("db.txt", false); // false = nadpisz plik
        var b = new BufferedWriter(f);
        for (Student current : students) {
            b.write(current.ToString());
            b.newLine();
        }
        b.close();
    }
}
