package main;

import model.Student;

public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[5];
        students[0] = new Student(1, "Іванов", "Іван", "Іванович", "2001", "Львів", "123456", "Комп'ютерні науки", 3, "КН-31");
        students[1] = new Student(2, "Петренко", "Петро", "Петрович", "2003", "Київ", "654321", "Економіка", 2, "ЕК-21");
        students[2] = new Student(3, "Сидоренко", "Олег", "Олександрович", "2004", "Одеса", "987654", "Комп'ютерні науки", 2, "КН-21");
        students[3] = new Student(4, "Коваленко", "Марія", "Ігорівна", "2000", "Львів", "112233", "Філологія", 4, "ФЛ-41");
        students[4] = new Student(5, "Мельник", "Анна", "Василівна", "2005", "Харків", "445566", "Комп'ютерні науки", 1, "КН-11");

        System.out.println("Студенти факультету Комп'ютерні науки:");
        printByFacultet(students, "Комп'ютерні науки");


        System.out.println("\nСтуденти, які народились після 2002 року:");
        printByYear(students, 2002);

        System.out.println("\nСтуденти групи КН-21:");
        printByGroup(students, "КН-21");
    }



    public static void printByFacultet(Student[] arr, String facultet) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getFacultet().equals(facultet)) {
                System.out.println(arr[i]);
            }
        }
    }

    public static void printByYear(Student[] arr, int year) {
        for (int i = 0; i < arr.length; i++) {
            int y = Integer.parseInt(arr[i].getBirthDate());
            if (y > year) {
                System.out.println(arr[i]);
            }
        }
    }

    public static void printByGroup(Student[] arr, String group) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getGroup().equals(group)) {
                System.out.println(arr[i]);
            }
        }
    }
}
