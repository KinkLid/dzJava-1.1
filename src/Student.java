import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class Student {
    private final String name;
    private final List<Book> books;

    public Student(String name, List<Book> books) {
        this.name = Objects.requireNonNull(name);
        if (books == null || books.size() < 5)
            throw new IllegalArgumentException("У студента должно быть минимум 5 книг");
        this.books = List.copyOf(books);
    }

    public List<Book> getBooks() { return books; }

    @Override public String toString() {
        return "Студент{name='%s', книг=%d}".formatted(name, books.size());
    }

    public record Book(String title, String author, int year, int pages) {
            public Book(String title, String author, int year, int pages) {
                this.title = Objects.requireNonNull(title);
                this.author = Objects.requireNonNull(author);
                this.year = year;
                this.pages = pages;
            }
        }

    /**
     1 Вывести в консоль каждого студента (переопределите toString)
     2 Получить для каждого студента список книг
     3 Получить книги
     4 Отсортировать книги по количеству страниц (Не забывайте про условия для сравнения объектов)
     5 Оставить только уникальные книги
     6 Отфильтровать книги, оставив только те, которые были выпущены после 2000 года
     7 Ограничить стрим на 3 элементах
     8 Получить из книг годы выпуска
     9 При помощи методов короткого замыкания (почитайте самостоятельно что это такое) вернуть Optional от книги
     10 При помощи методов получения значения из Optional вывести в консоль год выпуска найденной книги, либо запись о том, что такая книга отсутствует
     */
    public static void oneStream() {
        Stream.of(
                        new Student("Аня", List.of(
                                new Book("Clean Code", "Robert C. Martin", 2008, 464),
                                new Book("Effective Java", "Joshua Bloch", 2018, 416),
                                new Book("Thinking in Java", "Bruce Eckel", 2006, 1150),
                                new Book("The Pragmatic Programmer", "Andrew Hunt", 2019, 352),
                                new Book("Java Concurrency in Practice", "Brian Goetz", 2006, 432),
                                new Book("Refactoring", "Martin Fowler", 2018, 448)
                        )),
                        new Student("Борис", List.of(
                                new Book("Kotlin in Action", "Dmitry Jemerov", 2017, 360),
                                new Book("Head First Design Patterns", "Eric Freeman", 2020, 694),
                                new Book("Domain-Driven Design", "Eric Evans", 2003, 560),
                                new Book("Clean Architecture", "Robert C. Martin", 2017, 432),
                                new Book("Algorithms", "Robert Sedgewick", 2011, 955)
                        )),
                        new Student("Света", List.of(
                                new Book("Design Patterns", "GoF", 1994, 395), // отфильтруется (<=2000)
                                new Book("Spring in Action", "Craig Walls", 2018, 520),
                                new Book("Microservices Patterns", "Chris Richardson", 2018, 520),
                                new Book("Building Microservices", "Sam Newman", 2021, 352),
                                new Book("Kubernetes: Up & Running", "Kelsey Hightower", 2022, 320),
                                new Book("Refactoring", "Martin Fowler", 2018, 448) // дубликат для distinct()
                        ))
                )
                .peek(System.out::println)                      // 1
                .map(Student::getBooks)                         // 2
                .flatMap(List::stream)                          // 3
                .sorted(Comparator.comparingInt(Book::pages))   // 4
                .distinct()                                     // 5
                .filter(b -> b.year() > 2000)                   // 6
                .limit(3)                                       // 7
                .map(Book::year)                                // 8
                .findFirst()                                    // 9
                .ifPresentOrElse(                               // 10
                        y  -> System.out.println("Год выпуска: " + y),
                        () -> System.out.println("Книга не найдена")
                );
    }

    public static void main(String[] args) {
        oneStream();
    }
}
