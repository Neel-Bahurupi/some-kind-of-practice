package ratelimiter.impl;

import ratelimiter.RateLimiter;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;


public class FixedWindow implements RateLimiter {

    private final long maxRequests;
    private final long windowSizeMilli;

    private final ConcurrentHashMap<String, Window> clients = new ConcurrentHashMap<>();

    public FixedWindow( long maxRequests, long windowSizeMilli){
        this.maxRequests = maxRequests;
        this.windowSizeMilli = windowSizeMilli;
    }

    @Override
    public boolean allowRequests(String clientId) {

        long currentTimeMilli = System.currentTimeMillis();
        long windowStart = (currentTimeMilli/windowSizeMilli) * windowSizeMilli;

        Window window = clients.compute(clientId, (key, oldWindow)->{
            if(oldWindow==null || windowStart!=oldWindow.startTime){
                return new Window(windowStart);
            }
            return oldWindow;
        });

        return window.requestCount.incrementAndGet() <= maxRequests;
    }

    static class Window {
        public long startTime;
        public AtomicInteger requestCount;

        Window(long startTime){
            this.startTime = startTime;
            this.requestCount = new AtomicInteger(0);
        }
    }
}
