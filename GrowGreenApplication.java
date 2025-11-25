import java.util.ArrayList; import java.util.HashMap; import
java.util.List; import java.util.Map;

/** * GrowGreenApplication.java * Combined file containing the Plant,
Gardener, GrowGreenService, and GrowGreenApp classes. * This version
focuses on core structure and feature simulation, removing AI-specific
methods. */

// ——————————————————————————– // 1. Plant Model Class (Represents a
single plant entry/variety) // ——————————————————————————–

class Plant { private int plantId; private String name; private String
variety; private String plantingWindow; // e.g., “Mar-Apr” private
String careTips;

    // Disease status moved to a simple boolean, without complex AI diagnosis logic

    public Plant(int plantId, String name, String variety, String plantingWindow, String careTips) {
        this.plantId = plantId;
        this.name = name;
        this.variety = variety;
        this.plantingWindow = plantingWindow;
        this.careTips = careTips;
    }

    // Getters
    public int getPlantId() { return plantId; }
    public String getName() { return name; }
    public String getVariety() { return variety; }
    public String getPlantingWindow() { return plantingWindow; }
    public String getCareTips() { return careTips; }

    @Override
    public String toString() {
        return "Plant ID: " + plantId + ", Name: " + name + ", Variety: " + variety;
    }

}

// ——————————————————————————– // 2. Gardener Model Class (Represents a
user) // ——————————————————————————–

class Gardener { private int userId; private String username; private
String location; private List userGarden; private List reminders;

    public Gardener(int userId, String username, String location) {
        this.userId = userId;
        this.username = username;
        this.location = location;
        this.userGarden = new ArrayList<>();
        this.reminders = new ArrayList<>();
    }

    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getLocation() { return location; }
    public List<Plant> getUserGarden() { return userGarden; }
    public List<String> getReminders() { return reminders; }

    public void addPlant(Plant plant) {
        this.userGarden.add(plant);
    }

    public void addReminder(String reminder) {
        this.reminders.add(reminder);
    }

}

// ——————————————————————————– // 3. GrowGreenService Class //
——————————————————————————–

class GrowGreenService {

    private Map<Integer, Plant> plantLibrary = new HashMap<>();
    private Map<Integer, Gardener> registeredUsers = new HashMap<>();
    private int nextPlantId = 1;
    private int nextUserId = 1;

    public GrowGreenService() {
        plantLibrary.put(nextPlantId++, new Plant(1, "Tomato", "Beefsteak", "May-Jun", "Water consistently. Fertilize every two weeks."));
        plantLibrary.put(nextPlantId++, new Plant(2, "Basil", "Genovese", "Apr-May", "Loves sun. Pinch back tops for bushy growth."));
        plantLibrary.put(nextPlantId++, new Plant(3, "Carrot", "Nantes", "Mar-Apr", "Loose, deep soil. Thin seedlings properly."));
    }

    public Gardener registerUser(String username, String location) {
        Gardener newGardener = new Gardener(nextUserId, username, location);
        registeredUsers.put(nextUserId++, newGardener);
        System.out.println("User " + username + " registered for location: " + location);
        return newGardener;
    }

    public String getPlantingCalendar(Gardener gardener) {
        String calendar = "--- Custom Planting Calendar for " + gardener.getLocation() + " ---

“; calendar +=”Tailored to your climate conditions and local frost
dates: “; for (Plant plant : plantLibrary.values()) { calendar +=”* ” +
plant.getName() + “: Plant during” + plant.getPlantingWindow() + “.”;
gardener.addReminder(“Reminder: It’s time to water and fertilise the” +
plant.getName() + ” this week.”); } return calendar; }

    public Plant getPlantGuide(int plantId) {
        return plantLibrary.get(plantId);
    }

    public void addToGarden(Gardener gardener, int plantId) {
        Plant plant = plantLibrary.get(plantId);
        if (plant != null) {
            gardener.addPlant(plant);
            System.out.println(gardener.getUsername() + " added " + plant.getName() + " to their garden layout.");
        }
    }

}

// ——————————————————————————– // 4. GrowGreenApplication (Main) //
——————————————————————————–

public class GrowGreenApplication { public static void main(String[]
args) { System.out.println(“🌱 Welcome to Grow Green: Digital Gardening
Made Simple 🌱”);

        GrowGreenService service = new GrowGreenService();

        System.out.println("

— User Registration —“); Gardener jane = service.registerUser(”Jane”,
“Manchester”); Gardener tom = service.registerUser(“Tom”, “London”);

        System.out.println("

— Garden Planning & Layout —“); service.addToGarden(jane, 1);
service.addToGarden(jane, 3);

        System.out.println("

— Planting Calendar & Smart Reminders —“); String calendar =
service.getPlantingCalendar(jane); System.out.println(calendar);
System.out.println(”Jane’s Smart Reminders: ” +
jane.getReminders().size()); System.out.println(“Jane’s Current
Garden:” + jane.getUserGarden().get(0).getName() + “,” +
jane.getUserGarden().get(1).getName());

        System.out.println("

— Expert Guidance Library —“); Plant basilGuide =
service.getPlantGuide(2); System.out.println(”Guide for ” +
basilGuide.getName() + “:” + basilGuide.getCareTips());

        System.out.println("

— Community Feature Simulation —“);
System.out.println(jane.getUsername() +” shared a photo of her garden
progress!“); System.out.println(tom.getUsername() +” posted a question
asking for tips on soil preparation.”); System.out.println(“Thousands of
users report increased confidence and joy!”); } }
