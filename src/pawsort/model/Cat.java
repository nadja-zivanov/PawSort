package pawsort.model;

public abstract class Cat implements Description {
	
	private String name = "Macka";
	private final int id;
	
	protected Cat(int id, String name) {
		this.id = id;
		setName(name);
	}
	
	public boolean setName(String name) {
	    if (name == null || name.isBlank()) {
	        System.out.println("Ime macke ne sme biti prazno");
	        return false;              
	    }
	    this.name = name.trim();
	    return true;                    
	}
	
	public String getName() { return name;}
	public int getId() { return id; }
	
	public boolean sameBreed(Cat other) {
		return other !=null && this.id == other.id;
	}
	
	public boolean canStackOn(Cat top) {
		return sameBreed(top);
	}
	
	public boolean tolerates(Cat other) {
		return true;
	}
	
	

}
