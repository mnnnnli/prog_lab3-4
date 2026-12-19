public class Lounge {
    private static int nextId = 1;
    private final int id = nextId++;
    private final String[] topics = {
            "Возможность возвращения на землю",
            "Причины возникновения невесомости",
            "Самое вкусное космическое блюдо",
            "Важность соблюдения режима питания",
            "Притяжение Луны",
            "Будем ли мы ходить по Луне вверх ногами?",
            "Устройство реактивного двигателя",
            "Существование лунныз коротышек",
            "Лунные города",
            "Возможность найти еду на Луне"
    };

    public String eat(Traveler traveler, FoodCompartment foodCompartment) {
        int mealId = foodCompartment.takePortion();
        if (mealId == -1) {
            return null;
        }
        int satiety = foodCompartment.getSatiety(mealId);
        traveler.eat(satiety);
        return foodCompartment.getMealName(mealId);
    }

    public void rest(Traveler traveler, boolean heaterWorking) {
        traveler.rest(heaterWorking);
    }

    public int getId() {
        return id;
    }

    public String discussion(Traveler[] travelers) {
        int membersNumber = 0;
        for (int i = 0; i < travelers.length; i++) {
            if (travelers[i] != null) {
                membersNumber += 1;
            }
        }
        if (membersNumber < 2) {
            return "Обсуждение не состоялось";
        }
        int teme = (int) (Math.random() * topics.length);
        String members = "";
        for (int i = 0; i < travelers.length; i++) {
            if (travelers[i] != null) {
                travelers[i].discuss();
                if (!members.isEmpty()) {
                    members += ", ";
                }

                members += travelers[i].getName() + " (№" + travelers[i].getId() + ")";
            }
        }
        return "Началось обсуждение на тему " + topics[teme] + ".\n" +
                "Количество участников: " + membersNumber + ".\n" +
                "Участники обсуждения:\n" +
                members + "\n" +
                "Обсуждение завершилось\n";
    }

    @Override
    public String toString() {
        return "Общий зал №" + id;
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
        Lounge other = (Lounge) obj;
        return this.getId() == other.getId();
    }

    @Override
    public int hashCode() {
        return getId();
    }
}
