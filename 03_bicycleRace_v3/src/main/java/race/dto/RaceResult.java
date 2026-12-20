package race.dto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/** Immutable result of a race; no live bicycle managers are exposed. */
public final class RaceResult {
    private final List<StageResult> stageResults;
    private final StageResult winner;

    public RaceResult(List<StageResult> stageResults, StageResult winner) {
        this.stageResults = Collections.unmodifiableList(new ArrayList<>(stageResults));
        this.winner = winner;
    }

    /** @return observations ordered by part and then by registration order */
    public List<StageResult> getStageResults() {
        return stageResults;
    }

    /** @return the winner's final observation, or empty if no contestant finished */
    public Optional<StageResult> getWinner() {
        return Optional.ofNullable(winner);
    }
}
