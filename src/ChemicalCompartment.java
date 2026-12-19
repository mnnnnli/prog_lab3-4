public class ChemicalCompartment extends Compartment implements PowerConsumer {
    private AirComposition air;
    private final int powerConsumption = 15;
    public ChemicalCompartment(AirComposition air){
        if (air == null) {
            throw new IllegalArgumentException("Состав воздуха не передан");
        }
        if (air.oxygenPercent() < 0 || air.carbonDioxidePercent() < 0 || air.carbonDioxidePercent() + air.oxygenPercent() > 100) {
            throw new IllegalArgumentException("Некорректный состав воздуха");
        }
        this.air = air;
    }

    @Override
    public int getPowerConsumption() {
        return powerConsumption;
    }

    public void polluteAir(int travelersCount) {
        if (travelersCount < 0) {
            throw new IllegalArgumentException("Некорректное количество путешественников");
        }
        double oxygen = air.oxygenPercent() - travelersCount * 0.05;
        double carbonDioxide = air.carbonDioxidePercent() + travelersCount * 0.025;
        if (oxygen < 0) {
            oxygen = 0;
        }
        if (carbonDioxide > 100 - oxygen) {
            carbonDioxide = 100 - oxygen;
        }
        air = new AirComposition(oxygen, carbonDioxide);
    }

    public void purifyAir(boolean fanWorking) {
        double oxygen = air.oxygenPercent();
        double carbonDioxide = air.carbonDioxidePercent();

        double oxygenIncrease;
        double carbonDioxideDecrease;

        if (fanWorking) {
            oxygenIncrease = 2;
            carbonDioxideDecrease = 1;
        }
        else {
            oxygenIncrease = 1;
            carbonDioxideDecrease = 0.5;
        }

        if (oxygen >= 21 - oxygenIncrease) {
            oxygen = 21;
        }
        else {
            oxygen += oxygenIncrease;
        }
        if (carbonDioxide <= carbonDioxideDecrease) {
            carbonDioxide = 0;
        }
        else {
            carbonDioxide -= carbonDioxideDecrease;
        }

        if (oxygen > 100 - carbonDioxide) {
            oxygen = 100 - carbonDioxide;
        }

        air = new AirComposition(oxygen, carbonDioxide);
    }

    public boolean isAirSafe() {
        double oxygen = air.oxygenPercent();
        double carbonDioxide = air.carbonDioxidePercent();
        return oxygen >= 18 && carbonDioxide <= 3;
    }

    public AirComposition getAir() {
        return air;
    }

    @Override
    public String getStatus() {
        return String.format("Химический отсек: кислород - %.2f%%, углекислый газ - %.2f%%", air.oxygenPercent(), air.carbonDioxidePercent());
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
        ChemicalCompartment other = (ChemicalCompartment) obj;
        return this.getId() == other.getId();
    }

    @Override
    public int hashCode() {
        return getId();
    }
}
