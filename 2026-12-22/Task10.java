import java.util.ArrayList;
import java.util.HashSet;

class Item {
    private int itemId;
    private String itemName;
    private String itemBrand;
    private double itemPrice;

    Item(int itemId, String itemName, String itemBrand, double itemPrice) {
        if (itemId <= 0 || itemName == null || itemName.isBlank() || itemBrand == null || itemBrand.isBlank() || itemPrice <= 0 || !Double.isFinite(itemPrice)) {
            throw new IllegalArgumentException("Invalid item details!");
        }
        this.itemId = itemId;
        this.itemName = itemName;
        this.itemBrand = itemBrand;
        this.itemPrice = itemPrice;
    }
    //getter methods
    int getItemId() {
        return itemId;
    }
    String getItemName() {
        return itemName;
    }
    String getItemBrand() {
        return itemBrand;
    }
    double getItemPrice() {
        return itemPrice;
    }
}

class LostItem extends Item {
    private String ownerName;
    private String ownerContact;
    private String lostLocation;
    LostItem(int itemId, String itemName, String itemBrand, double itemPrice, String ownerName, String ownerContact, String lostLocation) {
        super(itemId, itemName, itemBrand, itemPrice);
        if (ownerName == null || ownerName.isBlank() || ownerContact == null || ownerContact.isBlank() || lostLocation == null || lostLocation.isBlank()) {
            throw new IllegalArgumentException("Invalid lost item details!");
        }
        this.ownerName = ownerName;
        this.ownerContact = ownerContact;
        this.lostLocation = lostLocation;
    }
    //getter methods
    String getOwnerName() {
        return ownerName;
    }
    String getOwnerContact() {
        return ownerContact;
    }
    String getLostLocation() {
        return lostLocation;
    }
}

class FoundItem extends Item {
    private String finderName;
    private String finderContact;
    private String foundLocation;
    FoundItem(int itemId, String itemName, String itemBrand, double itemPrice, String finderName, String finderContact, String foundLocation) {
        super(itemId, itemName, itemBrand, itemPrice);
        if (finderName == null || finderName.isBlank() || finderContact == null || finderContact.isBlank() || foundLocation == null || foundLocation.isBlank()) {
            throw new IllegalArgumentException("Invalid found item details!");
        }
        this.finderName = finderName;
        this.finderContact = finderContact;
        this.foundLocation = foundLocation;
    }
    //getter methods
    String getFinderName() {
        return finderName;
    }
    String getFinderContact() {
        return finderContact;
    }
    String getFoundLocation() {
        return foundLocation;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FoundItem)) {
            return false;
        }
        FoundItem other = (FoundItem) obj;
        return this.getItemId() == other.getItemId();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(getItemId());
    }
}
class CampusLostFoundSystem {

    private final ArrayList<LostItem> lostItems = new ArrayList<>();
    private final HashSet<FoundItem> foundItems = new HashSet<>();

    private LostItem lostItem1;
    private LostItem lostItem2;

    private FoundItem foundItem1;
    private FoundItem foundItem2;

    CampusLostFoundSystem(LostItem lostItem1, LostItem lostItem2, FoundItem foundItem1, FoundItem foundItem2) {
        this.lostItem1 = lostItem1;
        this.lostItem2 = lostItem2;
        this.foundItem1 = foundItem1;
        this.foundItem2 = foundItem2;
    }

    synchronized void addLostItem(LostItem lostItem) {
        if (lostItem != null) {
            lostItems.add(lostItem);
            System.out.println("Lost item report added successfully!");
        } else {
            System.out.println("Invalid lost item report!");
        }
    }

    synchronized void addFoundItem(FoundItem foundItem) {
        if (foundItem != null) {
            if (foundItems.add(foundItem)) {
                System.out.println("Found item report added successfully!");
            } else {
                System.out.println("Duplicate found item report! Item ID "
                        + foundItem.getItemId() + " already exists.");
            }
        } else {
            System.out.println("Invalid found item report!");
        }
    }

    synchronized void addLostItems() {
        addLostItem(lostItem1);
        addLostItem(lostItem2);
    }

    synchronized void addFoundItems() {
        addFoundItem(foundItem1);
        addFoundItem(foundItem2);
    }

    void displayReports() {

        //LOST ITEMS COLLECTION
        System.out.println("===== LOST ITEMS =====");
        if (lostItems.isEmpty()) {
            System.out.println("No lost item reports available.");
        }

        for (LostItem lost : lostItems) {
            System.out.println("Owner Name         : " + lost.getOwnerName());
            System.out.println("Owner Contact      : " + lost.getOwnerContact());
            System.out.println("Lost Item ID       : " + lost.getItemId());
            System.out.println("Lost Item Name     : " + lost.getItemName());
            System.out.println("Lost Item Brand    : " + lost.getItemBrand());
            System.out.println("Lost Item Price    : " + lost.getItemPrice());
            System.out.println("Item Lost Location : " + lost.getLostLocation());
            System.out.println();
        }

        //FOUND ITEMS COLLECTION
        System.out.println("===== FOUND ITEMS =====");
        if (foundItems.isEmpty()) {
            System.out.println("No found item reports available.");
        }
        for (FoundItem found : foundItems) {
            System.out.println("Finder Name         : " + found.getFinderName());
            System.out.println("Finder Contact      : " + found.getFinderContact());
            System.out.println("Found Item ID       : " + found.getItemId());
            System.out.println("Found Item Name     : " + found.getItemName());
            System.out.println("Found Item Brand    : " + found.getItemBrand());
            System.out.println("Found Item Price    : " + found.getItemPrice());
            System.out.println("Item Found Location : " + found.getFoundLocation());
            System.out.println();
        }
    }
}

class Task10 {
    public static void main(String[] args) {

        LostItem lostItem1 = new LostItem(101, "College ID Card", "Samsung", 500, "Arjun", "1234567890", "Library");
        LostItem lostItem2 = new LostItem(102, "Laptop Charger", "HP", 1500, "Priya", "0987654321", "Lab 3");

        FoundItem foundItem1 = new FoundItem(301, "Smartwatch", "Apple", 8000, "Shiva", "6789054321", "Cafeteria");
        FoundItem foundItem2 = new FoundItem(302, "Water bottle", "Tupperware", 200, "Thirumalai", "5432167890", "Auditorium");

        CampusLostFoundSystem campusLostFoundSystem = new CampusLostFoundSystem(lostItem1, lostItem2, foundItem1, foundItem2);

        Thread lostItemThread = new Thread(campusLostFoundSystem::addLostItems);
        Thread foundItemThread = new Thread(campusLostFoundSystem::addFoundItems);

        lostItemThread.start();
        foundItemThread.start();

        try {
            lostItemThread.join();
            foundItemThread.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Exception : " + exception);
        }

        campusLostFoundSystem.displayReports();
    }
}
