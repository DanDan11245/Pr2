package lab2;

public class Main {
    public static void main(String[] args) {
        Author author = new Author();
        System.out.println(author);
        author.setName("Александр Пушкин");
        author.setEmail("1924@torpedomoscow.ru");
        author.setAge(34);
        author.setGender('M');
        System.out.println(author);
        Author author2 = new Author("Лев Иванов", "Torpedo@1924.ru", 'M', 19);
        System.out.println(author2);
        System.out.println(author2.getName());
    }
}
