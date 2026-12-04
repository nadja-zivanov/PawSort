package pawsort.model;

public class GalaxyCat extends Cat{
	
	public GalaxyCat() {
		super(5, "Samsung");
	}
	
	@Override
	public String getImageFile() {
		return "galaxy.png";
	}
	
	@Override
	public String getSound() {
		return "Mjau";
	}
	
	@Override
	public String getPersonality() {
		return "misteriozna";
	}
	
	@Override 
	public boolean canStackOn(Cat top) {
		return true;
	}
	
	@Override
	public String describe() {
		return getName() + " je dzoker i moze na bilo koju macku " + getSound();
	}

}
