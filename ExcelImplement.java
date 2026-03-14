import java.util.ArrayList;
import java.util.List;

public class ExcelImplement {
    // Global list of objects
    public static List<Object> globalObjectList = new ArrayList<>();

    public static void main(String[] args) {
        // Example: populate the global list
        List<Object> returnedList = getObjectsFromExcel();
        globalObjectList.addAll(returnedList);

        // Use the global list easily
        for (Object obj : globalObjectList) {
            System.out.println(obj);
        }
        globalObjectList.stream().forEach(System.out::println);
    }

    // Method that returns a list of objects (simulating Excel data)
    public static List<Object> getObjectsFromExcel() {
        List<Object> objects = new ArrayList<>();
        // Simulate reading from Excel
        objects.add("Data Item 1");
        objects.add("Data Item 2");
        objects.add(123);
        objects.add(45.67);
        return objects;
    }
}