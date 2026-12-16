public class Main{
    String example = "string object attribue";
    static void myFuction () {
        System.out.println("my method is called");
    }
    public static void main (String[] args){
        final int number = 12;
        double mydouble = number;
        int number2 = 1;
        String HL = "Hello worlds";
        System.out.println(HL);
        System.out.println(mydouble);
        //concatenation
        System.out.println("concatenation hello"+HL);
        System.err.println("le resultat est "+(number+number2));
        String[] car = {"1","2","teste"};
        int i = 0;
        
        for (i=0 ; i< car.length;i++ ) {
            System.out.println(car[i]);
            
        }
        System.out.println(car[0]);
        myFuction();
        Main myMain = new Main();
        System.out.println(myMain.example);
    }
}