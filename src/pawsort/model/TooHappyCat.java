package pawsort.model;

public class TooHappyCat extends Cat{
	
	public TooHappyCat() {
		super(4, "Light");
	}
	
	@Override
	public String getImageFile() {
		return "toohappy.png";
	}
	
	@Override
	public String getSound() {
		return "Mjau mjau mjau!!!";
	}
	
	@Override
	public String getPersonality() {
		return "presrecan";
	}

}
