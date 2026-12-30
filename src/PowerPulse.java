import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

public class PowerPulse {

    public static void main(String[] args) {

        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        Genesis g = new Genesis();

        int choice = -1;

        out.println("========================================");
        out.println("       WELCOME TO POWER PULSE");
        out.println("      Electrical Grid Management");
        out.println("========================================");

        while (choice != 0) {

            out.println();
            out.println("1. Add Homes");
            out.println("2. Remove Homes");
            out.println("3. Configure Substation");
            out.println("4. Set Household Power");
            out.println("5. Withdraw Substation Power");
            out.println("6. View Power Shortages");
            out.println("7. View Voltage Drops");
            out.println("8. View Institution Effects");
            out.println("9. View Neighborhood Size");
            out.println("10. View Household Power");
            out.println("0. Exit");

            out.println();
            out.print("Enter your selection: ");
            choice = in.nextInteger();

            switch (choice) {

                case 1: {
                    out.print("How many homes would you like to add? ");
                    int homes = in.nextInteger();

                    if (homes >= 0) {
                        g.addHome(homes);
                        out.println("Homes successfully added.");
                        out.println("Total homes: " + g.hood());
                    } else {
                        out.println("Invalid number of homes.");
                    }
                    break;
                }

                case 2: {
                    out.print("How many homes would you like to remove? ");
                    int homes = in.nextInteger();

                    if (homes >= 0 && homes <= g.hood()) {
                        g.removeHome(homes);
                        out.println("Homes successfully removed.");
                        out.println("Remaining homes: " + g.hood());
                    } else {
                        out.println("Invalid number of homes.");
                    }
                    break;
                }

                case 3: {
                    out.print("Enter available substation power: ");
                    int power = in.nextInteger();

                    out.print("Enter substation voltage: ");
                    int voltage = in.nextInteger();

                    if (power >= 0 && voltage >= 0) {
                        g.subStation(power, voltage);
                        out.println("Substation successfully configured.");
                    } else {
                        out.println("Power and voltage must be nonnegative.");
                    }
                    break;
                }

                case 4: {
                    out.print("Enter home ID: ");
                    int id = in.nextInteger();

                    if (g.hasHome(id)) {

                        out.print("Enter supplied power: ");
                        int supplied = in.nextInteger();

                        out.print("Enter required power: ");
                        int required = in.nextInteger();

                        if (supplied >= 0 && required >= 0) {
                            g.setPower(id, supplied, required);
                            out.println(
                                    "Household power successfully updated.");
                        } else {
                            out.println("Power must be nonnegative.");
                        }

                    } else {
                        out.println("Home does not exist.");
                    }
                    break;
                }

                case 5: {
                    out.print("Enter amount of power to withdraw: ");
                    int requested = in.nextInteger();

                    if (requested >= 0) {
                        int withdrawn = g.pullPower(requested);
                        out.println("Power withdrawn: " + withdrawn);

                        if (withdrawn < requested) {
                            out.println("Insufficient substation power.");
                        }
                    } else {
                        out.println("Invalid power request.");
                    }
                    break;
                }

                case 6: {
                    out.println("Current Power Shortages:");
                    out.println(g.needPower().toString());
                    break;
                }

                case 7: {
                    out.println("Current Voltage Drops:");
                    out.println(g.voltageDrop().toString());
                    break;
                }

                case 8: {
                    out.println("Estimated Institution Effects:");
                    out.println(g.institutionEffect().toString());
                    break;
                }

                case 9: {
                    out.println("Total neighborhood homes: " + g.hood());
                    break;
                }

                case 10: {
                    out.print("Enter home ID: ");
                    int id = in.nextInteger();

                    if (g.hasHome(id)) {
                        out.println("Supplied Power: " + g.amountPower(id));
                        out.println("Required Power: " + g.requiredPower(id));
                    } else {
                        out.println("Home does not exist.");
                    }
                    break;
                }

                case 0: {
                    out.println("Thank you for using Power Pulse!");
                    break;
                }

                default: {
                    out.println("Invalid selection. Please try again.");
                    break;
                }
            }
        }

        in.close();
        out.close();
    }
}