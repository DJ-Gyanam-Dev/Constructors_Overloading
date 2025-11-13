public class Box {
    double width;
    double height;
    double depth;

    //constructor used when all dimensions specified
    Box(double w, double h, double d){
        width = w;
        height = h;
        depth = d;
    }
    //constructor used when no dimensions specified
    Box(){
        width = -1; /*used -1 to indicate an uninitialized box */
        height = -1;
        depth = -1;
    }
    //constructor when cube is created
    Box(double len){
        width = height = depth = len;
    }
    //compute and return the volume
    double volume(){
        return width * height * depth;
    }
}
