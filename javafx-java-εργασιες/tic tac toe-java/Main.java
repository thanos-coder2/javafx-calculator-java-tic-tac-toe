import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        TicTacToe game = new TicTacToe();
        char player1, player2;

        //επιλογη συμβολου απο τον παικτη 1
        while (true){
            System.out.println("O paiktis 1 epeleje X h O");
            String input = sc.nextLine();
            
            if (input.length() == 1 &&
               (input.charAt(0) == 'X' || input.charAt(0) == 'x'
             || input.charAt(0) == 'O' || input.charAt(0) == 'o')) {

                player1 = input.charAt(0);
                player2 = (player1 == 'X' || player1 == 'x') ? 'O' : 'X';
                break;
            } else {
                System.out.println("lathos epilogi!");
            }
        }
        char currentPlayer = player1;
        //κυριος βροχος παιχνιδιου
        while (true){
            game.print();
            System.out.println("paizei o paiktis" + currentPlayer);
            int x, y;
            //ελεγχος σωστης εισοδος
            try {
                System.out.println("dose grami (0-2):");
                x = Integer.parseInt(sc.nextLine());
                System.out.println("dose stile 0-2");
                y = Integer.parseInt(sc.nextLine());
                
            } catch (Exception e) {
                System.out.println("dose mono akeraioys arithous");
                continue;
            }
            //διμιουργια σημειου
            Point p = new Point();
            p.setX(x);
            p.setY(y);
            p.setLetter(currentPlayer);

            //ελεγχος σιγουρης κινησης
            if (!game.checkPoint(p)){
                continue;
            }
            //τοποθετηση στο πινακα
            game.setPointsElement(p);
            //ελεγχος για νικη
            if(game.checkWon()){
                game.print();
                System.out.println("nikhse o paikths" + currentPlayer + "!");
                break;
            }
            //ελεγχος για ισοπαλια 
            if (game.isFull()){
                game.print();
                System.out.println("Isopalia");
                break;
            }
            //αλλαγη παικτη
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
        sc.close();
    }
    
}
