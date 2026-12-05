console.log("UPDATED DASHBOARD JS LOADED");
// ================================================
// CHECK LOGIN
// ================================================

// TEMPORARY TEST: Skip the old localStorage login redirects
let user = JSON.parse(localStorage.getItem("expenseUser") || "null");

if (!user || localStorage.getItem("isLoggedIn") !== "true") {
    window.location.replace("/login");
}

// ================================================
// MAKE SURE DATA EXISTS
// ================================================

user.income = Number(user.income || 0);
user.expense = Number(user.expense || 0);
user.savings = Number(user.savings || 0);
user.balance = Number(user.balance || 0);

if (!Array.isArray(user.transactions)) {
    user.transactions = [];
}


// ================================================
// ELEMENTS
// ================================================

const userName =
    document.getElementById("userName");

const balanceElement =
    document.getElementById("balance");

const currentBalanceElement =
    document.getElementById("currentBalance");

const incomeElement =
    document.getElementById("income");

const expenseElement =
    document.getElementById("expense");

const savingsElement =
    document.getElementById("savings");

const transactionList =
    document.getElementById("transactionList");

const totalSpent =
    document.getElementById("totalSpent");


// ================================================
// USER NAME
// ================================================

userName.textContent = user.fullName;


// ================================================
// MONEY FORMAT
// ================================================

function money(amount) {

    return "₹" + Number(amount).toLocaleString("en-IN");

}

async function loadDashboard() {
    try {
        const response = await fetch(
            `http://localhost:8081/api/dashboard/${user.id}`
        );

        if (!response.ok) {
            throw new Error("Could not load dashboard data");
        }

        const data = await response.json();

        user.income = Number(data.totalIncome);
        user.expense = Number(data.totalExpenses);
        user.balance = Number(data.balance);
        user.savings = user.balance;

        user.transactions = data.recentTransactions.map(t => ({
            id: t.id,
            transactionDate: t.transactionDate,
            type: t.category.type.toLowerCase(),
            category: t.category.name,
            amount: Number(t.amount),
            description: t.description,
            date: new Date(
                t.transactionDate + "T00:00:00"
            ).toLocaleDateString("en-GB")
        }));
        updateDashboard();

    } catch (error) {
        console.error("Dashboard error:", error);
        alert("Unable to load dashboard data.");
    }
}


// ================================================
// MODAL
// ================================================

const modal =
    document.getElementById("transactionModal");

const modalTitle =
    document.getElementById("modalTitle");

const category =
    document.getElementById("category");

const incomeCategory =
    document.getElementById("incomeCategory");

const amount =
    document.getElementById("amount");

const description =
    document.getElementById("description");

const saveTransaction =
    document.getElementById("saveTransaction");


// ================================================
// TRANSACTION TYPE
// ================================================

let transactionType = "expense";
let editingTransactionId = null;

// ================================================
// OPEN EXPENSE
// ================================================

function openExpenseModal() {
    editingTransactionId = null;
    transactionType = "expense";

    modalTitle.textContent = "Add Expense";

    category.classList.remove("hidden");

    incomeCategory.classList.add("hidden");

    saveTransaction.textContent = "Add Expense";

    clearForm();

    modal.classList.add("show");
}
function openEditModal(transaction) {

    editingTransactionId = transaction.id;
    transactionType = transaction.type;

    modalTitle.textContent = "Edit Transaction";

    if (transaction.type === "expense") {
        category.classList.remove("hidden");
        incomeCategory.classList.add("hidden");
        category.value = transaction.category;
    } else {
        incomeCategory.classList.remove("hidden");
        category.classList.add("hidden");
        incomeCategory.value = transaction.category;
    }

    amount.value = transaction.amount;
    description.value = transaction.description;

    saveTransaction.textContent = "Update Transaction";

    modal.classList.add("show");
}

// ================================================
// OPEN INCOME
// ================================================

function openIncomeModal() {

    transactionType = "income";

    modalTitle.textContent = "Add Income";

    category.classList.add("hidden");

    incomeCategory.classList.remove("hidden");

    saveTransaction.textContent = "Add Income";

    clearForm();

    modal.classList.add("show");
}


// ================================================
// CLEAR FORM
// ================================================

function clearForm() {

    category.value = "";

    incomeCategory.value = "";

    amount.value = "";

    description.value = "";

}


// ================================================
// CLOSE MODAL
// ================================================

