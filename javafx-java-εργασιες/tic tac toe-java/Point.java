public class Point {
    private int x;
    private int y;
    private  char letter;
    //constructor
    //για το σημειο με τιμες -1 και γραμμα '-'
    public Point(){
        x = -1;
        y = -1;
        letter = '-';
    }

    //θετουμε την τιμη του x
    public void setX(int x){
        this.x = x;
    }

    //επιστρεφουμε την τιμη του x
    public int getX(){
        return x;
    }

    //θετουμε την τιμη του y
    public void setY(int y){
        this.y= y;
    }

    //επιστρεφουμε την τιμη του y
    public int getY(){
        return y;
    }
    //θετουμε το χαρακτητα του σημειου
    public void setLetter(char letter){
        this.letter = letter;
    }
    //επιστρεφει το γραμμα του σημειου 
    public char getLetter(){
        return letter;
    }
    //εκτυπωνουμε ολα τα στοιχεια του σημειου
    public void print(){
        System.out.println("x="+ x + ",y=" + y + ",letter=" + letter);
    }

}
