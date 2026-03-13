import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Scanner input = new Scanner(System.in);
        ArrayList<String> books = new ArrayList<>();
        ArrayList<String> author = new ArrayList<>();
        int count = 0;
        String option2 = null;
        String nA = null;


        int option = 6;
        boolean thisis = true;

        while (thisis == true) {

            Thread.sleep(1000);
            System.out.println("\n Welcome to Samara`s Archive  \n\n 1. Add a new book \n 2. Search by title \n 3. Exclude by title  \n 4. List all books \n 5. Exit \n\nChoice a option -> ");
            option = input.nextInt();
            input.nextLine();

            //Professora, esse input.nextLine desta forma ocasiona a quebra do programa caso seja inputado uma STRING,
            //poderia ser resolvido com um try catch mas como evitamos utilizar agora optei por nao colocar no codigo
            //sendo assim o "erro" continua aqui.
            //----------------------------------------------------------------------------------------------------------
            switch (option) {
                case 1:
                    Methods.addBook(option2,input,books,author);
                    count = books.size();
                    break;

                case 2:
                    Methods.searchBook(option2,input,count,nA,books,author);
                    Thread.sleep(3000);
                    break;

                case 3:
                    Methods.removeBook(option2,input,count, nA, books);
                    count = books.size();
                    break;

                case 4:
                    Methods.listAllBooks(count, nA, books,author);
                    Thread.sleep(4000);
                    break;

                case 5:
                    thisis = false;
                    System.out.println("Bye bye!");
                    Thread.sleep(10000);
                    System.out.println("Are you still here?... Someone forgot the break, i will do this \n" + "\nbreaking.");
                    Thread.sleep(900);
                    System.out.println(".");
                    Thread.sleep(900);
                    System.out.println(".");
                    Thread.sleep(900);
                    System.out.println(".");
                    break;

                default:
                    System.out.println("Invalid Option");
                    break;
            }
        }
    }
}

