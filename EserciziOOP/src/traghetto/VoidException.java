package traghetto;

public class VoidException extends Exception {
	public VoidException(){
		super();
	}
	public VoidException(String reason) {
		super(reason);
	}
}
