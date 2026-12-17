class FoodOrder {
    private final int orderId;
    private final String customerName;
    private final String foodItem;
    FoodOrder(int orderId, String customerName, String foodItem) {
        if(!validateOrderId(orderId)){
            throw new IllegalArgumentException("Invalid Order ID!");
        }
        if(!validateCustomerName(customerName)){
            throw new IllegalArgumentException("Invalid Customer Name!");
        }
        if(!validateFoodItem(foodItem)){
            throw new IllegalArgumentException("Invalid Food Item!");
        }
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodItem = foodItem;
    }
    //validation
    private boolean validateOrderId(int orderId) {
        return orderId > 0;
    }
    private boolean validateCustomerName(String customerName) {
        return customerName != null && !customerName.isBlank();
    }
    private boolean validateFoodItem(String foodItem) {
        return foodItem != null && !foodItem.isBlank();
    }
    //getter methods
    public int getOrderId() {
        return orderId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public String getFoodItem() {
        return foodItem;
    }
    //display
    public void display() {
        System.out.println("----- Food Order -----");
        System.out.println("Order ID      : " + getOrderId());
        System.out.println("Customer Name : " + getCustomerName());
        System.out.println("Food Item     : " + getFoodItem());
    }
}

class RestaurantPreparation extends Thread {
    private final FoodOrder foodOrder;
    RestaurantPreparation(FoodOrder foodOrder) {
        super("[Restaurant-Thread]");
        if (foodOrder == null) {
            throw new IllegalArgumentException("Food Order cannot be null!");
        }
        this.foodOrder = foodOrder;
    }
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " - Order ID: " + foodOrder.getOrderId());
        System.out.println(Thread.currentThread().getName() + " - Preparing " + foodOrder.getFoodItem());
        try {
            System.out.println(Thread.currentThread().getName() + " - Food Preparation Started...");
            Thread.sleep(3000);
            System.out.println(Thread.currentThread().getName() + " - Food Preparation Completed!");
        }
        catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println(Thread.currentThread().getName() + "Food preparation interrupted.");
        }
    }
}

class DeliveryAssignment implements Runnable{
    private final FoodOrder foodOrder;
    DeliveryAssignment(FoodOrder foodOrder){
        if (foodOrder == null) {
            throw new IllegalArgumentException("Food Order cannot be null!");
        }
        this.foodOrder = foodOrder;
    }
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName() + " - Order ID: " + foodOrder.getOrderId());
        try{
            System.out.println(Thread.currentThread().getName() + " - Finding delivery partner...");
            Thread.sleep(2000);
            System.out.println(Thread.currentThread().getName() + " - Delivery partner assigned!");
        }
        catch(InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println(Thread.currentThread().getName() + "Delivery Partner Assignment interrupted.");
        }
    }
}

class FoodDeliveryApp{
    public static void main(String[] args){
        FoodOrder foodOrder = new FoodOrder(101,"Shrae","Chicken Burger");
        foodOrder.display();

        RestaurantPreparation restaurantThread = new RestaurantPreparation(foodOrder);
        restaurantThread.start();

        DeliveryAssignment deliveryAssignment  = new DeliveryAssignment(foodOrder);
        Thread deliveryThread = new Thread(deliveryAssignment,"[Delivery-Thread]");
        deliveryThread.start();

        try {
            restaurantThread.join();
            deliveryThread.join();
        }
        catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Order processing interrupted.");
        }
        System.out.println("Order Processing Completed!");
    }
}
