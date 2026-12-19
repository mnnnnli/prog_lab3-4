public class Traveler {
    private final int id;
    private final String name;
    private int hunger;
    private int fatigue;

    public Traveler(int id, String name, int hunger, int fatigue) {
        if (hunger < 0 || hunger > 100 || fatigue < 0 || fatigue > 100) {
            throw new IllegalArgumentException("Некооректный уровень голода или усталости");
        }
        this.id = id;
        this.name = name;
        this.hunger = hunger;
        this.fatigue = fatigue;
    }

    public void eat(int satiety) {
        if (satiety < 0) {
            throw new IllegalArgumentException("Некорректная сытность блюда");
        }
        if (hunger <= satiety) {
            hunger = 0;
        }
        else {
            hunger -= satiety;
        }
    }

    public void rest(boolean heaterWorking) {
        int recovery;
        if (heaterWorking) {
            recovery = 40;
        }
        else {
            recovery = 20;
        }

        if (fatigue <= recovery) {
            fatigue = 0;
        }
        else {
            fatigue -= recovery;
        }
    }

    public void nextDay() {
        if (hunger >= 80) {
            hunger = 100;
        }
        else {
            hunger += 20;
        }
        if (fatigue >= 85) {
            fatigue = 100;
        }
        else {
            fatigue += 15;
        }
    }

    public void discuss() {
        if (fatigue >= 95) {
            fatigue = 100;
        }
        else {
            fatigue += 5;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getHunger() {
        return hunger;
    }

    public int getFatigue() {
        return fatigue;
    }

    @Override
    public String toString() {
        return name + ": голод - " + hunger + ", усталость - " + fatigue;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }

        Traveler other = (Traveler) obj;

        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}
