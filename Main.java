import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<LibraryItem> items = Arrays.asList(
            new Book("Путь Абая ", 400),
            new Magazine("Vogue ",200),
            new Newspaper("Жас Алаш ", 100)
        );

        PriceVisitor priceVisitor = new PriceVisitor();
        InfoVisitor infoVisitor = new InfoVisitor();

        for (LibraryItem item : items){
            item.accept(priceVisitor);
            item.accept(infoVisitor);
        }

        System.out.println("Total price: " + priceVisitor.getTotalCost());
    }
}
