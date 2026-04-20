import java.util.*;

public class C_buffer {
	
    private Vector<Object> data;
    
    public C_buffer (){
    	data = new Vector<Object>(); 
    }    

    public int size(){
    	return data.size();
    }

    public synchronized void saveRequest (String[] r){
    	data.add(r[0]); // add Node name
    	data.add(r[1]);// add port
    	notifyAll(); // wake up any thread waiting for data
    }

    public void show(){
		for (int i=0; i<data.size();i++)
		    System.out.print(" "+data.get(i)+" ");
		System.out.println(" ");
    }
    
    public void add(Object o){
    	data.add(o);
    }

    // BLOCKING get - waits until data is available
    synchronized public Object get(){
    	while (data.size() == 0){
    	    try {
    	    	wait(); // wait until saveRequest() calls notifyAll()
    	    } catch (InterruptedException e) {
    	    	System.out.println("Buffer wait interrupted: " + e);
    	    }
    	}
    	Object o = data.get(0);
    	data.remove(0);
    	return o;
    }
}
