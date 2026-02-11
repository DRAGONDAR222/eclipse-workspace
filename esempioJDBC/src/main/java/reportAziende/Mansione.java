package reportAziende;

public class Mansione {

	Integer id;
	String nome;
	Double  stipendio_min;
	Double stipendio_max;
	public Mansione(Integer id, String nome, Double stipendio_min, Double stipendio_max) {
		super();
		this.id = id;
		this.nome = nome;
		this.stipendio_min = stipendio_min;
		this.stipendio_max = stipendio_max;
	}
	
    public Mansione( String nome, Double stipendio_min, Double stipendio_max) {
        this.nome = nome;
        this.stipendio_min = stipendio_min;
        this.stipendio_max = stipendio_max;
    }

	public Integer getId() {
		return id;
	}
	public String getNome() {
		return nome;
	}
	public Double getStipendio_min() {
		return stipendio_min;
	}
	public Double getStipendio_max() {
		return stipendio_max;
	}
	@Override
	public String toString() {
		return "Mansione [id=" + id + ", nome=" + nome + ", stipendio_min=" + stipendio_min + ", stipendio_max="
				+ stipendio_max + "]";
	}
}
