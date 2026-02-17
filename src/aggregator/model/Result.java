package aggregator.model;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class Result {

    private final AtomicInteger success = new AtomicInteger();
    private final AtomicInteger errors = new AtomicInteger();
    private final AtomicLong totalTime = new AtomicLong();

    public void addSuccess(long timeMs) {
        success.incrementAndGet();
        totalTime.addAndGet(timeMs);
    }

    public void addError(long timeMs) {
        errors.incrementAndGet();
        totalTime.addAndGet(timeMs);
    }

    public int getSuccess() {
        return success.get();
    }

    public int getErrors() {
        return errors.get();
    }

    public double getAvgTime() {
        int total = success.get() + errors.get();
        return total == 0 ? 0 : (double) totalTime.get() / total;
    }

    @Override
    public String toString() {
        return "Success=" + getSuccess() +
                ", Errors=" + getErrors() +
                ", AvgTime=" + getAvgTime() + " ms";
    }
}

