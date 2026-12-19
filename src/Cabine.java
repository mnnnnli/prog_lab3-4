public class Cabine {
    private final int number;
    private final Traveler[] residents = new Traveler[4];
    public Cabine(int number) {
        this.number = number;
    }
    public boolean hasFreePlace() {
        for (int i = 0; i < residents.length; i++) {
            if (residents[i] == null) {
                return true;
            }
        }
        return false;
    }

    public void addTraveler(Traveler traveler) throws CabineFullException{
        if (traveler == null) {
            throw new IllegalArgumentException("Несуществующий путешественник");
        }
        if (containsTraveler(traveler)) {
            return;
        }

        if (hasFreePlace() == false) {
            throw new CabineFullException(number);
        }

        for (int i = 0; i < residents.length; i++) {
            if (residents[i] == null) {
                residents[i] = traveler;
                break;
            }
        }
    }

    public boolean containsTraveler(Traveler traveler) {
        for (int i = 0; i < residents.length; i++) {
            if (residents[i] != null &&  residents[i].equals(traveler)) {
                return true;
            }
        }
        return false;
    }

    public int getNumber() {
        return number;
    }

    public Traveler[] getResidents() {
        return residents.clone();
    }

    public int getResidentsCount() {
        int count = 0;
        for (int i = 0; i < residents.length; i++) {
            if (residents[i] != null) {
                count ++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return "Каюта №" + number + ": занято " + getResidentsCount() + " места из " + residents.length;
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

        Cabine other = (Cabine) obj;
        return (other.number == this.number);
    }

    @Override
    public int hashCode() {
        return number;
    }
}
