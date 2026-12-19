public class Main {
    public static void main(String[] args) {
        try {
            int travelersCount = 24 + (int) (Math.random() * 25);
            Traveler[] travelers = new Traveler[travelersCount];
            String[] names = {"Незнайка", "Знайка", "Пончик", "Винтик", "Шпунтик", "Пилюлькин", "Тюбик", "Гусля", "Торопыжка", "Ворчун", "Молчун", "Сиропчик", "Пулька", "Гунька", "Фуксия", "Селедочка"};
            for (int i = 0; i < travelersCount; i++) {
                int nameIndex = (int) (Math.random() * names.length);
                travelers[i] = new Traveler(i + 1, names[nameIndex], (int) (Math.random() * 50), (int) (Math.random() * 50));
            }
            Rocket rocket = new Rocket();
            Simulation simulation = new Simulation(rocket, travelers);
            simulation.start();
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
