### Lifecycle methods
    New → Thread object created.
    Runnable → Ready to run, waiting for CPU.
    Running → CPU executes the run() method.
    Waiting/Blocked → Waiting for some resource or notify signal.
    Terminated → Finished execution.

### Thread Methods
    start() → Begins execution, calls run() internally.
    run() → Contains the thread logic.
    sleep(milliseconds) → Pauses thread temporarily.
    join() → Waits for another thread to finish.
    yield() → Gives CPU chance to other threads.



| Feature                  | `Thread` Class                                                               | `Runnable` Interface                                                                                    |
| ------------------------ | ---------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------- |
| **Inheritance**          | You extend the `Thread` class.                                               | You implement the `Runnable` interface.                                                                 |
| **Multiple Inheritance** | Not possible. If you extend `Thread`, you **cannot extend any other class**. | Allowed. You can implement `Runnable` and still extend another class.                                   |
| **Shared Resource**      | Harder to share data between threads. Each `Thread` object is separate.      | Easier to share resources, because multiple threads can share the same `Runnable` instance.             |
| **Flexibility**          | Less flexible because of single inheritance restriction.                     | More flexible and widely used in real-world applications.                                               |
| **Usage**                | Quick and simple threads with no shared data.                                | Recommended for real applications where you need to share data and decouple task from thread execution. |
