package com.exam.threads;

public class TimerThread extends Thread {
    private int time;
    private final Object lock;
    public boolean running = true;

    public TimerThread(int time, Object lock) { this.time = time; this.lock = lock; this.setDaemon(true); }

    public void run() {
        try {
            while (time > 0 && running) {
                if (time % 30 == 0) System.out.println("\n[TIMER] " + time + "s left...");
                Thread.sleep(1000);
                time--;
            }
            if (running) {
                System.out.println("\n[TIMER] Time out! Press Enter to force exit.");
                synchronized (lock) { lock.notify(); }
            }
        } catch (Exception e) {}
    }
}