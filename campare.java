public class campare implements Comparable<campare>{
    int age;
    int mark;
    campare(int age,int mark){
        this.age=age;
        this.mark=mark;
    }
    
    public int compareTo(campare o){
        int diff =(int) (this.mark - o.mark);
        return diff;
       
    }
}
