    /*
     * Name: Asare Kevin Sintim
     * Student ID: 22479606
     * Question: 1 - Encapsulation
     */

    public class MoMoWallet {

        private String ownerName;
        private final String phoneNumber;
        private String pin;
        private double balance;
        private double withdrawnToday;
        private int transactionCount;

        public static final double DAILY_LIMIT = 5000.0;

        // Constructor
        public MoMoWallet(String ownerName, String phoneNumber, String pin) {

            if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
                throw new IllegalArgumentException("Invalid phone number.");
            }

            if (pin == null || !pin.matches("\\d{4}")) {
                throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
            }

            this.ownerName = ownerName;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
            this.balance = 0.0;
            this.withdrawnToday = 0.0;
            this.transactionCount = 0;
        }
    }


