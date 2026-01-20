package soap1;

import jakarta.xml.ws.Endpoint;

public class driver {
	public static void main(String[] args) {
		String url="http://localhost:8080/activity?wsd1";
		Endpoint.publish(url, new actcc());
		System.out.println("!!!!!!!!USED!!!!!!!!!!");
	}

}
