package pawsort.model;

public class EmoCat extends Cat {
	
	public EmoCat() {
		super(3, "Emo");
	}
	
	@Override
	public String getImageFile() {
		return "emo.png";
	}
	
	@Override
	public String getSound() {
		return "...";
	}
	
	@Override
	public String getPersonality() {
		return "tmuran";
	}
	
	@Override
	public boolean tolerates(Cat other) {
		if (other.getId() == 4) {
	        return false;
	    }
	    return true;
	}
	
	@Override
    public String describe() {
        return getName() + " uzdise i ne govori nista " + getSound();
    }

}
