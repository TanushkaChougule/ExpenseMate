
// ==========================================
// EXPENSEMATE - COMPLETE JAVASCRIPT
// ==========================================


// ==========================================
// 1. LOGIN FUNCTIONALITY
// ==========================================

const loginForm = document.getElementById("loginForm");

if (loginForm) {

    loginForm.addEventListener("submit", function(event) {

        event.preventDefault();

        const email = document.getElementById("email").value.trim();
        const password = document.getElementById("password").value;
        const loginError = document.getElementById("loginError");

        const correctEmail = "test@example.com";
        const correctPassword = "Test@123";

        if (
            email.toLowerCase() === correctEmail &&
            password === correctPassword
        ) {

            sessionStorage.setItem("isLoggedIn", "true");

            window.location.href = "dashboard.html";

        } else {

            loginError.textContent =
                "Invalid email or password. Please try again.";

        }

    });

}


// ==========================================
// 2. DASHBOARD FUNCTIONALITY
// ==========================================

const transactionForm = document.getElementById("transactionForm");

if (transactionForm) {


    // ======================================
    // 3. CHECK LOGIN STATUS
    // ======================================

    if (sessionStorage.getItem("isLoggedIn") !== "true") {

        window.location.href = "index.html";

    }


    // ======================================
    // 4. SELECT HTML ELEMENTS
    // ======================================

    const titleInput = document.getElementById("title");
    const typeInput = document.getElementById("type");
    const categoryInput = document.getElementById("category");
    const amountInput = document.getElementById("amount");
    const dateInput = document.getElementById("date");

    const transactionList = document.getElementById("transactionList");

    const searchInput = document.getElementById("searchTransaction");
    const filterType = document.getElementById("filterType");
    const filterCategory = document.getElementById("filterCategory");
    const sortOrder = document.getElementById("sortOrder");

    const submitButton = document.getElementById("addTransactionButton");
    const logoutButton = document.getElementById("logoutButton");


    // ======================================
    // 5. LOGOUT FUNCTIONALITY
    // ======================================

    logoutButton.addEventListener("click", function() {

        sessionStorage.removeItem("isLoggedIn");

        window.location.href = "index.html";

    });


    // ======================================
    // 6. INCOME AND EXPENSE CATEGORIES
    // ======================================

    const incomeCategories = [
        "Salary",
        "Freelance",
        "Business",
        "Investment",
        "Gift",
        "Other"
    ];

    const expenseCategories = [
        "Food",
        "Shopping",
        "Travel",
        "Education",
        "Other"
    ];


    // ======================================
    // 7. UPDATE CATEGORY DROPDOWN
    // ======================================

    function updateCategoryOptions(selectedCategory = "") {

        const selectedType = typeInput.value;

        let categories = [];

        if (selectedType === "Income") {

            categories = incomeCategories;

        } else if (selectedType === "Expense") {

            categories = expenseCategories;

        }


        // Clear previous category options

        categoryInput.innerHTML =
            '<option value="">Select Category</option>';


        // Add categories according to transaction type

        categories.forEach(function(category) {

            const option = document.createElement("option");

            option.value = category;

            option.textContent = category;

            categoryInput.appendChild(option);

        });


        // Restore selected category when editing

        categoryInput.value = selectedCategory;

    }


    // Change categories whenever transaction type changes

    typeInput.addEventListener("change", function() {

        updateCategoryOptions();

    });


    // ======================================
    // 8. LOAD TRANSACTIONS FROM LOCALSTORAGE
    // ======================================

    let transactions = [];

    try {

        transactions = JSON.parse(
            localStorage.getItem("transactions")
        ) || [];

        if (!Array.isArray(transactions)) {

            transactions = [];

        }

    } catch (error) {

        transactions = [];

    }


    // Store ID of transaction being edited

    let editingTransactionId = null;


    // ======================================
    // 9. SAVE TRANSACTIONS
    // ======================================

    function saveTransactions() {

        localStorage.setItem(
            "transactions",
            JSON.stringify(transactions)
        );

    }


    // ======================================
    // 10. FORMAT CURRENCY
    // ======================================

    function formatAmount(amount) {

        return Number(amount).toLocaleString("en-IN", {

            style: "currency",

            currency: "INR"

        });

    }


    // ======================================
    // 11. GET TODAY'S DATE
    // ======================================

    function getTodayDate() {

        const today = new Date();

        const year = today.getFullYear();

        const month = String(today.getMonth() + 1).padStart(2, "0");

        const day = String(today.getDate()).padStart(2, "0");

        return `${year}-${month}-${day}`;

    }


    // ======================================
    // 12. UPDATE SUMMARY CARDS
    // ======================================

    function updateSummary() {

        let income = 0;

        let expenses = 0;

        transactions.forEach(function(transaction) {

            if (transaction.type === "Income") {

                income += Number(transaction.amount);

            } else if (transaction.type === "Expense") {

                expenses += Number(transaction.amount);

            }

        });

        const balance = income - expenses;

        document.getElementById("totalIncome").textContent =
            formatAmount(income);

        document.getElementById("totalExpenses").textContent =
            formatAmount(expenses);

        document.getElementById("remainingBalance").textContent =
            formatAmount(balance);

    }


    // ======================================
    // 13. DISPLAY TRANSACTIONS
    // ======================================

    function displayTransactions(list = transactions) {

        transactionList.innerHTML = "";

        if (list.length === 0) {

            const row = document.createElement("tr");

            const cell = document.createElement("td");

            cell.colSpan = 6;

            cell.textContent = "No transactions found.";

            cell.style.textAlign = "center";

            row.appendChild(cell);

            transactionList.appendChild(row);

            return;

        }


        list.forEach(function(transaction) {

            const row = document.createElement("tr");


            // Title

            const titleCell = document.createElement("td");

            titleCell.textContent = transaction.title;


            // Type

            const typeCell = document.createElement("td");

            typeCell.textContent = transaction.type;


            // Category

            const categoryCell = document.createElement("td");

            categoryCell.textContent = transaction.category;


            // Amount

            const amountCell = document.createElement("td");

            amountCell.textContent = formatAmount(transaction.amount);


            // Date

            const dateCell = document.createElement("td");

            dateCell.textContent = transaction.date;


            // Action cell

            const actionCell = document.createElement("td");


            // Edit button

            const editButton = document.createElement("button");

            editButton.textContent = "Edit";

            editButton.type = "button";

            editButton.className = "edit-button";

            editButton.dataset.id = transaction.id;


            // Delete button

            const deleteButton = document.createElement("button");

            deleteButton.textContent = "Delete";

            deleteButton.type = "button";

            deleteButton.className = "delete-button";

            deleteButton.dataset.id = transaction.id;


            actionCell.append(editButton, deleteButton);


            // Add all cells to row

            row.append(
                titleCell,
                typeCell,
                categoryCell,
                amountCell,
                dateCell,
                actionCell
            );


            transactionList.appendChild(row);

        });

    }


    // ======================================
    // 14. SEARCH, FILTER AND SORT
    // ======================================

    function applyFilters() {

        let filteredTransactions = [...transactions];


        // SEARCH BY TITLE

        const searchText = searchInput.value.trim().toLowerCase();

        if (searchText) {

            filteredTransactions = filteredTransactions.filter(
                function(transaction) {

                    return transaction.title
                        .toLowerCase()
                        .includes(searchText);

                }
            );

        }


        // FILTER BY TYPE

        const selectedType = filterType.value;

        if (selectedType) {

            filteredTransactions = filteredTransactions.filter(
                function(transaction) {

                    return transaction.type === selectedType;

                }
            );

        }


        // FILTER BY CATEGORY

        const selectedCategory = filterCategory.value;

        if (selectedCategory) {

            filteredTransactions = filteredTransactions.filter(
                function(transaction) {

                    return transaction.category === selectedCategory;

                }
            );

        }


        // SORT TRANSACTIONS

        const selectedSort = sortOrder.value;

        if (selectedSort === "newest") {

            filteredTransactions.sort(function(a, b) {

                return b.date.localeCompare(a.date);

            });

        } else if (selectedSort === "oldest") {

            filteredTransactions.sort(function(a, b) {

                return a.date.localeCompare(b.date);

            });

        } else if (selectedSort === "highest") {

            filteredTransactions.sort(function(a, b) {

                return Number(b.amount) - Number(a.amount);

            });

        } else if (selectedSort === "lowest") {

            filteredTransactions.sort(function(a, b) {

                return Number(a.amount) - Number(b.amount);

            });

        }


        displayTransactions(filteredTransactions);

    }


    // Search event

    searchInput.addEventListener("input", applyFilters);


    // Type filter event

    filterType.addEventListener("change", applyFilters);


    // Category filter event

    filterCategory.addEventListener("change", applyFilters);


    // Sort event

    sortOrder.addEventListener("change", applyFilters);


    // ======================================
    // 15. ADD OR UPDATE TRANSACTION
    // ======================================

    transactionForm.addEventListener("submit", function(event) {

        event.preventDefault();

        const title = titleInput.value.trim();

        const type = typeInput.value;

        const category = categoryInput.value;

        const amount = Number(amountInput.value);

        const date = dateInput.value;


        // Validate transaction details

        if (
            !title ||
            !type ||
            !category ||
            !date ||
            !Number.isFinite(amount) ||
            amount <= 0
        ) {

            alert("Please enter valid transaction details.");

            return;

        }


        if (editingTransactionId !== null) {


            // UPDATE EXISTING TRANSACTION

            const transaction = transactions.find(
                function(item) {

                    return item.id === editingTransactionId;

                }
            );

            if (transaction) {

                transaction.title = title;

                transaction.type = type;

                transaction.category = category;

                transaction.amount = amount;

                transaction.date = date;

            }

            editingTransactionId = null;

            submitButton.textContent = "Add Transaction";


        } else {


            // ADD NEW TRANSACTION

            const newTransaction = {

                id: Date.now().toString() +
                    Math.random().toString(36).slice(2),

                title: title,

                type: type,

                category: category,

                amount: amount,

                date: date

            };

            transactions.push(newTransaction);

        }


        // SAVE AND UPDATE DASHBOARD

        saveTransactions();

        updateSummary();

        applyFilters();


        // RESET FORM

        transactionForm.reset();

        updateCategoryOptions();

        dateInput.value = getTodayDate();

    });


    // ======================================
    // 16. EDIT AND DELETE TRANSACTIONS
    // ======================================

    transactionList.addEventListener("click", function(event) {

        const transactionId = event.target.dataset.id;


        // EDIT TRANSACTION

        if (event.target.classList.contains("edit-button")) {

            const transaction = transactions.find(
                function(item) {

                    return item.id === transactionId;

                }
            );

            if (transaction) {

                titleInput.value = transaction.title;

                typeInput.value = transaction.type;

                updateCategoryOptions(transaction.category);

                amountInput.value = transaction.amount;

                dateInput.value = transaction.date;

                editingTransactionId = transaction.id;

                submitButton.textContent = "Update Transaction";

                transactionForm.scrollIntoView({

                    behavior: "smooth",

                    block: "center"

                });

            }

        }


        // DELETE TRANSACTION

        if (event.target.classList.contains("delete-button")) {

            const confirmDelete = confirm(
                "Are you sure you want to delete this transaction?"
            );

            if (!confirmDelete) {

                return;

            }


            // Remove selected transaction

            transactions = transactions.filter(
                function(item) {

                    return item.id !== transactionId;

                }
            );


            // Cancel editing if selected transaction is deleted

            if (editingTransactionId === transactionId) {

                editingTransactionId = null;

                transactionForm.reset();

                updateCategoryOptions();

                dateInput.value = getTodayDate();

                submitButton.textContent = "Add Transaction";

            }


            // SAVE AND UPDATE

            saveTransactions();

            updateSummary();

            applyFilters();

        }

    });


    // ======================================
    // 17. SET DEFAULT DATE
    // ======================================

    dateInput.value = getTodayDate();


    // ======================================
    // 18. INITIAL DASHBOARD DISPLAY
    // ======================================

    updateCategoryOptions();

    updateSummary();

    applyFilters();

}
