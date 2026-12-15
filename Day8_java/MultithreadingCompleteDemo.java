/*
 * JAVA MULTITHREADING - COMPLETE CLASSROOM DEMONSTRATION
 *
 * Save this file as: MultithreadingCompleteDemo.java
 *
 * Run:
 *   javac MultithreadingCompleteDemo.java
 *   java MultithreadingCompleteDemo
 *
 * Requirements: JDK 8 or newer (JDK 17/21 recommended).
 *
 * This single file demonstrates:
 * 1. Process vs thread
 * 2. Creating threads using Thread and Runnable
 * 3. start() vs run()
 * 4. Thread life cycle / states
 * 5. sleep(), join(), yield()
 * 6. interrupt() and safe cancellation
 * 7. synchronized methods and BLOCKED state
 * 8. wait() and notifyAll()
 * 9. Race condition and synchronization
 * 10. Why Thread.stop(), suspend() and resume() must not be used
 *
 * IMPORTANT:
 * - Thread scheduling is controlled by the JVM and operating system.
 * - The exact order of concurrently running threads is not guaranteed.
 * - Small pauses are used only to make demonstrations easier to observe.
 */

public class MultithreadingCompleteDemo {

    // Shared object used in the synchronization and wait/notify examples.
    private static final Object sharedLock = new Object();

    // A simple shared counter to demonstrate a race condition.
    private static int unsafeCounter = 0;
    private static int safeCounter = 0;

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=================================================");
        System.out.println("       JAVA MULTITHREADING - COMPLETE DEMO");
        System.out.println("=================================================");

        explainBasicConcepts();

        // Demo 1: Create and start threads.
        demoCreatingThreads();

        // Demo 2: Difference between start() and run().
        demoStartVsRun();

        // Demo 3: Thread life cycle and getState().
        demoThreadLifeCycle();

        // Demo 4: sleep(), join() and yield().
        demoSleepJoinYield();

        // Demo 5: interrupt() for cooperative stopping.
        demoInterrupt();

        // Demo 6: synchronized and BLOCKED state.
        demoSynchronizedAndBlocked();

        // Demo 7: wait() and notifyAll().
        demoWaitAndNotify();

        // Demo 8: Race condition and its solution.
        demoRaceCondition();

        explainImportantRules();

