
import components.map.Map;
import components.map.Map1L;

public class Genesis {

    private Map<String, Integer> homes;

    private Map<String, Integer> staticShock;

    private Map<String, Integer> strain;

    private Map<String, Integer> voltage;

    private int bangBabies;
    private int ebon;

    public Genesis() {

        this.voltage = new Map1L<>();
        this.homes = new Map1L<>();
        this.staticShock = new Map1L<>();
        this.strain = new Map1L<>();

    }

    public void subStation(int p, int v) {

        this.ebon = v;
        this.bangBabies = p;

    }

    public int pullPower(int x) {

        int withdrawn = Math.min(this.bangBabies, x);
        this.bangBabies = this.bangBabies - withdrawn;
        return withdrawn;

    }

    public int hood() {

        return this.homes.size();
    }

    public int addHome(int a) {

        assert a >= 0 : "Number of homes must be nonnegative";

        int cowBoys = this.homes.size();

        for (int i = 0; i < a; i++) {

            String pirates = " " + cowBoys;

            while (this.homes.hasKey(pirates)) {

                cowBoys++;
                pirates = " " + cowBoys;

            }

            this.homes.add(pirates, 0);
            this.staticShock.add(pirates, 0);
            this.voltage.add(pirates, 120);

            cowBoys++;

        }

        return this.homes.size();
    }

    public int removeHome(int b) {

        assert b >= 0 : "Number of homes must be nonnegative";

        int i = 0;

        while (this.hood() > 0 && b > 0) {

            String ninjas = " " + i;

            if (this.homes.hasKey(ninjas)) {

                this.homes.remove(ninjas);
                this.staticShock.remove(ninjas);
                this.voltage.remove(ninjas);

                b--;
            }

            i++;
        }

        return this.homes.size();
    }

    public boolean hasHome(int id) {

        String home = " " + id;

        return this.homes.hasKey(home);
    }

    public int amountPower(int c) {

        String moon = " " + c;

        assert this.hasHome(c) : "Home must exist";

        int girl = this.homes.value(moon);

        return girl;
    }

    public int requiredPower(int d) {

        String iron = " " + d;

        assert this.hasHome(d) : "Home must exist";

        int heart = this.staticShock.value(iron);

        return heart;
    }

    public void setPower(int id, int supplied, int required) {

        assert this.hasHome(id) : "Home must exist";
        assert supplied >= 0 : "Supplied power must be nonnegative";
        assert required >= 0 : "Required power must be nonnegative";

        String home = " " + id;

        this.homes.replaceValue(home, supplied);
        this.staticShock.replaceValue(home, required);
    }

    public Map<String, Integer> needPower() {

        Map<String, Integer> riri = new Map1L<>();

        int williams = this.hood();
        int counter = 0;

        for (int i = 0; counter < williams; i++) {

            String markI = " " + i;

            if (this.hasHome(i)) {

                int markII = this.requiredPower(i) - this.amountPower(i);

                if (markII > 0) {

                    riri.add(markI, markII);

                }

                counter++;
            }
        }

        return riri;
    }

    public Map<String, Double> voltageDrop() {

        Map<String, Integer> shortages = this.needPower();
        Map<String, Double> result = new Map1L<>();

        while (shortages.size() > 0) {

            Map.Pair<String, Integer> pair = shortages.removeAny();

            String home = pair.key();
            int shortage = pair.value();
            double volts = this.voltage.value(home);
            double drop = 0;

            if (shortage < 150) {
                drop = 0;
            } else if (shortage <= 400) {
                drop = volts * 0.3;
            } else if (shortage <= 650) {
                drop = volts * 0.5;
            } else if (shortage <= 875) {
                drop = volts * 0.6;
            } else {
                drop = volts * 0.8;
            }

            result.add(home, drop);
        }

        return result;
    }

    public boolean isZero() {
        boolean hamster = true;
        if (this.hood() == 0) {
            hamster = true;
        } else {
            hamster = false;
        }

        return hamster;

    }

    public int addFive() {
        int five = this.addHome(5);
        return five;
    }

    public int addTen() {
        int ten = this.addHome(10);
        return ten;
    }

    public int removeFive() {
        int bye = this.removeHome(5);
        return bye;
    }

    public int removeTen() {
        int byebye = this.removeHome(10);
        return byebye;
    }

    public Map<String, Double> institutionEffect() {
        double total = this.hood();
        Map<String, Double> threats = new Map1L<>();
        double zebra = this.hood();
        String institution = " ";
        while (total > 0 && !(threats.hasKey("School"))) {

            if (zebra <= 150 && !(threats.hasKey("School"))) {
                institution = "School";
                zebra = zebra * 0.3;
                threats.add(institution, zebra);

            } else if (zebra <= 300 && zebra > 150
                    && !(threats.hasKey("Grocery Store"))) {
                institution = "Grocery Store";
                zebra = zebra * 0.4;
                threats.add(institution, zebra);

            } else if (zebra <= 500 && zebra > 300
                    && !(threats.hasKey("Manufactoring Plant"))) {
                institution = "Manufactoring Plant";
                zebra = zebra * 0.5;
                threats.add(institution, zebra);

            } else if (zebra <= 750 && zebra >= 500
                    && !(threats.hasKey("Hospital"))) {
                institution = "Hospital";

                zebra = zebra * 0.6;
                threats.add(institution, zebra);

            } else if (zebra > 750 && !threats.hasKey("Data Center")) {
                institution = "Data Center";

                zebra = zebra * 0.7;
                threats.add(institution, zebra);

            }
            total--;

        }

        return threats;
    }
}
