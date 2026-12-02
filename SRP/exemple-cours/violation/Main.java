class Book {
 private final String title, author, content;
 Book(String t,String a,String c){title=t;author=a;content=c;}
 String getTitle(){return title;} String getAuthor(){return author;} String getContent(){return content;}
 void printToScreen(){System.out.println(title+" / "+author+" / "+content);}
 void saveToDatabase(){System.out.println("Sauvegarde : "+title);}
 void emprunter(String lecteur){System.out.println("Emprunt : "+title+" par "+lecteur);}
}

public class Main {
    public static void main(String[] args) {
        Book b=new Book("Les principes SOLID","Etudiants de M1-GL","Révision des principes SOLID");
        b.printToScreen();
        b.saveToDatabase();
        b.emprunter("Marcial");
    }
}
