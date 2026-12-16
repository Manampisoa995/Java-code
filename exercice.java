public class Main{
    // int x;
    int modelYears;
    String modelName;

     public Main(String modelName) {
    // Call the two-parameter constructor to reuse code and set a default year    
        this(2022,modelName);
  }
    public Main(int modelYears,String modelName)  {
        this.modelName = modelName;
        this.modelYears = modelYears;
    }
    public  void printInfo() {
        System.out.println(modelName + "age:"+ modelYears);
    }
    public static void main(String[] args) {
        // Main myobject = new Main(5);
        Main myobject1 = new Main("corvett");
        Main myobject2 = new Main(2020,"ccorvett2");
        myobject1.printInfo();
        myobject2.printInfo();


        // System.out.println(myobject.x);
    }

}