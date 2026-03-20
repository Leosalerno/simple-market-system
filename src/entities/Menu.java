package entities;

import java.util.Scanner;

public class Menu {
	Scanner sc = new Scanner(System.in);
	public int earlyMsg() {
		System.out.println("(Hub Inicial)");
		System.out.println("[1]Storage, [2]Cashier, [3]Leave");
		System.out.print("Choice: ");
		int op = sc.nextInt();
		sc.nextLine();
		return op;
	}
	
	public int storageMsg() {
		System.out.println("(storage)");
		System.out.println("[1]List, [2]Add, [3]Remove, [4]Return");
		System.out.print("Choice: ");
		int op = sc.nextInt();
		sc.nextLine();
		return op;
	}
	
	public int cashierMsg() {
		System.out.println("(cashier)");
		System.out.println("[1]Vender, [2]Voltar");
		System.out.print("Choice: ");
		int op = sc.nextInt();
		return op;
	}
	
}
