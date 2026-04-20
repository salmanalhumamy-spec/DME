import java.net.*;

public class C_receiver extends Thread {
    
    private C_buffer 	 buffer; 
    private int 	 port;
    private ServerSocket s_socket; 
    private Socket	 socketFromNode; //to connect a specific Node
    private C_Connection_r connect;
    
    public C_receiver (C_buffer b, int p){
		buffer = b;
		port = p;
    }
    
    public void run () { //
	
    	// Create the server socket the coordinator will listen on
    	try {
    	    s_socket = new ServerSocket(port); // to open port 7000
    	    System.out.println("C:receiver    Coordinator is listening on port " + port);
    	} catch (java.io.IOException e) {
    	    System.out.println("C:receiver    Error creating server socket: " + e);
    	    return;
    	}

	while (true) {
	    try {
	    	// Wait for and accept a new connection from a node
	    	socketFromNode = s_socket.accept();
	    	
		System.out.println("C:receiver    Coordinator has received a request ...");
		
		// Create a separate thread to handle this request
		connect = new C_Connection_r(socketFromNode, buffer);
		connect.start();

	    } catch (java.io.IOException e) {
	    	System.out.println("Exception when creating a connection: " + e);
	    }
	}
    }
}
