public class Main {

   void task2() {
   }
    void main() {
       System.out.println("Task 1");

       Product product1 = new Product(1, "Milk", 100, "Milk products");
       System.out.println(product1);

       Product product2 = new Product(2, "Sugar", 60, "Grocery");
       System.out.println(product2);

       Product product3 = new Product(1,"Milk", 100, "Milk products");
       System.out.println(product3);

       Product product4 = new Product(3,"Cheese", 234, "Milk products");
       System.out.println(product4);

       System.out.println("Сравнение продуктов 1 и 2: " + product1.equals(product2));
       System.out.println("Сравнение продуктов 1 и 3: " + product1.equals(product3));
       System.out.println("Сравнение продуктов 3 и 4: " + product3.equals(product4));
       System.out.println("Сравнение продуктов 3 и 1: " + product3.equals(product1));

       System.out.println("\nTask 2");

       Product[] basket1 = {product1, product2};
       Order order1 = new Order("Egor", basket1);
       System.out.println(order1);

       Product[] basket2 = {};
       Order order2 = new Order("Svetlana", basket2);
       System.out.println(order2);

       Product[] basket3 = {product1,product2};
       Order order3 = new Order("Egor", basket3);
       System.out.println(order3);

       Product[] basket4 = {};
       Order order4 = new Order("Svetlana", basket4);
       System.out.println(order4);

       System.out.println("Сравнение заказов 1 и 2: " + order1.equals(order2));
       System.out.println("Сравнение заказов 1 и 3: " + order1.equals(order3));
       System.out.println("Сравнение заказов 2 и 4: " + order2.equals(order4));
       System.out.println("Сравнение заказов 3 и 4: " + order3.equals(order4));
    }
}
