public class BatteryCompartment extends Compartment{
    private int batterySupply;
    public BatteryCompartment(int batterySupply) {
        if (batterySupply < 0 || batterySupply > 1000){
            throw new IllegalArgumentException("Некорректное значение запаса электроэнергии");
        }
        this.batterySupply = batterySupply;
    }

    public boolean hasEnergy(int amount) {
        return batterySupply >= amount;
    }

    public boolean consumeEnergy(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Расход электроэнергии не может быть отрицательным");
        }
        if (hasEnergy(amount)) {
            batterySupply -= amount;
            return true;
        }
        return false;
    }

    public int getBatterySupply() {
        return batterySupply;
    }

    @Override
    public String getStatus() {
        return "Аккамуляторный отсек: осталось " + batterySupply + " единиц энергии из 1000";
    }

    @Override
    public String toString() {
        return getStatus();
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
        BatteryCompartment other = (BatteryCompartment) obj;
        return this.getId() == other.getId();
    }

    @Override
    public int hashCode() {
        return getId();
    }

}
