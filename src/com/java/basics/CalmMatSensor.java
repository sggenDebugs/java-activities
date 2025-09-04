package com.java.basics;
/**
 * Sample.
 */
public final class CalmMatSensor {
    /**
     * The constant for low pressure.
     */
    private static final float PRESSURE_LOW_THRESHOLD = 0.2f;
    /**
     * The constant for minimum temperature.
     */
    private static final float TEMP_MIN_CALM = 24.0f;
    /**
     * The constant for maximum pressure.
     */
    private static final float TEMP_MAX_CALM = 28.0f;

    /**
     * This enum shows different Moods.
     */
    public enum Mood {
        /**
         * This is CALM Object.
         */
        CALM("Calm", 1),
        /**
         * This is ALERT Object.
         */
        ALERT("!", 2),
        /**
         * This is SLEEPY Object.
         */
        SLEEPY("Z", 0),
        /**
         * This is ANXIOUS Object.
         */
        ANXIOUS("!!", 3);
        /**
         * The constant for string symbol.
         */
        private final String symbol;
        /**
         * The constant for int intensity.
         */
        private final int intensity;
        Mood(final String pSymbol, final int pIntensity) {
            symbol = pSymbol;
            intensity = pIntensity;
              }
        /**
         * Returns the symbolic representation associated
         * with this mood.
         * <p>
         * This symbol may be a visual cue, emoji, or localized string
         * that conveys the emotional or behavioral state of the mood.
         * </p>
         *
         * @return the symbol representing this mood
         */
        public String getSymbol() {
            return symbol;
        }
        /**
         * Returns the intensity representation associated
         * with this mood.
         * <p>
         * This is a number that is measured based on the
         * mood in the enum.
         * </p>
         *
         * @return the intensity representing this mood
         */
        public int getIntensity() {
            return intensity;
        }

    }
    /**
     * Get's the mood.
     * @param pressure of the mat
     * @param temperature of the mat.
     * @return the resulting mood.
     */
    public static Mood getMood(final float pressure,
            final float temperature) {
        Mood temp = Mood.CALM;
        Mood result = null;
        if (pressure < PRESSURE_LOW_THRESHOLD
                && temperature >= TEMP_MIN_CALM
                && temperature <= TEMP_MAX_CALM) {
            temp = Mood.CALM;
        }
        switch (temp) {
        case CALM:
            result = Mood.CALM;
            break;
        case ALERT:
            break;
        case SLEEPY:
            break;
        case ANXIOUS:
            break;
        default:
            break;
        }
        return result;
    }

    private CalmMatSensor() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * Main System.
     * @param args*/
    public static void main(final String[] args) {
        Mood current = null;
        final float pressure = 0.1f;
        final float temperature = 24;
        current = getMood(pressure, temperature);
        System.out.println(current.getSymbol());

    }

}
