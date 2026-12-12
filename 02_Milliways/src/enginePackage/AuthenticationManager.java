package enginePackage;

public class AuthenticationManager {
	private String login = "Ektora";
	private String passwd = "SotiraMas";
	
	public int authenticate(String submittedLogin, String submittedPasswd){
		if (submittedLogin.equals(login) && submittedPasswd.equals(passwd))
			return 1;
		return 0;
	}
}
