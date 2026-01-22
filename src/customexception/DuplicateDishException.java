package customexception;

public class DuplicateDishException extends Exception{
	public DuplicateDishException(String message)
	{
		super(message);
	}
}
