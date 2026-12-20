package ratelimiter;

public interface RateLimiter {

    public boolean allowRequests(String clientId);
}
