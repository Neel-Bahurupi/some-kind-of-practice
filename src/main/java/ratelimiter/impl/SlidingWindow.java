package ratelimiter.impl;

import ratelimiter.RateLimiter;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindow implements RateLimiter {

    private final long maxRequests;
    private final long windowSizeMilli;

    private final ConcurrentHashMap<String, Deque<Long>> clients = new ConcurrentHashMap<>();

    public SlidingWindow(long maxRequests,long windowSizeMilli){
        this.maxRequests = maxRequests;
        this.windowSizeMilli = windowSizeMilli;
    }

    @Override
    public boolean allowRequests(String clientId) {

        Deque<Long> timeStamps = clients.computeIfAbsent(clientId, (key)-> new ArrayDeque<>());

        synchronized (timeStamps){
            long currentMilli = System.currentTimeMillis();
            long cutoffTime = currentMilli - windowSizeMilli;

            while(!timeStamps.isEmpty() && timeStamps.peekFirst() <= cutoffTime){
                timeStamps.pollFirst();
            }

            if(timeStamps.size() >= maxRequests)return false;

            timeStamps.offerLast(currentMilli);
            return true;
        }
    }
}
