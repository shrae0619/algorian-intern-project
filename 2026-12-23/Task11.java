class ThreadMethodReferenceDemo {
    private int orderId;
    private String customerName;
    private String foodItem;
    private String restaurantName;
    private String deliveryStatus;
    ThreadMethodReferenceDemo(int orderId, String customerName, String foodItem, String restaurantName, String deliveryStatus) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodItem = foodItem;
        this.restaurantName = restaurantName;
        this.deliveryStatus = deliveryStatus;
    }
    void sendOrderNotification() {
        System.out.println(Thread.currentThread().getName() + " : Sending order confirmation to " + customerName);
        System.out.println("Order ID  : " + orderId);
        System.out.println("Food Item : " + foodItem);
        System.out.println("Your order has been confirmed!");
    }
    void notifyRestaurant() {
        System.out.println(Thread.currentThread().getName() + " : Notifying restaurant");
        System.out.println("Restaurant : " + restaurantName);
        System.out.println("Please prepare " + foodItem + " for Order ID " + orderId);
    }
    void updateDeliveryStatus() {
        System.out.println(Thread.currentThread().getName() + " : Updating delivery status");
        System.out.println("Customer        : " + customerName);
        System.out.println("Order ID        : " + orderId);
        System.out.println("Delivery Status : " + deliveryStatus);
    }
    public static void main(String[] args) {
        ThreadMethodReferenceDemo foodOrder = new ThreadMethodReferenceDemo(101, "Shrae", "Pizza", "Pizza Palace", "Out for Delivery");

        Thread orderNotificationThread = new Thread(foodOrder::sendOrderNotification, "OrderNotificationThread");

        Thread restaurantNotificationThread = new Thread(foodOrder::notifyRestaurant, "RestaurantNotificationThread");

        Thread deliveryStatusThread = new Thread(foodOrder::updateDeliveryStatus, "DeliveryStatusThread");

        System.out.println("Customer placed the order!");

        orderNotificationThread.start();
        restaurantNotificationThread.start();
        deliveryStatusThread.start();

        System.out.println("Main thread completed order processing!");
    }
}
