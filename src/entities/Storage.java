package entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
	Scanner sc = new Scanner(System.in);
	List<ItemQuantity> listStorege = new ArrayList<>();
	
	
	
	
	
	
	public List<ItemQuantity> getListStorege() {
		return listStorege;
	}
	
	public void ListItensStorage() {
		System.out.println("(ListProducts)");
		for(ItemQuantity i: listStorege) {
			System.out.println(i.getQuantity() + " " + i.getName());
		}
		System.out.println("---------------");
	}
	
	public void addItem() {
		System.out.print("item: ");
		String item = sc.nextLine();
		System.out.print("quantity: ");
		int quantity = sc.nextInt();
		sc.nextLine();
		boolean found = false;
		for(ItemQuantity i: listStorege) {
			if(i.getName().equalsIgnoreCase(item)) {
				i.setQuantity(i.getQuantity() + quantity);
				found = true;
				break;
			}
		}
		if(!found) {
			listStorege.add(new ItemQuantity(item, quantity));
		}
	}
	
	public void removItem() {
		System.out.print("item: ");
		String item = sc.nextLine();
		System.out.print("quantity: ");
		int quantity = sc.nextInt();
		sc.nextLine();
		
		boolean found = false;
		
		for (int j = 0; j < listStorege.size(); j++) {
			ItemQuantity i = listStorege.get(j);

			if (i.getName().equalsIgnoreCase(item)) {

				if (i.getQuantity() >= quantity) {
					i.setQuantity(i.getQuantity() - quantity);

					if (i.getQuantity() == 0) {
						listStorege.remove(j);
					}
				} else {
					System.out.println("Insufficient quantity");
				}

				found = true;
				break;
			}
		}
		if(!found) {
			System.out.println("Item not found");
		}
	}
	
}
