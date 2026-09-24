package Check;

public class ObjArray {
    private String msg = "Hello World!";

    public void greet(){
        System.out.println(msg);
    }
    
    public static void main(String[] args) {
        ObjArray[] a = new ObjArray[5]; // here you just have created array

        // now initialize them with object
        for(int i = 0; i < a.length; i++){
            a[i] = new ObjArray();
        }

        for(int i = 0; i < a.length; i++){
            a[i].greet();
        }
    }
}