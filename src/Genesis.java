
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
        assert x > 0 : "Number of homes can't be zero or negative";

        int total = 0;

        return 0;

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

}
