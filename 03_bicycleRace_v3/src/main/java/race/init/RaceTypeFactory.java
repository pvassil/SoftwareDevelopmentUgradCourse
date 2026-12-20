package race.init;

import dice.IDice;
import dice.RandomDice;
import race.port.IRace;
import race.service.RaceWithStagesService;

/** The composition point for race creation and dice selection. */
public class RaceTypeFactory {
    /** @return a race configured for regular random operation */
    public IRace createRaceWithStages() {
        return createRaceWithStages(new RandomDice());
    }

    /**
     * Creates a race whose full simulation uses the supplied dice.
     * @param dice source of rates, forces and damage checks
     * @return a race behind its business interface
     */
    public IRace createRaceWithStages(IDice dice) {
        return new RaceWithStagesService(dice);
    }
}
