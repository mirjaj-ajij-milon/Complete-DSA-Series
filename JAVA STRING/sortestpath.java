
import java.util.*;
public class sortestpath{

    public static float getshortestpath(String path){
        int x=0,y=0;
        for(int i =0; i<path.length(); i++){
            char direction = path.charAt(i);
            // North 
            if(direction == 'N'){
                y++;
            }
            //South
            else if (direction == 'S') {
                y--;
            }
            //west
            else if(direction == 'W'){
                x--;
            }
            //East
            else{
                x++;
            }

            
        }
        int x2 = x*x;
        int y2 = y*y;
        return (float)Math.sqrt(x2 + y2);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        String path;
        System.out.println("Enter the path  want to reach (W ,E ,S ,N) : ");
        path = sc.nextLine();


        System.out.println(" The Shortesrt Path is : " + getshortestpath(path));

    }
}