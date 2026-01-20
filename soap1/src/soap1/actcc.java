package soap1;

import jakarta.jws.WebService;
import jakarta.xml.ws.WebServiceRef;
@WebService(endpointInterface = "soap1.activity")
public class actcc implements activity {
	@Override
	public String welcome(String str)
	{
		return "qwerty!!!123";
	}

}
