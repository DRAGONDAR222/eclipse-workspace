//package simulazioneDB;
//
//import java.io.*;
//import java.util.*;
//
//import carello.Prodotto;
//
//
//public class GestioneTabellaTODO {
//
//	private File file;
//	
//	public GestioneTabellaTODO(){
//		file = new File("tabella_studenti.txt");
//}
//
//private void aggiornaTabella(HashMap<String, Studente> tab) {
//	try {
//		FileOutputStream fout = new FileOutputStream(file);
//		ObjectOutputStream oos = new ObjectOutputStream(fout);
//		oos.writeObject(tab);
//		oos.close();
//	} catch (FileNotFoundException e) {				
//		e.printStackTrace();
//	} catch (IOException e) {
//		e.printStackTrace();
//	}
//}
//
//protected HashMap<String, Studente> leggiTabella() throws TabellaInesistenteException{
//	try {
//		FileInputStream fin = new FileInputStream(file);
//		ObjectInputStream ois = new ObjectInputStream(fin);
//		HashMap<String, Studente> tabella = (HashMap<String, Studente>) ois.readObject();
//		ois.close();
//		return tabella;
//	}
//	catch (Exception e) {
//		throw new TabellaInesistenteException();
//	}
//
//}
//
//public void inserisci(Studente studente)  throws MatricolaException, TabellaInesistenteException{
//	try {
//		HashMap<String, Studente> map = this.leggiTabella();
//		map.put(studente.getMatricola(), studente);
//		this.aggiornaTabella(map);
//	}
//	
//	catch(Exception e){
//		throw new MatricolaException();
//	}
//	
//}
//
//public ArrayList<Studente> visualizza() throws TabellaInesistenteException {
//	try {
//		return new ArrayList<Studente>(this.leggiTabella().values());
//	} catch (TabellaInesistenteException e) {
//		throw new TabellaInesistenteException();
//	}
//}
//
//public Studente cerca(String matricola) throws MatricolaException, TabellaInesistenteException{
//	if (!this.leggiTabella().containsKey(matricola)) {
//	    throw new MatricolaException("Studente non trovato");
//	} 
//	return this.leggiTabella().get(matricola);
//
//}
//
//public Studente rimuovi(String matricola) throws MatricolaException, TabellaInesistenteException{
//	if (!this.leggiTabella().containsKey(matricola)) {
//	    throw new MatricolaException("Studente non trovato");
//	}  
//		Studente s =this.leggiTabella().remove(matricola);
//		this.aggiornaTabella(this.leggiTabella());
//		return s;
//	
//}
//
//public void modifica(Studente studente) throws MatricolaException, TabellaInesistenteException {
//	if (!this.leggiTabella().containsValue(studente)) {
//	    throw new MatricolaException("Studente non trovato");
//	} 
//	Studente s = this.leggiTabella().get(studente.getMatricola());
//	s.setNome(studente.getNome());
//	s.setCorsoLaurea(studente.getCorsoLaurea());
//	s.setDataImmatricolazione(studente.getDataImmatricolazione());
//	this.aggiornaTabella(this.leggiTabella());
//}
//
//// metodo privato generico
//private ArrayList<Studente> ordina(Comparator<Studente> comparator) throws TabellaInesistenteException {
//	ArrayList<Studente> ordinati = new ArrayList<Studente>(this.leggiTabella().values());
//	Collections.sort(ordinati, comparator);
//    return ordinati;
//}
//
//// metodi pubblici che richiamano il privato
//public ArrayList<Studente> ordinaByNome(){
//	return ArrayList<Studente> ;
//}
//
//public ArrayList<Studente> ordinaByDate(){
//	//TODO
//	return null;
//}
//
//public Studente getStudenteGiovane() {
//	// TODO
//	return null;
//}
//
//public ArrayList<Studente> visualizzaByCorso(String corso){
//	// TODO
//		return null;
//	}
//}