// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class day01 {
   // static int [][] mat={{1,2,3},{4,5,6},{7,8,9}};
    public static void findpaths(int i,int j,int n,int [][] mat,ArrayList<Integer> path,List<List<Integer>> allpaths){
        if(i>=n||j>=n){
            return;
        }
        path.add(mat[i][j]);
        if(i==n-1&&j==n-1){
            allpaths.add(new ArrayList<>(path));
        }
        else{
            findpaths(i+1,j,n,mat,path,allpaths);
            findpaths(i,j+1,n,mat,path,allpaths);
        }
        path.remove(path.size()-1);
    }
    public static void main(String[] args) {
        int n=3;
      int [][] mat={{1,2,3},{4,5,6},{7,8,9}};
       List<List<Integer>> allpaths=new ArrayList<>();
       findpaths(0,0,n,mat,new ArrayList<>(),allpaths);
       for(List<Integer> l:allpaths){
           System.out.println(l);
       }
    }
}