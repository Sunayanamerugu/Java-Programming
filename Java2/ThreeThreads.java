class GoodMorning extends Thread{
    public void run(){
        try{
            for(int i = 1; i<=5; i++){
            System.out.println("Good Morning " + i);
            Thread.sleep(1000);
            }
        }catch(Exception e){}
    }
}
class Hello extends Thread{
    public void run(){
        try{
            for(int i=1; i<=5; i++){
            System.out.println("Hello "+ i);
            Thread.sleep(2000);
            }
        }catch(Exception e){}
    }
}
class Welcome extends Thread{
    public void run(){
        try{
            for(int i=1; i<=5;i++){
            System.out.println("Welcome "+i);
            Thread.sleep(3000);
            }
        }catch(Exception e){}
    }
}
public class ThreeThreads {
    public static void main (String args[]){
    GoodMorning gm = new GoodMorning();
    Hello h = new Hello();
    Welcome w = new Welcome();
    gm.start();
    h.start();
    w.start();
    }
}
