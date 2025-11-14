import java.io.*;

class Student implements Serializable {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return id + " - " + name;
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            // Serialize
            Student s = new Student(1, "Abhi");
            ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream("student.ser"));
            oos.writeObject(s);
            oos.close();
            System.out.println("Student Serialized!");

            // Deserialize
            ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream("student.ser"));
            Student obj = (Student) ois.readObject();
            ois.close();

            System.out.println("Deserialized Student: " + obj);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
