package application;

import java.util.Locale;

import entities.Cashier;
import entities.Menu;
import entities.Storage;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Menu menu = new Menu();
		Storage storage = new Storage();
		Cashier cashier = new Cashier(storage);
		
		while(true) {
			int option = menu.earlyMsg();
			if(option == 1) {
				while(true) {
					option = menu.storageMsg();
					if(option == 1 && storage.getListStorege().size() == 0) {
						System.out.println("Empty list");
						continue;
					}
					else if(option == 1) {
						storage.ListItensStorage();
					}
					else if(option == 2) {
						storage.addItem();
					}
					else if(option == 3) {
						storage.removItem();
					}
					else if(option == 4) {
						break;
					}
					else {
						System.out.println("Invalid option");
						continue;
					}
				}
		}
			else if(option == 2) {
				while(true) {
					option = menu.cashierMsg();
					if(option == 1) {
						cashier.cashout();	
					}
					else if(option == 2) {
						break;
					}
					else {
						System.out.println("Invalid option");
					}
				}
			}
			else if(option == 3) {
				break;
			}
			
		}
		
		
		
	}

}
