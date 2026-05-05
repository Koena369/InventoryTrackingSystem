public class Main {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();

        manager.addItem("Laptop", 10);
        manager.addItem("Router", 5);

        manager.listItems();

        manager.updateItem(3, 20); // Update Laptop quantity
        manager.deleteItem(4);     // Delete Router

        manager.listItems();
    }
}
