package questions;

public class AngleBetweenHandsOfClock {

    class Solution {
        public double angleClock(int hour, int minutes) {
            double hourDeg = 30*(hour%12 + (minutes/60.0));
            double minDeg = 6*minutes;

            double diff = Math.abs(hourDeg-minDeg);

            return Math.min(diff,360-diff);
        }
    }
}
