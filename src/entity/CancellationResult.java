package src.entity; // package entity;
/**
 * Represents the result of an appointment cancellation operation.
 */
public class CancellationResult {
    private boolean success;
    private String message;
    private boolean lateCancellation;

    /**
     * Constructs a CancellationResult.
     *
     * @param success whether the cancellation was successful
     * @param message the result message
     */
    public CancellationResult(boolean success, String message) {
        this(success, message, false);
    }

    /**
     * Constructs a CancellationResult.
     *
     * @param success whether the cancellation was successful
     * @param message the result message
     * @param lateCancellation whether this was a late cancellation
     */
    public CancellationResult(boolean success, String message, boolean lateCancellation) {
        this.success = success;
        this.message = message;
        this.lateCancellation = lateCancellation;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public boolean isLateCancellation() { return lateCancellation; }
}