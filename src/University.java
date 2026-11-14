public class University {
    private String name;
    private Student[] students = new Student[100];
    private int count;

    public University(String name) { this.name = name; }

    public void addStudent(Student s) { students[count++] = s; }

    public double averageGrade() {
        double sum = 0;
        for (int i = 0; i < count; i++) sum += students[i].getGrade();
        return count == 0 ? 0 : sum / count;

        }

        public void loadFromFile(String path) {
            System.out.println("Читаем файл " + path + "...");
            addStudent(new Student("Ivan", "4"));
            addStudent(new Student("Anna", "9"));

        }

        public void printReport() {
            System.out.println("=== Отчёт: " + name + " ===");
            for (int i = 0; i < count; i++)
                System.out.println(students[i].getName() + ": " + students[i].getGrade());
            System.out.println("Средний балл: " + averageGrade());

        }

        public void sendEmail(String to, String text) {
            System.out.println("Письмо " + to + ": " + text);
        }

    }

}
