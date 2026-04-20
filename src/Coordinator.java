import java.net.*;

public class Coordinator {
	
    public static void main (String args[]){
		int port = 7000;
		
		Coordinator c = new Coordinator ();
		
		try {    
		    InetAddress c_addr = InetAddress.getLocalHost();
		    String c_name = c_addr.getHostName();
		    System.out.println ("Coordinator address is "+c_addr);
		    System.out.println ("Coordinator host name is "+c_name+"\n\n");    
		} catch (Exception e) {
		    System.err.println(e);
		    System.err.println("Error in coordinator");
		}
				
		// Allow defining port at launch time
		if (args.length == 1) port = Integer.parseInt(args[0]);

	
		// Create shared buffer
		C_buffer buffer = new C_buffer();
		
		// Create receiver and mutex threads sharing the buffer
		C_receiver receiver = new C_receiver(buffer, port);
		C_mutex mutex = new C_mutex(buffer, port);
		
		// Start both threads
		receiver.start();
		mutex.start();
		
		System.out.println("Coordinator is running. Receiver on port " + port + ", Token return on port 7001");
    }
}
