public class TicTacToe {

    // Μεταβλητή που δείχνει αν υπάρχει νικητής
    private boolean won;

    // Πίνακας 9 σημείων 3x3 τρίλιζα
    private Point[] points;

    // Constructor
    // Αρχικοποιεί όλα τα κουτάκια με '-'
    public TicTacToe() {
        won = false;
        points = new Point[9];

        for (int i = 0; i < 9; i++) {
            points[i] = new Point();
        }
    }

    // Επιστρέφει αν υπάρχει νικητής
    public boolean getWon() {
        return won;
    }

    // Ελέγχει αν ένα σημείο είναι σωστο
    public boolean checkPoint(Point p) {

        int x = p.getX();
        int y = p.getY();
        char l = p.getLetter();

        if (x < 0 || x > 2 || y < 0 || y > 2) {
            System.out.println("Λάθος συντεταγμένες!");
            return false;
        }

        if (!(l == 'X' || l == 'x' || l == 'O' || l == 'o')) {
            System.out.println("Λάθος σύμβολο!");
            return false;
        }

        int index = x * 3 + y;

        if (points[index].getLetter() != '-') {
            System.out.println("Η θέση είναι ήδη παιγμένη!");
            return false;
        }

        return true;
    }

    // Τοποθετεί ένα σημείο στον πίνακα
    public void setPointsElement(Point p) {
        if (checkPoint(p)) {
            int index = p.getX() * 3 + p.getY();
            points[index] = p;
        }
    }

    // Ελέγχει αν υπάρχει νικητής
    public boolean checkWon() {

        int[][] wins = {
                {0,1,2},{3,4,5},{6,7,8}, 
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}          
        };

        for (int[] w : wins) {
            char a = points[w[0]].getLetter();
            char b = points[w[1]].getLetter();
            char c = points[w[2]].getLetter();

            if (a != '-' && a == b && b == c) {
                won = true;
                return true;
            }
        }

        won = false;
        return false;
    }

    // Εκτυπώνει την τρίλιζα
    public void print() {
        for (int i = 0; i < 9; i++) {
            System.out.print(points[i].getLetter() + " ");
            if ((i + 1) % 3 == 0)
                System.out.println();
        }
    }

    // Ελέγχει αν ο πίνακας έχει γεμίσει 
    public boolean isFull() {
        for (Point p : points) {
            if (p.getLetter() == '-')
                return false;
        }
        return true;
    }
}
