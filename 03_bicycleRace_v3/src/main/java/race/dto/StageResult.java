package race.dto;

/** Immutable observation of one contestant at the end of one race part. */
public final class StageResult {
    private final int part;
    private final String name;
    private final double pedalingRate;
    private final double brakingForce;
    private final double velocity;
    private final double totalTime;
    private final StageDamage damageStatus;

    public StageResult(int part, String name, double pedalingRate, double brakingForce,
                double velocity, double totalTime, StageDamage damageStatus) {
        this.part = part;
        this.name = name;
        this.pedalingRate = pedalingRate;
        this.brakingForce = brakingForce;
        this.velocity = velocity;
        this.totalTime = totalTime;
        this.damageStatus = damageStatus;
    }

    public int getPart() { return part; }
    public String getName() { return name; }
    public double getPedalingRate() { return pedalingRate; }
    public double getBrakingForce() { return brakingForce; }
    public double getVelocity() { return velocity; }
    public double getTotalTime() { return totalTime; }
    public StageDamage getDamageStatus() { return damageStatus; }
}
