package ss13;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ss13_gioi2 {
    static Scanner sc = new Scanner(System.in);

    static void main() {
        OrderManager orderManager = new OrderManager();
        while (true) {
            System.out.println("**************** QUẢN LÝ ĐƠN HÀNG *******************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. In danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.println("*****************************************************");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    int id = inputInt("Nhập mã đơn hàng: ");
                    System.out.println("Nhập tên khách hàng");
                    String name = sc.nextLine();
                    orderManager.add(new Order(id, name));
                    break;
                case 2:
                    System.out.println("Nhập vị trí cần sửa: ");
                    int idx = Integer.parseInt(sc.nextLine());
                    int newId = inputInt("Mã đơn hàng mới: ");
                    System.out.println("Tên khách hàng mới: ");
                    String newName = sc.nextLine();
                    orderManager.update(idx, new Order(idx, newName));
                    break;
                case 3:
                    System.out.println("Nhập vị trí cần xóa: ");
                    int delid = Integer.parseInt(sc.nextLine());
                    orderManager.delete(delid);
                    break;
                case 4:
                    orderManager.display();
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không phù hợp");
            }
        }
    }
    private static int inputInt(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println("Mã đơn hàng không được để trống!");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.err.println("Mã đơn hàng phải là số nguyên!");
            }
        }
    }

    static class Order {
        private int id;
        private String name;

        public Order() {
        }

        public Order(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    interface Manager<T> {
        void add(T item);

        void update(int index, T item);

        void delete(int index);

        void display();
    }

    static class OrderManager implements Manager<Order> {
        List<Order> listOrder = new ArrayList<>();

        @Override
        public void add(Order item) {
            listOrder.add(item);
            System.out.println("Thêm đơn hàng thành công");
        }

        @Override
        public void update(int index, Order item) {
            if (listOrder.contains(item)) {
                listOrder.set(index, item);
            } else {
                System.out.println("Đơn hàng không tồn tại");
            }
        }

        @Override
        public void delete(int index) {
            if (index >= 0 && index < listOrder.size()) {
                listOrder.remove(index);
            } else {
                System.out.println("Vị trí không tồn tại");
            }
        }

        @Override
        public void display() {
            if (listOrder.isEmpty()) {
                System.out.println("Danh sách trống");
            } else {
                System.out.println("Danh sách đơn hàng");
                for (int i = 0; i < listOrder.size(); i++) {
                    System.out.println(listOrder.get(i).getName());
                }
            }
        }
    }
}
