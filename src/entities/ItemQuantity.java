package entities;

public class ItemQuantity {
    private String name;
    private int quantity;

    public ItemQuantity(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }
    
    public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getName() { return name; }
    public int getQuantity() { return quantity; }
}
