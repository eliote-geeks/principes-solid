class BookSRP {
 private final String title,author,content;
 BookSRP(String t,String a,String c){title=t;author=a;content=c;}
 String getTitle(){return title;} String getAuthor(){return author;} String getContent(){return content;}
}
class BookPrinter {
 void printToScreen(BookSRP b){System.out.println(b.getTitle()+" / "+b.getAuthor()+" / "+b.getContent());}
 void printToHTML(BookSRP b){System.out.println("<h1>"+b.getTitle()+"</h1>");}
}
class BookSaver {
 void saveToDatabase(BookSRP b){System.out.println("Sauvegarde : "+b.getTitle());}
 void saveToFile(BookSRP b,String filename){System.out.println("Sauvegarde : "+filename);}
}
class BookBusinessLogic {
 void emprunter(BookSRP b,String lecteur){System.out.println("Emprunt : "+b.getTitle()+" par "+lecteur);}
 void autreService(BookSRP b){System.out.println(b.getTitle());}
}

public class Main {
    public static void main(String[] args) {
        BookSRP b=new BookSRP("Les principes SOLID","Etudiants de M1-GL","Révision des principes SOLID");
        new BookPrinter().printToScreen(b);
        new BookSaver().saveToDatabase(b);
        new BookBusinessLogic().emprunter(b,"Marcial");
    }
}
