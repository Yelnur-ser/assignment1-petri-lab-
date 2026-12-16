# Petri Lab: Grow Your First Colony

## 1. Overview

This program simulates the lifecycle of a microbial colony inside a Petri dish over discrete time steps (ticks). Each microbe consumes nutrients, burns energy through metabolism, divides when its energy reaches a threshold, and dies if its energy drops to zero. The Petri dish manages a fixed-capacity array of microbes, advancing the simulation, tracking colony statistics, and clearing out dead cells. Strict encapsulation and input validation ensure that invalid parameters never corrupt the internal state of the objects.

## 2. How to Compile and Run

Ensure you have **Java 17** or newer installed. Open a terminal in the root directory of the repository (`assignment1-petri-lab/`) and run the following commands:

**Compile:**

```
javac -d out src/*.java

```

**Run the main simulation:**

```
java -cp out Main

```

**Run the unit tests:**

```
java -cp out PetriTests

```

## 3. Simulation & Test Outputs

### Main Simulation Output

![Main Output](docs/screenshots/main_output.png)
*(Shows validation handling, simulation ticks, at least one division, one death, and final colony stats)*

### Unit Tests Output

![Tests Output](docs/screenshots/tests_output.png)
*(Shows all normal, boundary, and invalid test cases passing with 0 failures)*

## 4. Design & Reflection

* **Why are there no setters for `species`, `energy`, and `generation`?**
  These attributes represent core biological invariants and lifecycle states rather than arbitrary properties. A microbe's `species` is fixed at creation and cannot mutate, while `generation` should only increment strictly through `divide()`. Similarly, `energy` must only change through controlled biological processes (`eat()`, `live()`, and `divide()`) to prevent external code from bypassing metabolism rules or creating invalid states.

* **Why does `tick()` save `before` (the initial count), even though a daughter (energy $\le 50$) could not divide in its first tick anyway?**
  Saving `int before = count` locks the snapshot of the colony at the start of the tick, ensuring that newly created daughters placed at the end of the array are not processed in the same cycle. Even though a daughter's energy is at most $50$ (below the $80$ threshold needed for `canDivide()`), relying on that side effect would make the simulation logic fragile. Explicitly iterating only up to `before - 1` guarantees strict turn-based isolation and prevents bugs if division rules or energy thresholds ever change in the future.

* **A bug I encountered and how I fixed it:**
  When implementing `eat(int food)`, I initially checked `if (energy + food > 100) energy = 100;`. During boundary testing with `Integer.MAX_VALUE`, `energy + food` overflowed into a negative number, causing the microbe's energy to drop instead of capping at $100$. I fixed this by rewriting the check as `if (food > 100 - energy) energy = 100;` to avoid integer overflow.

## 5. AI Use

* **Tool:** Gemini

* **Purpose:** Used to clarify assignment specifications, check for edge-case bugs, assist with repetitive boilerplate code, and structure the `README.md` documentation.

* **Code touched:** Boilerplate getters and `toString()` formatting in `Microbe.java` and `PetriDish.java`, as well as repetitive `check()` assertion templates in `PetriTests.java`. All core simulation logic (`tick()`, `divide()`, `removeDead()`) was written and debugged manually.