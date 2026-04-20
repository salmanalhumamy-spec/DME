import java.net.*;
import java.io.*;

public class C_mutex extends Thread {
    C_buffer buffer;
    Socket   s;
    int      port;

    String n_host;
    int    n_port;
	
    public C_mutex (C_buffer b, int p){
		buffer = b;
		port = p;
    }

    public void run(){
	try { 
	    // Server socket listening on port 7001 - this is where the token comes back
	    ServerSocket ss_back = new ServerSocket(7001);
		
	    while (true){
	    	System.out.println("C:mutex   Buffer size is "+ buffer.size());
		
		// BLOCKING call - waits until a request is available in the buffer
		n_host = (String) buffer.get();
		n_port = Integer.parseInt((String) buffer.get());
		
		System.out.println("C:mutex   Granting token to " + n_host + ":" + n_port);
		    
		// Grant the token - connect to the node and send a message
		try {
		    Socket tokenSocket = new Socket(n_host, n_port);
		    PrintWriter pout = new PrintWriter(tokenSocket.getOutputStream(), true);
		    pout.println("TOKEN");
		    tokenSocket.close();
		    System.out.println("C:mutex   Token successfully granted to " + n_host + ":" + n_port);
		} catch (IOException e) {
		    System.out.println(e);
		    System.out.println("CRASH Mutex connecting to the node for granting the TOKEN" + e);
		}
		    
		// Wait for the token to be returned - THIS IS BLOCKING
		try {
		    Socket returnSocket = ss_back.accept();
		    returnSocket.close();
		    System.out.println("C:mutex   Token returned from " + n_host + ":" + n_port);
		} catch (IOException e) {
		    System.out.println(e);
		    System.out.println("CRASH Mutex waiting for the TOKEN back" + e);
		}

	    }// endwhile

	} catch (Exception e) { System.out.print("C_mutex Exception: " + e); }
   }
}
