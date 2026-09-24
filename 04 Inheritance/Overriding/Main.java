package Overriding;

public class Main {
    public static void main(String[] args) {
        // Vehicle[] v = new Vehicle[3];

        // for(int i = 0; i < 3; i++){
        //     v[i] = new Vehicle();
        // }

        // for(int i = 0; i < 3; i++){
        //     v[i].move();
        // }


        /*new thing*/
        Vehicle[] v = {new Car(), new Bicycle()};

        v[1].move(); // this is bicycle
        v[0].move(); // car
    }
}
