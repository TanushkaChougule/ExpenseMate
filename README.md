## Automation & QA Status

The current TestNG 7.9.0 suite (`ExpenseMate Automation Suite`) runs **13 tests** with  **11 Pass / 2 Fail / 0 Skip** outcome to demonstrate defect detection against `Website/script.js`:

- **Passing (11):** Launch, Valid/Invalid Login, Dashboard Access, Logout, seeded Expense display, Edit Transaction, Delete Transaction, Filter by Type, Sort by Highest Amount, and Summary Calculations.
- **Failing (2):** `TransactionTest.addIncomeTest` and `SearchFilterTest.searchTransactionTest`.

### Known Bugs (Intentional for QA Demo)
- **BUG-01 — New transactions not saved (`Website/script.js`, Section 15):** Submitting the Add Transaction form does not push `newTransaction` into `transactions` or `localStorage`, causing `addIncomeTest` to fail.
- **BUG-02 — Search checks category instead of title (`Website/script.js`, Section 14):** `applyFilters()` matches `searchText` against `transaction.category` instead of `transaction.title`, causing `searchTransactionTest` to fail.

For full test cases, charts, and bug details, see `ExpenseMate_QA_Report.xlsx`.


Author-Tanushka Chougule.
