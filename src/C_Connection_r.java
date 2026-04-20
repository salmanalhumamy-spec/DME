import java.net.*;
import java.io.*;

// Reacts to a node request.
// Receives and records the node request in the buffer.
public class C_Connection_r extends Thread {
	
    C_buffer 	   buffer;// To save the order
    Socket 	   s;// To connect to the Node
    InputStream    in;//To input the data from socket
    BufferedReader bin;// To read
       	
    public C_Connection_r(Socket s, C_buffer b){
    	this.s = s;
    	this.buffer = b;
    }
    
    public void run() {	
		final int NODE = 0;
		final int PORT = 1;
	
		String[] request = new String[2];
		
		System.out.println("C:connection IN  dealing with request from socket "+ s);
		try {	
		    in = s.getInputStream();//Read data in 0 1
		    bin = new BufferedReader(new InputStreamReader(in));// convert 0 1 to readble text
		    
		    // Read the node's IP and port from the socket
		    request[NODE] = bin.readLine();
		    request[PORT] = bin.readLine();
		    
		    // Save the request in the shared buffer
		    buffer.saveRequest(request);
		    
		    s.close();
		    System.out.println("C:connection OUT    received and recorded request from "
		    		+ request[NODE] + ":" + request[PORT] + "  (socket closed)"); 
		    	
		} catch (IOException e){
			System.out.println("C_Connection_r IOException: " + e);
			System.exit(1);
		} 	
		buffer.show();
 	}
}
