package BookDetails;

public class Main {
    public static void main(String[] args){
        Book book1 = new Book("dolu", "ani", 2000, 2023);
        System.out.println("Book 1 Details: \n");
        book1.display();
        Book book2 = new Book("hoho", "haha", 5000, 2021);
        System.out.println("Book 2 Details: \n");
        book2.display();
    }
}
