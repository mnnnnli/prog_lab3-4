public class Simulation {
    private final Rocket rocket;
    private final Traveler[] travelers;
    private String endReason;
    public Simulation(Rocket rocket, Traveler[] travelers) {
        if (rocket == null || travelers == null || travelers.length < 1 || travelers.length > 48) {
            throw new IllegalArgumentException("Переданы некорректные данные");
        }
        this.rocket = rocket;
        this.travelers = travelers;
    }

    public void settleTravelers() {
        for (int i = 0; i < travelers.length; i++) {
              if (travelers[i] != null) {
                  if (!rocket.addTraveler(travelers[i])) {
                      throw new IllegalArgumentException("Не удалось заселить путешественника");
                  }
              }
              else {
                  throw new IllegalArgumentException("Передано некорректное значение");
              }
        }
    }

    public boolean simulationDay()  {
        if (!rocket.getFoodCompartment().hasFood()) {
            endReason = "В ракете закончилась еда";
            return false;
        }
        if (!rocket.getChemicalCompartment().isAirSafe()) {
            endReason = "Воздух не пригоден для дыхания";
            return false;
        }
        if (!rocket.hasEnoughEnergy()) {
            System.out.println("Внимание! Недостаточно энергии для полноценной работы оборудования.");
        }
        rocket.turnOnDevices();
        rocket.move();
        rocket.updateFood();
        int hungryTravelers = 0;
        for (int i = 0; i < travelers.length; i++) {
            if (travelers[i] != null) {
                travelers[i].nextDay();
                if (travelers[i].getHunger() >= 70) {
                    hungryTravelers += 1;
                }
            }
        }
        if (hungryTravelers > rocket.getFoodCompartment().getFoodSupply()) {
            endReason = "Недостаточно еды для всех путешественников";
            return false;
        }

        if (!rocket.updateAir()) {
            endReason = "Воздух в ракете не пригоден для дыхания";
            return false;
        }

        Traveler[] participants = new Traveler[travelers.length];
        for (int i = 0; i < travelers.length; i++) {
            if (travelers[i] != null) {
                if (travelers[i].getHunger() < 70 && travelers[i].getFatigue() < 70) {
                    participants[i] = travelers[i];
                }
                if (travelers[i].getHunger() >= 70) {
                    int hungerBeforeEat = travelers[i].getHunger();
                    String result = rocket.getLounge().eat(travelers[i], rocket.getFoodCompartment());
                    System.out.println(travelers[i].getName()
                            + " (№" + travelers[i].getId() + ")"
                            + " съел(а): " + result
                            + ". Голод: " + hungerBeforeEat
                            + " → " + travelers[i].getHunger());
                }
                if (travelers[i].getFatigue() >= 70) {
                    int fatigueBeforeRest = travelers[i].getFatigue();
                    rocket.getLounge().rest(travelers[i], rocket.isDeviceWorking(DeviceType.HEATER));
                    System.out.println(travelers[i].getName()
                            + " (№" + travelers[i].getId() + ")"
                            + " отдохнул(а). Усталость: " + fatigueBeforeRest
                            + " → " + travelers[i].getFatigue());
                }
            }
        }
        System.out.println("\nОБСУЖДЕНИЕ");
        if (rocket.isDeviceWorking(DeviceType.LIGHT)) {
            System.out.println(rocket.getLounge().discussion(participants));
        }
        else {
            System.out.println("В салоне темно. Обсуждение не проводится.");
        }
        if (!rocket.getFoodCompartment().hasFood()) {
            endReason = "В ракете закончилась еда";
            return false;
        }
        return true;
    }

    public void start() {
        int day = 1;
        settleTravelers();
        boolean continues = true;
        while (continues) {
            System.out.println("\nДЕНЬ " + day);
            continues = simulationDay();
            System.out.println("\nСОСТОЯНИЕ РАКЕТЫ\n");
            System.out.println(rocket.toString());
            if (continues) {
                System.out.println("Закончился " + day + " день путешествия.");
            } else {
                System.out.println("Путешествие прервано на " + day + "-м дне.");
            }
            day += 1;
        }
        System.out.println("Путешествие завершено.");
        System.out.println("Причина: " + endReason);
    }
}
