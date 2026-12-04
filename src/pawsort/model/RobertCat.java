package pawsort.model;

public class RobertCat extends Cat{
	
	public RobertCat() {
		super(2, "Robert"); 
	}
	
	@Override
	public String getImageFile() {
		return "robert.png";
	}
	
	@Override
	public String getSound() {
		return "hm";
	}
	
	@Override
	public String getPersonality() {
		return "streber";
	}
	
	@Override
	public String describe() {
		return "Profesor " + getName() + " pazljivo ti objasnjava: " + getSound();
 	}

}
