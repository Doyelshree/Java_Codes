package BookDetails;

public class Book {
    private String bookName;
    private String authorName;
    private int price;
    private int yearPublished;

    public Book(String bookName, String authorName, int price, int yearPublished){
        this.bookName = bookName;
        this.authorName = authorName;
        this.price = price;
        this.yearPublished = yearPublished;
    }

    public String getbookName(){
        return bookName;
    }
    public String getauthorName(){
        return authorName;
    }
    public int getprice(){
        return price;
    }
    public int getyearPublished(){
        return yearPublished;
    }

    public void display(){
        System.out.println("Book Name: "+bookName);
        System.out.println("Author Name: "+authorName);
        System.out.println("Price: "+price);
        System.out.println("Year Published: "+yearPublished);
    }
}
