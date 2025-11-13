public class OverloadCons {
    public static void main(String[] args) {
        //Create boxes using the various constructors
        Box mybox1 = new Box(10, 20, 15);
        Box mybox2 = new Box();
        Box mycube = new Box(7);
        double vol;

        //get the volume of the first box
        vol = mybox1.volume();
        System.out.println("Volume of mybox1 is: " + vol);

        //get the volume of the Second box
        vol = mybox2.volume();
        System.out.println("Volume of mybox2 is: " + vol);

        //get the volume of cube
        vol = mycube.volume();
        System.out.println("Volume of mycube is: " + vol);
    }
}