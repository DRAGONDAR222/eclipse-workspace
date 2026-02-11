package contest;

import java.util.ArrayList;

public class Contest {
	
	ArrayList<Performer> artisti;
	
	public Contest() {
		this.artisti = new ArrayList<Performer>();
	}
	
	public void signUp(Performer p) {
		this.artisti.add(p);
	}
	
	public void registerVoteFor(Performer p) throws Exception {
	    if (!this.artisti.contains(p)) {
	        throw new Exception("l'artista non fa parte del contest");
	    }
	    p.voto += 1;
	}

	
	public Performer getWinner() throws Exception {
	    if (this.getArtisti().size() <= 0) {
	        throw new Exception("la lista è vuota");
	    }
	    Performer best = artisti.get(0);
	    for (Performer p : artisti) {
	        if (p.getVoto() > best.getVoto()) {
	            best = p;
	        }
	    }
	    return best;
	}


	public ArrayList<Performer> getArtisti() {
		return artisti;
	}

	public void setArtisti(ArrayList<Performer> artisti) {
		this.artisti = artisti;
	}
}
