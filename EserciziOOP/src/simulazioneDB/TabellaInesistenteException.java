package simulazioneDB;

public class TabellaInesistenteException extends Exception {
	public TabellaInesistenteException(){
		super();
	}
	public TabellaInesistenteException(String reason) {
		super(reason);
	}
}
