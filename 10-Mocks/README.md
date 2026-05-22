# Task: 10-Mocks

Name: Abildos Yeldos  
Student ID: EX-303

---

Question 2.1:
To verify the correct interaction order, we can use Mockito's InOrder feature. It ensures that methods are invoked in a specific sequence — in our case, connect() must be called first, then queryAll(), and finally close().

---

Question 5.1:
No, the order does not matter. Mockito uses the latest expectation that matches the method call, so regardless of the order in which stubs are declared, the correct one will always be selected based on the argument.