        System.out.println("\n=================================================");
        System.out.println("             ALL DEMOS COMPLETED");
        System.out.println("=================================================");
    }

    // ------------------------------------------------------------
    // BASIC CONCEPTS
    // ------------------------------------------------------------

    private static void explainBasicConcepts() {
        System.out.println("\n\n[CONCEPT 1] PROCESS AND THREAD");
        System.out.println("Process: A program that is currently running.");
        System.out.println("Thread : A smaller path/unit of execution inside a process.");
        System.out.println("Example: One Java application (process) can have main,");
        System.out.println("         worker-1 and worker-2 threads.");
        System.out.println("Multithreading: Running multiple threads within one process.");
        System.out.println("Benefit: Better responsiveness and concurrent task execution.");
        System.out.println("Note: Concurrency does not always mean tasks run at the exact");
        System.out.println("      same instant; the scheduler decides when threads run.");
    }

    // ------------------------------------------------------------
    // 1. CREATING THREADS
    // ------------------------------------------------------------

    private static void demoCreatingThreads() throws InterruptedException {
        System.out.println("\n\n[DEMO 1] CREATING THREADS");

        // Way 1: Extend the Thread class.
        Thread threadOne = new MyThread();

        // Way 2: Implement Runnable and pass its object to Thread.
        Runnable task = new MyRunnable();
        Thread threadTwo = new Thread(task, "Runnable-Worker");

        // setName() gives a readable thread name.
        threadOne.setName("Thread-Class-Worker");

        System.out.println("Main thread: " + Thread.currentThread().getName());

        // start() asks the JVM to schedule a new thread.
        // The new thread will execute its run() method.
        threadOne.start();
        threadTwo.start();

        // join() makes main wait until these two threads finish.
        threadOne.join();
        threadTwo.join();

        System.out.println("Both worker threads have completed.");
    }

    static class MyThread extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println(getName() + " is working: " + i);
            }
        }
    }

    static class MyRunnable implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println(Thread.currentThread().getName()
                        + " is working: " + i);
            }
        }
    }

    // ------------------------------------------------------------
    // 2. start() VS run()
    // ------------------------------------------------------------

    private static void demoStartVsRun() throws InterruptedException {
        System.out.println("\n\n[DEMO 2] DIFFERENCE BETWEEN start() AND run()");

        Thread t1 = new Thread(() ->
                System.out.println("Task A running on: "
                        + Thread.currentThread().getName()));

        System.out.println("Calling run() directly:");
        // run() is an ordinary method call. It does NOT create a new thread.
        t1.run();

        Thread t2 = new Thread(() ->
                System.out.println("Task B running on: "
                        + Thread.currentThread().getName()));

        System.out.println("Calling start():");
        // start() creates/schedules a separate thread of execution.
        t2.start();
        t2.join();

        System.out.println("Remember: start() -> new thread; run() -> normal method call.");
    }

    // ------------------------------------------------------------
    // 3. THREAD LIFE CYCLE / STATES
    // ------------------------------------------------------------

    private static void demoThreadLifeCycle() throws InterruptedException {
        System.out.println("\n\n[DEMO 3] THREAD LIFE CYCLE AND getState()");

        Thread lifeCycleThread = new Thread(() -> {
            System.out.println("Worker has started.");
            try {
                Thread.sleep(1200);
            } catch (InterruptedException e) {
                // Restore interrupt status if we are not handling cancellation here.
                Thread.currentThread().interrupt();
            }
            System.out.println("Worker is finishing.");
        }, "LifeCycle-Worker");

        // NEW: Thread object created, but start() has not been called.
        System.out.println("Before start(): " + lifeCycleThread.getState());

        lifeCycleThread.start();

        // Give the worker a moment to enter sleep.
        Thread.sleep(150);
        System.out.println("While worker sleeps: " + lifeCycleThread.getState());

        lifeCycleThread.join();

        // TERMINATED: run() has finished.
        System.out.println("After join(): " + lifeCycleThread.getState());

        System.out.println("\nJava Thread.State values:");
        for (Thread.State state : Thread.State.values()) {
            System.out.println("- " + state);
        }

        System.out.println("RUNNABLE includes a thread that is ready to run or running.");
        System.out.println("Java does not expose a separate RUNNING state.");
    }

    // ------------------------------------------------------------
    // 4. sleep(), join(), yield()
    // ------------------------------------------------------------

    private static void demoSleepJoinYield() throws InterruptedException {
        System.out.println("\n\n[DEMO 4] sleep(), join() AND yield()");

        Thread sleeper = new Thread(() -> {
            System.out.println("Sleeper: doing work.");
            try {
                System.out.println("Sleeper: calling sleep(1000).");
                Thread.sleep(1000);
                System.out.println("Sleeper: woke up and continued.");
            } catch (InterruptedException e) {
                System.out.println("Sleeper: sleep was interrupted.");
                Thread.currentThread().interrupt();
            }
        }, "Sleeper");

        sleeper.start();

        // join(): main waits for sleeper to finish.
        System.out.println("Main: waiting using join().");
        sleeper.join();
        System.out.println("Main: sleeper has completed.");

        Thread yielder = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Yielder iteration " + i);
                // yield() is only a scheduling hint; it is not guaranteed
                // that another thread will run immediately.
                Thread.yield();
            }
        }, "Yielder");

        yielder.start();
        yielder.join();

        System.out.println("sleep(): pauses current thread for a time.");
        System.out.println("join(): waits for another thread to finish.");
        System.out.println("yield(): hints that current thread is willing to yield CPU.");
    }

    // ------------------------------------------------------------
    // 5. interrupt() AND SAFE CANCELLATION
    // ------------------------------------------------------------

    private static void demoInterrupt() throws InterruptedException {
        System.out.println("\n\n[DEMO 5] interrupt() - REQUESTING A THREAD TO STOP");

        Thread worker = new Thread(() -> {
            int count = 1;

            // isInterrupted() checks whether an interrupt request was made.
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Background task running: " + count++);

                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    // sleep() clears the interrupt flag when it throws.
                    // We return from run(), so this worker stops cleanly.
                    System.out.println("Interrupt received. Cleaning up and stopping.");
                    return;
                }
            }

            System.out.println("Interrupt flag detected. Worker stopping.");
        }, "Interruptible-Worker");

        worker.start();

        // Let the worker do some work.
        Thread.sleep(850);

        System.out.println("Main: requesting worker cancellation using interrupt().");
        worker.interrupt();

        worker.join();
        System.out.println("Main: worker has stopped safely.");
    }

    // ------------------------------------------------------------
    // 6. synchronized AND BLOCKED STATE
    // ------------------------------------------------------------

    private static void demoSynchronizedAndBlocked() throws InterruptedException {
        System.out.println("\n\n[DEMO 6] synchronized AND BLOCKED STATE");

        final Object lock = new Object();

        Thread first = new Thread(() -> {
            synchronized (lock) {
                System.out.println("First thread acquired the lock.");
                try {
                    Thread.sleep(1200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("First thread is releasing the lock.");
            }
        }, "Lock-Owner");

        Thread second = new Thread(() -> {
            System.out.println("Second thread wants the same lock.");
            synchronized (lock) {
                System.out.println("Second thread acquired the lock.");
            }
        }, "Lock-Waiter");

        first.start();

        // Give first thread time to acquire the lock.
        Thread.sleep(150);
        second.start();

        // Give second thread time to attempt to enter synchronized block.
        Thread.sleep(150);
        System.out.println("Second thread state while waiting for lock: "
                + second.getState());

        first.join();
        second.join();

        System.out.println("synchronized allows only one thread at a time");
        System.out.println("to execute a protected section using the same monitor lock.");
    }

    // ------------------------------------------------------------
    // 7. wait() AND notifyAll()
    // ------------------------------------------------------------

    private static void demoWaitAndNotify() throws InterruptedException {
        System.out.println("\n\n[DEMO 7] wait() AND notifyAll()");

        final Object monitor = new Object();

        Thread waitingThread = new Thread(() -> {
            synchronized (monitor) {
                System.out.println("Worker: I have the lock and will wait.");

                try {
                    // wait() releases this monitor lock and waits for notification.
                    monitor.wait();
                } catch (InterruptedException e) {
                    System.out.println("Worker: interrupted while waiting.");
                    Thread.currentThread().interrupt();
                    return;
                }

                // After notification, the worker must reacquire the lock
                // before continuing beyond wait().
                System.out.println("Worker: notification received; lock reacquired.");
            }
        }, "Waiting-Worker");

        waitingThread.start();

        // Wait until the worker has entered WAITING state.
        while (waitingThread.getState() != Thread.State.WAITING) {
            Thread.sleep(10);
        }

        System.out.println("Main: worker state = " + waitingThread.getState());

        synchronized (monitor) {
            System.out.println("Main: acquired monitor and calling notifyAll().");
            monitor.notifyAll();
        }

        waitingThread.join();
        System.out.println("Main: waiting worker completed.");

        System.out.println("wait() and notifyAll() must be called while owning");
        System.out.println("the same object's synchronized monitor.");
        System.out.println("notifyAll() wakes waiting threads, but they must");
        System.out.println("re-acquire the monitor before proceeding.");
    }

    // ------------------------------------------------------------
    // 8. RACE CONDITION AND SYNCHRONIZATION
    // ------------------------------------------------------------

    private static void demoRaceCondition() throws InterruptedException {
        System.out.println("\n\n[DEMO 8] RACE CONDITION AND SYNCHRONIZATION");

        unsafeCounter = 0;
        safeCounter = 0;

        Runnable unsafeTask = () -> {
            for (int i = 0; i < 100_000; i++) {
                // Not atomic: two threads can read the same old value
                // and overwrite each other's updates.
                unsafeCounter++;
            }
        };

        Thread u1 = new Thread(unsafeTask, "Unsafe-1");
        Thread u2 = new Thread(unsafeTask, "Unsafe-2");

        u1.start();
        u2.start();
        u1.join();
        u2.join();

        System.out.println("Unsafe counter expected 200000, actual: " + unsafeCounter);
        System.out.println("The actual value can vary because of a race condition.");

        Runnable safeTask = () -> {
            for (int i = 0; i < 100_000; i++) {
                incrementSafely();
            }
        };

        Thread s1 = new Thread(safeTask, "Safe-1");
        Thread s2 = new Thread(safeTask, "Safe-2");

        s1.start();
        s2.start();
        s1.join();
        s2.join();

        System.out.println("Synchronized counter expected 200000, actual: " + safeCounter);
        System.out.println("synchronized protects the increment operation.");
    }

    private static synchronized void incrementSafely() {
        safeCounter++;
    }

    // ------------------------------------------------------------
    // IMPORTANT RULES
    // ------------------------------------------------------------

    private static void explainImportantRules() {
        System.out.println("\n\n[IMPORTANT RULES FOR STUDENTS]");

        System.out.println("1. start() starts a new thread; calling run() directly does not.");
        System.out.println("2. A Thread object can be started only once.");
        System.out.println("3. sleep() pauses the current thread; it does not release held locks.");
        System.out.println("4. wait() releases the monitor lock and waits for notification.");
        System.out.println("5. join() waits for another thread to finish.");
        System.out.println("6. interrupt() requests cooperative cancellation; it does not forcibly kill a thread.");
        System.out.println("7. synchronized protects shared data using a monitor lock.");
        System.out.println("8. Thread scheduling and output order are not guaranteed.");
        System.out.println("9. Thread.stop(), suspend() and resume() are deprecated/unsafe.");
        System.out.println("10. Prefer ExecutorService for managing many tasks in real applications.");

        System.out.println("\nTHREAD STATES:");
        System.out.println("NEW          : Created, not started.");
        System.out.println("RUNNABLE     : Eligible to run or currently running.");
        System.out.println("BLOCKED      : Waiting to acquire a synchronized monitor lock.");
        System.out.println("WAITING      : Waiting indefinitely for another action.");
        System.out.println("TIMED_WAITING: Waiting for a limited time (e.g. sleep or timed wait).");
        System.out.println("TERMINATED   : run() has completed.");
    }
}