document
    .getElementById("closeModal")
    .addEventListener("click", function () {
        modal.classList.remove("show");
        editingTransactionId = null;
        clearForm();
    });


// ================================================
// CLICK OUTSIDE MODAL
// ================================================

modal.addEventListener("click", function(event) {

    if (event.target === modal) {

        modal.classList.remove("show");

    }

});


// ================================================
// EXPENSE BUTTONS
// ================================================

document
    .getElementById("addExpenseButton")
    .addEventListener("click", openExpenseModal);


document
    .getElementById("addExpenseButton2")
    .addEventListener("click", openExpenseModal);


// ================================================
// INCOME BUTTON
// ================================================

document
    .getElementById("addIncomeButton")
    .addEventListener("click", openIncomeModal);



// ================================================
// SAVE TRANSACTION TO DATABASE
// ================================================

saveTransaction.addEventListener("click", async function () {

    let selectedCategory;

    if (transactionType === "expense") {
        selectedCategory = category.value;
    } else {
        selectedCategory = incomeCategory.value;
    }

    const enteredAmount = Number(amount.value);

    let enteredDescription = description.value.trim();

    if (!selectedCategory) {
        alert("Please select a category.");
        return;
    }

    if (!enteredAmount || enteredAmount <= 0) {
        alert("Please enter a valid amount.");
        return;
    }

    if (enteredDescription === "") {
        enteredDescription = selectedCategory;
    }

    const categoryIds = {
        "Food": 1,
        "Salary": 2,
        "Shopping": 3,
        "Travel": 4,
        "Bills": 5,
        "Freelance": 6,
        "Business": 7,
        "Other Income": 8
    };

    const transaction = {
        user: {
            id: user.id
        },
        category: {
            id: categoryIds[selectedCategory]
        },
        amount: enteredAmount,
        description: enteredDescription,
        transactionDate: new Date().toISOString().split("T")[0]
    };

    try {
        const response = await fetch(
            editingTransactionId
                ? `http://localhost:8081/api/transactions/${editingTransactionId}`
                : "http://localhost:8081/api/transactions",
            {
                method: editingTransactionId ? "PUT" : "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(transaction)
            }
        );

        if (!response.ok) {
            throw new Error("Could not save transaction.");
        }

        modal.classList.remove("show");

        editingTransactionId = null;

        await loadDashboard();

        alert("Transaction saved successfully!");

    } catch (error) {
        console.error("Save transaction error:", error);
        alert("Unable to save transaction. Please try again.");
    }
});



// ================================================
// UPDATE DASHBOARD
// ================================================

function updateDashboard() {

    // Income
    incomeElement.textContent =
        money(user.income);


    // Expense
    expenseElement.textContent =
        money(user.expense);


    // Savings
    savingsElement.textContent =
        money(user.savings);


    // Balance
    balanceElement.textContent =
        money(user.balance);


    // Top Balance Card
    currentBalanceElement.textContent =
        money(user.balance);


    // Total Spending
    totalSpent.textContent =
        money(user.expense);


    // Recent transactions
    showTransactions();


    // Category percentages
    updateCategories();

}


// ================================================
// SHOW RECENT TRANSACTIONS
// ================================================

