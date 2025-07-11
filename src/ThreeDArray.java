// arr[0]----------1 2 3
//                 4 5 6
// arr[1]----------7 8 9
//                 10 11 12

//                 arr[0][1][2]-------------[depth][row][column]

import java.util.ArrayList;

public class ThreeDArray{
    public static void main(String[] args) {
        ArrayList<ArrayList<ArrayList<Integer>>> arr3D= new ArrayList<>();

        //add depth first in 3d array
        arr3D.add(new ArrayList<>());


        //add row to depth
        arr3D.get(0).add(new ArrayList<>());

        //add column to depth
        arr3D.get(0).get(0).add(10);
        arr3D.get(0).get(0).add(20);


        //define other row
        arr3D.get(0).add(new ArrayList<>());
        arr3D.get(0).get(1).add(30);
        arr3D.get(0).get(0).add(40);



        // while creating 3d array  follow given pattern
            // arr3D-------->list depths
            // arr3D.get(0)--------------->one depth layer which is a list of rows
            // 3D.get(0).get(0)----------->one row which is a list of columns(integers)
    }
}