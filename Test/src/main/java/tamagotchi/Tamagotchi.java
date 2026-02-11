package tamagotchi;
import tamagotchi.Specie;


public class Tamagotchi {

    private final String name;
    private final Specie species;
    private double weight;
    private double height;
    private double energy;

    private static final double MAX_ENERGY = 10.0;
    private static final double MIN_ENERGY = 1.0;

    public Tamagotchi(String name, Specie species) {
        this.name = name;
        this.species = species;
        setParameters();
    }

    public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double getEnergy() {
		return energy;
	}

	public void setEnergy(double energy) {
		this.energy = energy;
	}

	public String getName() {
		return name;
	}

	public Specie getSpecies() {
		return species;
	}

	public static double getMaxEnergy() {
		return MAX_ENERGY;
	}

	public static double getMinEnergy() {
		return MIN_ENERGY;
	}

	public Tamagotchi(String name) {
        this.name = name;
        this.species = Specie.CANE;
        setParameters();
    }

    private void setParameters() {
        switch (this.species) {
            case CANE:
                this.height = 20;
                this.weight = 300;
                break;
            case GATTO:
                this.height = 10;
                this.weight = 100;
                break;
            case CANARINO:
                this.height = 3;
                this.weight = 10;
                break;
            case CONIGLIO:
                this.height = 10;
                this.weight = 100;
                break;
        }
        this.energy = 3;
    }

    public boolean mangia() {
        if (energy > MIN_ENERGY && energy < MAX_ENERGY) {
            this.weight += 150;
            this.setEnergy(this.getEnergy() + 1);
            this.setHeight(getHeight() +1 ); 
            return true;
        }
        return false;
    }

    public boolean dorme() {
        if (energy < MAX_ENERGY) {
            this.energy++;
            return true;
        }
        return false;
    }

    public boolean gioca() {
        if (energy > MIN_ENERGY) {
        	if (this.getWeight() > 100) {
	            this.weight -= 100;
	            this.energy--; // giocare consuma energia
	            return true;
        	}
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Tamagotchi{name='%s', species=%s, weight=%.1f, height=%.1f, energy=%.1f}",
                name, species, weight, height, energy);
    }
}