function showTransactions() {

    transactionList.innerHTML = "";


    // No transactions
    if (user.transactions.length === 0) {

        transactionList.innerHTML = `
            <div class="empty-message">
                No transactions yet.
            </div>
        `;

        return;
    }


    // Latest 5
    const recentTransactions =
        user.transactions.slice(0, 5);


    recentTransactions.forEach(
        function(transaction) {

            const item =
                document.createElement("div");

            item.className =
                "transaction-item";


            // ====================================
            // ICON
            // ====================================

            let icon = "💰";


            if (transaction.category === "Food") {
                icon = "🍴";
            }

            else if (
                transaction.category === "Shopping"
            ) {
                icon = "🛍";
            }

            else if (
                transaction.category === "Travel"
            ) {
                icon = "✈";
            }

            else if (
                transaction.category === "Bills"
            ) {
                icon = "📄";
            }

            else if (
                transaction.category === "Salary"
            ) {
                icon = "💼";
            }

            else if (
                transaction.category === "Freelance"
            ) {
                icon = "💻";
            }

            else if (
                transaction.category === "Business"
            ) {
                icon = "🏢";
            }


            // ====================================
            // TYPE
            // ====================================

            const isIncome =
                transaction.type === "income";


            const amountClass =
                isIncome
                    ? "income-amount"
                    : "expense-amount";


            const sign =
                isIncome
                    ? "+"
                    : "-";


            // ====================================
            // HTML
            // ====================================

            item.innerHTML = `

                <div class="transaction-left">

                    <div class="transaction-icon">
                        ${icon}
                    </div>

                    <div>

                        <div class="transaction-name">
                            ${transaction.category}
                        </div>

                        <div class="transaction-date">
                            ${transaction.date}
                            -
                            ${transaction.description}
                        </div>

                    </div>

                </div>


                <div class="transaction-right">

    <div class="${amountClass}">
        ${sign}
        ${money(transaction.amount)}
    </div>

    <button class="edit-transaction"
        data-id="${transaction.id}">
    Edit
</button>

<button class="delete-transaction"
        data-id="${transaction.id}">
    Delete
</button>

</div>
            `;


            transactionList.appendChild(item);
            const editButton = item.querySelector(".edit-transaction");

            editButton.addEventListener("click", function() {
                openEditModal(transaction);
            });
            const deleteButton = item.querySelector(".delete-transaction");

            deleteButton.addEventListener("click", async function() {

                if (!confirm("Are you sure you want to delete this transaction?")) {
                    return;
                }

                try {
                    const response = await fetch(
                        `http://localhost:8081/api/transactions/${transaction.id}`,
                        { method: "DELETE" }
                    );

                    if (!response.ok) {
                        throw new Error("Could not delete transaction.");
                    }

                    await loadDashboard();
                    alert("Transaction deleted successfully!");

                } catch (error) {
                    console.error("Delete error:", error);
                    alert("Unable to delete transaction.");
                }

            });
        }
    );

}


// ================================================
// CATEGORY PERCENTAGE
// ================================================

function updateCategories() {

    const expenses =
        user.transactions.filter(
            function(transaction) {

                return transaction.type === "expense";

            }
        );


    const total =
        expenses.reduce(
            function(sum, transaction) {

                return sum +
                    Number(transaction.amount);

            },
            0
        );


    function getPercentage(categoryName) {

        if (total === 0) {
            return "0%";
        }


        const categoryAmount =
            expenses
                .filter(
                    function(transaction) {

                        return transaction.category
                            === categoryName;

                    }
                )
                .reduce(
                    function(sum, transaction) {

                        return sum +
                            Number(transaction.amount);

                    },
                    0
                );


        return Math.round(
            (categoryAmount / total) * 100
        ) + "%";

    }


    document.getElementById(
        "foodPercent"
    ).textContent =
        getPercentage("Food");


    document.getElementById(
        "shoppingPercent"
    ).textContent =
        getPercentage("Shopping");


    document.getElementById(
        "travelPercent"
    ).textContent =
        getPercentage("Travel");


    document.getElementById(
        "billsPercent"
    ).textContent =
        getPercentage("Bills");
    const foodAmount = expenses
        .filter(t => t.category === "Food")
        .reduce((sum, t) => sum + Number(t.amount), 0);

    const shoppingAmount = expenses
        .filter(t => t.category === "Shopping")
        .reduce((sum, t) => sum + Number(t.amount), 0);

    const travelAmount = expenses
        .filter(t => t.category === "Travel")
        .reduce((sum, t) => sum + Number(t.amount), 0);

    const billsAmount = expenses
        .filter(t => t.category === "Bills")
        .reduce((sum, t) => sum + Number(t.amount), 0);

    const foodEnd = total === 0 ? 0 : foodAmount / total * 100;
    const shoppingEnd = total === 0 ? 0 : (foodAmount + shoppingAmount) / total * 100;
    const travelEnd = total === 0 ? 0 : (foodAmount + shoppingAmount + travelAmount) / total * 100;

    document.querySelector(".donut").style.background =
        total === 0
            ? "#252b3b"
            : `conic-gradient(
            #188cff 0% ${foodEnd}%,
            #7845ed ${foodEnd}% ${shoppingEnd}%,
            #35c5b0 ${shoppingEnd}% ${travelEnd}%,
            #f4b83f ${travelEnd}% 100%
        )`;
}


// ================================================
// LOGOUT
// ================================================

document
    .getElementById("logoutButton")
    .addEventListener("click", function() {

        localStorage.removeItem("isLoggedIn");
        localStorage.removeItem("expenseUser");

        window.location.replace("/login");

    });


// ================================================
// INITIAL LOAD
// ================================================

loadDashboard();