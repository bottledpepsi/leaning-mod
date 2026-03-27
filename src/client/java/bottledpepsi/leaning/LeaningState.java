package bottledpepsi.leaning;

import bottledpepsi.leaning.keybind.LeaningKeybind;

public class LeaningState {
    public static final float MAX_LEAN_ANGLE = 15.0f;
    private static final float LEAN_SPEED = 4.0f;

    private static float prevAngle    = 0.0f;
    private static float currentAngle = 0.0f;

    public static void tick() {
        prevAngle = currentAngle;

        boolean left  = LeaningKeybind.leanLeftKey.isDown();
        boolean right = LeaningKeybind.leanRightKey.isDown();

        Leaning.LOGGER.debug("[Leaning] tick: left={}, right={}, currentAngle={}", left, right, currentAngle);

        float target;
        if (left && !right) {
            target =  MAX_LEAN_ANGLE;
        } else if (right && !left) {
            target = -MAX_LEAN_ANGLE;
        } else {
            target = 0.0f;
        }

        float diff = target - currentAngle;
        if (Math.abs(diff) <= LEAN_SPEED) {
            currentAngle = target;
        } else {
            currentAngle += Math.signum(diff) * LEAN_SPEED;
        }

        if (currentAngle != prevAngle) {
            Leaning.LOGGER.debug("[Leaning] angle changed: {} -> {}", prevAngle, currentAngle);
        }
    }

    public static float getLeanAngle(float partialTick) {
        return prevAngle + (currentAngle - prevAngle) * partialTick;
    }

    public static float getCurrentAngle() {
        return currentAngle;
    }

    public static void reset() {
        if (currentAngle != 0.0f) {
            Leaning.LOGGER.debug("[Leaning] reset() called, was angle={}", currentAngle);
        }
        prevAngle    = 0.0f;
        currentAngle = 0.0f;
    }
}
