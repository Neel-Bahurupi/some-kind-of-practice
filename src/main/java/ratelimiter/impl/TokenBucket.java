package ratelimiter.impl;

import ratelimiter.RateLimiter;

public class TokenBucket implements RateLimiter {

    private final long capacity;
    private final double refillRatePerMilliSec;

    private long lastRefillMilli;
    private double availableTokens;

    public TokenBucket(long capacity, double refillRatePerMilliSec){
        this.capacity = capacity;
        this.refillRatePerMilliSec = refillRatePerMilliSec;
        this.lastRefillMilli = System.currentTimeMillis();
        this.availableTokens = capacity;
    }

    @Override
    public synchronized boolean allowRequests(String clientId) {

        refill();

        if(availableTokens > 0){
            availableTokens--;
            return true;
        }

        return false;
    }

    private void refill(){
        long currentRefillMilli = System.nanoTime();

        double timeElapsedSinceLastRefill = (currentRefillMilli - lastRefillMilli) / 1_000_000.0;
        double tokensToAdd = timeElapsedSinceLastRefill * refillRatePerMilliSec;

        availableTokens = Math.min(capacity, tokensToAdd + availableTokens);
        lastRefillMilli = currentRefillMilli;
    }
}
