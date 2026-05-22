package put.io.testing.mocks;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import put.io.students.fancylibrary.database.IFancyDatabase;

public class ExpenseRepositoryTest {

    // ------------------------------------------------------------------ Task 1
    // Using the hand-rolled MyDatabase mock – no Mockito yet.
    @Test
    void loadExpenses_withManualMock_returnsEmptyList() {
        MyDatabase myDatabase = new MyDatabase();
        ExpenseRepository repository = new ExpenseRepository(myDatabase);

        repository.loadExpenses();

        assertTrue(repository.getExpenses().isEmpty());
    }

    // ------------------------------------------------------------------ Task 2
    // Replace the hand-rolled mock with a Mockito mock and verify interaction order.
    @Test
    void loadExpenses_verifyInteractionOrder() {
        // Creating
        IFancyDatabase mockDatabase = mock(IFancyDatabase.class);

        // Configuration: queryAll returns an empty list (not null)
        when(mockDatabase.queryAll()).thenReturn(Collections.emptyList());

        // Interaction
        ExpenseRepository repository = new ExpenseRepository(mockDatabase);
        repository.loadExpenses();

        // Verification – order matters: connect → queryAll → close
        InOrder inOrder = inOrder(mockDatabase);
        inOrder.verify(mockDatabase).connect();
        inOrder.verify(mockDatabase).queryAll();
        inOrder.verify(mockDatabase).close();

        // JUnit assertion: list is empty
        assertTrue(repository.getExpenses().isEmpty());
    }

    // ------------------------------------------------------------------ Task 3
    // saveExpenses must call persist exactly once per expense, for all expenses.
    @Test
    void saveExpenses_callsPersistExactlyOncePerExpense() {
        IFancyDatabase mockDatabase = mock(IFancyDatabase.class);
        when(mockDatabase.queryAll()).thenReturn(Collections.emptyList());

        ExpenseRepository repository = new ExpenseRepository(mockDatabase);

        // Add 5 expenses
        for (int i = 0; i < 5; i++) {
            Expense expense = new Expense();
            expense.setTitle("Expense " + i);
            expense.setAmount(10L * i);
            repository.addExpense(expense);
        }

        repository.saveExpenses();

        // persist must have been called exactly 5 times with any Expense instance
        verify(mockDatabase, times(5)).persist(any(Expense.class));
    }
}
