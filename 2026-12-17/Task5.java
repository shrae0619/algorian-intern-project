class FoodOrder {
    private int orderId;
    private String customerName;
    private String foodItem;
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
    private FoodOrder foodOrder;
    RestaurantPreparation(FoodOrder foodOrder) {
        this.foodOrder = foodOrder;
        setName("----- Restaurant-Thread -----");
    }
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        System.out.println("Order " + foodOrder.getOrderId());
        System.out.println("Preparing " + foodOrder.getFoodItem());
        try {
            System.out.println("Food Preparation Started...");
            Thread.sleep(3000);
            System.out.println("Food Preparation Completed.");
        }
        catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Food preparation interrupted.");
        }
    }
}

class DeliveryAssignment implements Runnable{
    private FoodOrder foodOrder;
    DeliveryAssignment(FoodOrder foodOrder){
        this.foodOrder = foodOrder;
    }
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName());
        System.out.println("Order " + foodOrder.getOrderId());
        try{
            System.out.println("Finding delivery partner...");
            Thread.sleep(2000);
            System.out.println("Delivery partner assigned!");
        }
        catch(InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Delivery Partner Assignment interrupted.");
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
        Thread deliveryThread = new Thread(deliveryAssignment);
        deliveryThread.setName("----- Delivery-Thread -----");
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
