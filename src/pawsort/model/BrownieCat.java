package pawsort.model;

public class BrownieCat extends Cat{
	
	public BrownieCat() { 
		super(0, "Brownie"); 
		}
	
	@Override
	public String getImageFile() { 
		return "brownie.png";
	}
	
	@Override
	public String getSound() {
		return "Mrnjau";
	}
	
	@Override
	public String getPersonality() {
		return "pospana";
	}


}