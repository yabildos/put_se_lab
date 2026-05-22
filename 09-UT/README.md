# Task: 09-UT

Name: Abildos Yeldos  
Student ID: EX-303

---

Question answers

---

Q3.1 — Would `@BeforeAll` break the tests? Yes. `@BeforeAll` runs once for the entire class (and must be `static`). If `calculator` were a static field reassigned only once, every test would share the same instance — harmless here, but it violates test isolation. The real problem is that `@BeforeAll` methods must be `static`, so a non-static `calculator` field cannot be assigned inside them; it would fail to compile or throw a runtime error.

---

Q4.1 — Which is Failure, which is Error? `test1` → Failure (assertion violated). `test2` → Error (unexpected exception).

---

Q4.2 — What type does JUnit expect for a Failure? JUnit expects a `Throwable` that is a subclass of `AssertionError` (specifically `org.opentest4j.AssertionFailedError`). Since `AssertionError` extends `Error` (not `Exception`), only a `catch(Throwable)` block can intercept it — a `catch(Exception)` would miss it entirely.

---

Q5.1 — Black-box or white-box? White-box — path analysis requires reading the source code to identify control-flow branches.

---

Q5.2 — How many paths? 4 paths:
1. Subscriber → return `0.0`
2. Non-subscriber + SILVER → return `0.9 × price`
3. Non-subscriber + GOLD → return `0.8 × price`
4. Non-subscriber + STANDARD → return full `price`
