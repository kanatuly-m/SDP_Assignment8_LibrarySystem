public class InfoVisitor implements LibraryVisitor{
    public void visit(Book book ){
        System.out.println("Book: " + book.getTitle() + "Price: " + book.getRentalPrice());
    }

    public void visit(Magazine magazine ){
        System.out.println("magazine: " + magazine.getTitle() + "Price:" + magazine.getRentalPrice());
    }

    public void visit (Newspaper newspaper){
        System.out.println("Newspaper: " + newspaper.getTitle() + "Price:" + newspaper.getRentalPrice());
    }
    
}
