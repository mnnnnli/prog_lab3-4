public class Device implements PowerConsumer {
    private final int id;
    private final DeviceType type;
    private final int powerConsumption;
    private boolean working;
    public Device(int id, DeviceType type, int powerConsumption) {
        if (type == null || powerConsumption <= 0) {
            throw new IllegalArgumentException("Некорректные параметры электропибора");
        }
        this.id = id;
        this.type = type;
        this.powerConsumption = powerConsumption;
        this.working = false;
    }

    public void turnOn(BatteryCompartment battery) {
        this.working = battery.consumeEnergy(powerConsumption);
    }

    public void turnOff() {
        this.working = false;
    }

    public boolean isWorking() {
        return working;
    }

    public DeviceType getType() {
        return type;
    }

    public int getId() {
        return id;
    }

    @Override
    public int getPowerConsumption() {
        return powerConsumption;
    }

    @Override
    public String toString() {
        return "Прибор: " + type + ", расход энергии: " + powerConsumption + ", работает: " + working;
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
        Device other = (Device) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}
