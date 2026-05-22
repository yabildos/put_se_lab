package put.io.testing.mocks;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.net.ConnectException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import put.io.students.fancylibrary.service.FancyService;

public class ExpenseManagerTest {

    // Helper: build a list of expenses with given amounts
    private List<Expense> expensesWithAmounts(long... amounts) {
        List<Expense> list = new ArrayList<>();
        for (long amount : amounts) {
            Expense e = new Expense();
            e.setAmount(amount);
            list.add(e);
        }
        return list;
    }

    // ------------------------------------------------------------------ Task 4
    // calculateTotal sums all expenses returned by the repository.
    @Test
    void calculateTotal_sumsAllExpenses() {
        IExpenseRepository mockRepo = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        // 3 expenses: 100 + 200 + 300 = 600
        when(mockRepo.getExpenses()).thenReturn(expensesWithAmounts(100L, 200L, 300L));

        ExpenseManager manager = new ExpenseManager(mockRepo, mockService);

        assertEquals(600L, manager.calculateTotal());
    }

    // ------------------------------------------------------------------ Task 5
    // calculateTotalForCategory returns correct sums per category.
    @Test
    void calculateTotalForCategory_returnsCorrectSumPerCategory() {
        IExpenseRepository mockRepo = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        // "Home" expenses: 400 + 600 = 1000
        when(mockRepo.getExpensesByCategory("Home"))
                .thenReturn(expensesWithAmounts(400L, 600L));

        // "Car" expenses: 800 + 200 = 1000
        when(mockRepo.getExpensesByCategory("Car"))
                .thenReturn(expensesWithAmounts(800L, 200L));

        // Any other category → empty list
        when(mockRepo.getExpensesByCategory(anyString()))
                .thenReturn(new ArrayList<>());

        // IMPORTANT: more-specific stubs above must be declared first,
        // then the anyString() catch-all. Mockito matches in declaration order —
        // the first matching stub wins — so anyString() is declared last.
        // Re-declare specifics after the wildcard to show order matters:
        when(mockRepo.getExpensesByCategory("Home"))
                .thenReturn(expensesWithAmounts(400L, 600L));
        when(mockRepo.getExpensesByCategory("Car"))
                .thenReturn(expensesWithAmounts(800L, 200L));

        ExpenseManager manager = new ExpenseManager(mockRepo, mockService);

        assertEquals(1000L, manager.calculateTotalForCategory("Home"));
        assertEquals(1000L, manager.calculateTotalForCategory("Car"));
        assertEquals(0L,    manager.calculateTotalForCategory("Food"));
        assertEquals(0L,    manager.calculateTotalForCategory("Sport"));
    }

    // ---------------------------------------------------------------- Task 6a
    // calculateTotalInDollars converts the PLN total to USD using FancyService.
    @Test
    void calculateTotalInDollars_convertsCorrectly() throws ConnectException {
        IExpenseRepository mockRepo = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        // 3 expenses totalling 400 PLN
        when(mockRepo.getExpenses()).thenReturn(expensesWithAmounts(100L, 150L, 150L));

        // Assume 1 USD = 4 PLN, so 400 PLN → 100 USD
        when(mockService.convert(anyDouble(), eq("PLN"), eq("USD")))
                .thenReturn(100.0);

        ExpenseManager manager = new ExpenseManager(mockRepo, mockService);

        assertEquals(100L, manager.calculateTotalInDollars());
    }

    // ---------------------------------------------------------------- Task 6b
    // When FancyService throws ConnectException, calculateTotalInDollars returns -1.
    @Test
    void calculateTotalInDollars_returnsMinusOneOnConnectionFailure() throws ConnectException {
        IExpenseRepository mockRepo = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        when(mockRepo.getExpenses()).thenReturn(expensesWithAmounts(100L, 200L));

        when(mockService.convert(anyDouble(), eq("PLN"), eq("USD")))
                .thenThrow(new ConnectException("NBP unreachable"));

        ExpenseManager manager = new ExpenseManager(mockRepo, mockService);

        assertEquals(-1L, manager.calculateTotalInDollars());
    }

    // ---------------------------------------------------------------- Task 6c
    // thenAnswer: compute return value dynamically based on the first argument.
    @Test
    void calculateTotalInDollars_dynamicConversionWithThenAnswer() throws ConnectException {
        IExpenseRepository mockRepo = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        // 200 + 200 = 400 PLN
        when(mockRepo.getExpenses()).thenReturn(expensesWithAmounts(200L, 200L));

        // thenAnswer: divide the first argument (PLN amount) by 4 to get USD
        when(mockService.convert(anyDouble(), eq("PLN"), eq("USD")))
                .thenAnswer(invocation -> {
                    double plnAmount = invocation.getArgument(0);
                    return plnAmount / 4.0;   // 400 PLN → 100 USD
                });

        ExpenseManager manager = new ExpenseManager(mockRepo, mockService);

        assertEquals(100L, manager.calculateTotalInDollars());
    }
}
