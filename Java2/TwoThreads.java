class JavaThread extends Thread{
    public void run(){
        for(int i=1; i<=5; i++){
            System.out.println("JAVA " + i);
        }
    }
}
class ProgrammingThread extends Thread{
    public void run(){
        for(int i=1; i<=10; i++){
        System.out.println("PROGRAMMING " + i);
        }
    }
}
public class TwoThreads{
    public static void main ( String args []){
        JavaThread t1 = new JavaThread();
        ProgrammingThread t2 = new ProgrammingThread();
        t1.start();
        t2.start();
    }
}