package thread;

public class RunnableProgram1 {
    public static void main(String[] args){

        Runnable runnable=()->{
            Thread t=Thread.currentThread();
            for(int i=0;i<=20;i++){
                System.out.println("child thread "+i+" name "+t.getName());
            }
        };
        RunnableProgram runnableProgram=new RunnableProgram();
        Thread t1=new Thread(runnableProgram);
        Thread t2=new Thread(runnableProgram);
        Thread t3=new Thread(runnableProgram);

        t1.setName("pgm1");
        t2.setName("pgm2");
        t3.setName("pgm3");
        t1.start();
        t2.start();
        t3.start();
    }
}
