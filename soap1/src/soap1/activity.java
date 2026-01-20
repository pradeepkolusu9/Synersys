package soap1;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.xml.ws.WebServiceRef;
@WebService
public interface activity {
	@WebMethod
	String welcome(String s);
}

