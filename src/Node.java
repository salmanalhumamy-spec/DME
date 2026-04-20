import java.net.*;
import java.io.*;
import java.util.*;

public class Node {

    private Random ra;
    private Socket	s;
    private PrintWriter pout = null;
    private ServerSocket n_ss;
    private Socket	n_token;
    String	c_host = "127.0.0.1";
    int 	c_request_port = 7000;
    int 	c_return_port = 7001;
    String	n_host = "127.0.0.1";
    String 	n_host_name;
    int     n_port;
    
    public Node(String nam, int por, int sec){	
		ra = new Random();
		n_host_name = nam;
		n_port = por;
	
    	System.out.println("Node " +n_host_name+ ":" +n_port+ " of DME is active ....");

    	while(true){
    	
    		// Sleep a random time before requesting the token
    		try {
    			int sleepTime = ra.nextInt(sec) + sec;
    			System.out.println("Node " +n_host_name+":"+n_port+ " sleeping for " + sleepTime + "ms before requesting token...");
    			Thread.sleep(sleepTime);
    		} catch (InterruptedException e) {
    			System.out.println("Sleep interrupted: " + e);
    		}
    		
    		try {

    		    // **** Send token request to the coordinator
    		    // Send this node's IP and port number
    		    System.out.println("Node " +n_host_name+":"+n_port+ " sending token request to coordinator...");
    		    s = new Socket(c_host, c_request_port);
    		    pout = new PrintWriter(s.getOutputStream(), true);
    		    pout.println(n_host_name); // send IP/hostname
    		    pout.println(n_port);      // send port
    		    s.close();
    		    System.out.println("Node " +n_host_name+":"+n_port+ " request sent. Now waiting for token...");

    		    // **** Wait for the token
    		    // Open a server socket on our port to receive the token from coordinator
    		    n_ss = new ServerSocket(n_port);
    		    n_token = n_ss.accept(); // BLOCKING - waits until coordinator connects
    		    n_token.close();
    		    n_ss.close();
    		    System.out.println("Node " +n_host_name+":"+n_port+ " >>> RECEIVED TOKEN - Entering critical section <<<");

    		    // **** Critical section - sleep to simulate work
    		    int criticalTime = (ra.nextInt(3) + 3) * 1000; // 3-5 seconds
    		    System.out.println("Node " +n_host_name+":"+n_port+ " executing critical section for " + criticalTime/1000 + " seconds...");
    		    Thread.sleep(criticalTime);
    		    System.out.println("Node " +n_host_name+":"+n_port+ " >>> FINISHED critical section <<<");

    		    // **** Return the token to the coordinator
    		    try {
    		    	Socket returnSocket = new Socket(c_host, c_return_port);
    		    	returnSocket.close();
    		    	System.out.println("Node " +n_host_name+":"+n_port+ " token returned to coordinator.");
    		    } catch (IOException e) {
    		    	System.out.println("Error returning token: " + e);
    		    }

    		} catch (IOException e) {
    		    System.out.println("Node IO Exception: " + e);
    		    System.exit(1);	
    		} catch (InterruptedException e) {
    		    System.out.println("Node interrupted: " + e);
    		}
    	}
    }
    
    public static void main (String args[]){
		String n_host_name = ""; 
		int n_port;
		
		if ((args.length < 1) || (args.length > 2)){
		    System.out.print("Usage: Node [port number] [millisecs]");
		    System.exit(1);
		}
		
		try{ 
		    InetAddress n_inet_address =  InetAddress.getLocalHost();
		    n_host_name = n_inet_address.getHostName();
		    System.out.println ("node hostname is " +n_host_name+":"+n_inet_address);
    	} catch (UnknownHostException e){
		    System.out.println(e);
		    System.exit(1);
    	} 
		
		n_port = Integer.parseInt(args[0]);
		System.out.println ("node port is "+n_port);
	    Node n = new Node(n_host_name, n_port, Integer.parseInt(args[1]));
    }
}
