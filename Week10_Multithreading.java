import java.util.*;
class MsgPrinterThread extends Thread {
	private final String msg; private final int interval;
	MsgPrinterThread(String m,int ms){ msg=m; interval=ms; }
	public void run(){ try { while(true){ System.out.println(msg); Thread.sleep(interval); } } catch (InterruptedException e){} }
}
class MsgPrinterRunnable implements Runnable {
	private final String msg; private final int interval;
	MsgPrinterRunnable(String m,int ms){ msg=m; interval=ms; }
	public void run(){ try { while(true){ System.out.println(msg); Thread.sleep(interval); } } catch (InterruptedException e){} }
}
// Simple producer-consumer
class Buffer {
	private Integer value = null;
	public synchronized void produce(int v) throws InterruptedException {
		while (value != null) wait();
		value = v; System.out.println("Produced " + v); notifyAll();
	}
	public synchronized int consume() throws InterruptedException {
		while (value == null) wait();
		int v = value; value = null; System.out.println("Consumed " + v); notifyAll(); return v;
	}
}
public class Week10_Multithreading {
	public static void main(String[] args) throws Exception {
		// Thread extension demo
		new MsgPrinterThread("Good Morning",1000).start();
		new Thread(new MsgPrinterRunnable("Hello",2000)).start();
		new Thread(new MsgPrinterRunnable("Welcome",3000)).start();
		// Producer-Consumer
		Buffer buf = new Buffer();
		Thread prod = new Thread(() -> { try { for (int i=1;i<=5;i++){ buf.produce(i); Thread.sleep(500); } } catch(Exception e){} });
		Thread cons = new Thread(() -> { try { for (int i=1;i<=5;i++){ buf.consume(); Thread.sleep(800); } } catch(Exception e){} });
		prod.start(); cons.start();
		prod.join(); cons.join();
		System.out.println("Producer-consumer demo finished (threads for messages still run — kill program to exit).");
	}
}
