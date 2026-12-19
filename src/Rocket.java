public class Rocket {
    private int distance = 0;
    private int speed = 0;
    private static int nextId = 1;
    private final int id = nextId++;
    private final Cabine[] cabines = new Cabine[12];
    private final FoodCompartment foodCompartment = new FoodCompartment();
    private final ChemicalCompartment chemicalCompartment = new ChemicalCompartment(new AirComposition(21.0, 0.04));
    private final BatteryCompartment batteryCompartment = new BatteryCompartment(150 + (int) (Math.random() * 301));
    private final Lounge lounge = new Lounge();
    private final Device[] devices = {
        new Device(1, DeviceType.MOTOR, 20),
        new Device(2, DeviceType.FAN, 5),
        new Device(3, DeviceType.FRIDGE, 10),
        new Device(4, DeviceType.HEATER, 10),
        new Device(5, DeviceType.LIGHT, 5)
    };

    public void move() {
        if (isDeviceWorking(DeviceType.MOTOR)) {
            speed += 1000;
        }
        distance += speed;
    }

    public Rocket() {
        for (int i = 0; i < cabines.length; i++) {
            cabines[i] = new Cabine(i+1);
        }
    }

    public boolean isDeviceWorking(DeviceType type) {
        for (int i = 0; i < devices.length; i++) {
            if (devices[i].getType() == type) {
                return devices[i].isWorking();
            }
        }
        return false;
    }

    public boolean addTraveler(Traveler traveler) {
        for (int i = 0; i < cabines.length; i++) {
            if (cabines[i].containsTraveler(traveler)) {
                return false;
            }
        }
        for (int i = 0; i < cabines.length; i++) {
            try {
                cabines[i].addTraveler(traveler);
                return true;
            } catch (CabineFullException e) {
                continue;
            }
        }
        return false;
    }

    public int getTravelersCount() {
        int count = 0;
        for (int i = 0; i < cabines.length; i++) {
            count += cabines[i].getResidentsCount();
        }
        return count;
    }

    public boolean hasEnoughEnergy() {
        int energy = 0;

        for (PowerConsumer device : devices) {
            energy += device.getPowerConsumption();
        }

        energy += chemicalCompartment.getPowerConsumption();

        return batteryCompartment.hasEnergy(energy);
    }

    public void turnOnDevices() {
        int airEnergy = chemicalCompartment.getPowerConsumption();

        for(int i = 0; i < devices.length; i++) {
            if (batteryCompartment.hasEnergy(devices[i].getPowerConsumption() + airEnergy)) {
                devices[i].turnOn(batteryCompartment);
            }
            else {
                devices[i].turnOff();
            }
        }
    }

    public boolean updateAir() {
        chemicalCompartment.polluteAir(getTravelersCount());
        if (batteryCompartment.consumeEnergy(chemicalCompartment.getPowerConsumption())){
            chemicalCompartment.purifyAir(isDeviceWorking(DeviceType.FAN));
        }
        return chemicalCompartment.isAirSafe();
    }

    public void updateFood() {
        foodCompartment.spoilFood(isDeviceWorking(DeviceType.FRIDGE));
    }

    public ChemicalCompartment getChemicalCompartment() {
        return chemicalCompartment;
    }

    public Lounge getLounge() {
        return lounge;
    }

    public FoodCompartment getFoodCompartment() {
        return foodCompartment;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        String result = "Состояние ракеты:\n"
                + "Количество путешественников: " + getTravelersCount() + "\n"
                + "Пройденное расстояние: " + distance + " км\n";
        Compartment[] compartments = {foodCompartment, chemicalCompartment, batteryCompartment};

        for (int i = 0; i < compartments.length; i++) {
            result += compartments[i].getStatus() + "\n";
        }

        result += "\nЭлектроприборы:\n";

        for (int i = 0; i < devices.length; i++) {
            result += devices[i].toString() + "\n";
        }
        return result;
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
        Rocket other = (Rocket) obj;
        return this.getId() == other.getId();
    }

    @Override
    public int hashCode() {
        return getId();
    }
}
