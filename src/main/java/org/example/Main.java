package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Создаем книги
        Book book1 = new Book("Java Basics", "John Doe", 1999, 300, "123-456");
        Book book2 = new Book("Advanced Java", "Jane Smith", 2005, 450, "789-012");
        Book book3 = new Book("Design Patterns", "Robert Johnson", 2010, 500, "345-678");
        Book book4 = new Book("Clean Code", "Martin Fowler", 2008, 400, "901-234");
        Book book5 = new Book("Algorithms", "Thomas Cormen", 2001, 1200, "567-890");
        Book book6 = new Book("Data Structures", "Mark Allen", 2003, 600, "111-222");
        Book book7 = new Book("Web Development", "Sarah Wilson", 2015, 350, "333-444");
        Book book8 = new Book("Database Systems", "David Brown", 2007, 550, "555-666");
        Book book9 = new Book("Machine Learning", "Emily Davis", 2018, 700, "777-888");
        Book book10 = new Book("Operating Systems", "Michael Taylor", 2004, 800, "999-000");

        // Создаем студентов и добавляем им книги
        Student student1 = new Student("Alice", 20);
        student1.addBook(book1);
        student1.addBook(book2);
        student1.addBook(book3);
        student1.addBook(book4);
        student1.addBook(book5);

        Student student2 = new Student("Bob", 21);
        student2.addBook(book2);
        student2.addBook(book6);
        student2.addBook(book7);
        student2.addBook(book8);
        student2.addBook(book9);

        Student student3 = new Student("Charlie", 22);
        student3.addBook(book3);
        student3.addBook(book7);
        student3.addBook(book8);
        student3.addBook(book9);
        student3.addBook(book10);

        Student student4 = new Student("Diana", 23);
        student4.addBook(book4);
        student4.addBook(book5);
        student4.addBook(book6);
        student4.addBook(book7);
        student4.addBook(book8);

        // Создаем коллекцию студентов
        ArrayList<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);

        // Выполняем все операции одним стримом без промежуточных переменных
        students.stream()
                // Вывести в консоль каждого студента
                .peek(System.out::println)
                // Получить для каждого студента список книг
                .flatMap(student -> student.getBooks().stream())
                // Получить книги (уже получены через flatMap)
                // Отсортировать книги по количеству страниц
                .sorted((b1, b2) -> Integer.compare(b1.getPages(), b2.getPages()))
                // Оставить только уникальные книги
                .distinct()
                // Отфильтровать книги, оставив только те, которые были выпущены после 2000 года
                .filter(book -> book.getYear() > 2000)
                // Ограничить стрим на 3 элементах
                .limit(3)
                // Получить из книг годы выпуска
                .map(Book::getYear)
                // При помощи методов короткого замыкания вернуть Optional
                .findFirst()
                // При помощи методов получения значения из Optional вывести результат
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Книга отсутствует")
                );
    }
}