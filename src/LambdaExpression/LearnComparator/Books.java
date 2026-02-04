package LambdaExpression.LearnComparator;

public class Books {

    int pages;
    String name;
    int price;

    @Override
    public String toString() {
        return "Books{" +
                "pages=" + pages +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    public Books(int price, String name, int pages) {
        this.price = price;
        this.name = name;
        this.pages = pages;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }
}
