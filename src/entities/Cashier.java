package entities;

import java.util.Scanner;

public class Cashier {
	Scanner sc = new Scanner(System.in);
	private Storage storage;

	public Cashier(Storage storage) {
		this.storage = storage;
	}

	public void cashout() {
		System.out.print("Item: ");
		String name = sc.nextLine();
		System.out.print("Quantity: ");
		int quantity = sc.nextInt();
		sc.nextLine();
		
		boolean found = false;
		for (int j = 0; j < storage.getListStorege().size(); j++) {
			ItemQuantity i = storage.getListStorege().get(j);

			if (i.getName().equalsIgnoreCase(name)) {

				if (i.getQuantity() >= quantity) {
					i.setQuantity(i.getQuantity() - quantity);

					if (i.getQuantity() == 0) {
						storage.getListStorege().remove(j);
					}

					System.out.println("Sale completed!");
				} 
				else {
					System.out.println("Insufficient stock");
					
				}
				
				found = true;
				break;
			}
		}
		if(!found) {
			System.out.println("Item not found");
			storage.ListItensStorage();
		}
		
	}
}
