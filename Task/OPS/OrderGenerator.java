package week4.Task.OPS;

import java.util.ArrayList;

public class OrderGenerator {
	public void display() {
		Order r1 = new Order(1, "Devendra", 50000.0, "online");
		Order r2 = new Order(2, "Lalit", 150000.0, "offline");
		Order r3 = new Order(3, "Pratiksha", 250000.0, "online");
		var a = new ArrayList<Order>();
		a.add(r1);
		a.add(r2);
		a.add(r3);
		
		totalRevenue(a);
		System.out.println("Premium Orders: ");
		premiumOrder(a);
	}

	public static void totalRevenue(ArrayList<Order> a) {
		System.out.println("Total Revenue is : " + a.stream().mapToDouble(OrderGenerator::applyDiscount).sum());
	}

	public static void premiumOrder(ArrayList<Order> a) {
		a.stream().filter(x -> x.amount() > 5000).forEach(System.out::println);
	}

	static double applyDiscount(Order o) {
		return switch (o.type().toUpperCase()) {
		case "ONLINE" -> o.amount() * 0.90;
		case "OFFLINE" -> o.amount() * 0.95;
		default -> o.amount();

		};
	}

}
