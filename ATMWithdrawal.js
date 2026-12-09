
const readline = require("readline");

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

function input(question) {
    return new Promise(resolve => {
        rl.question(question, resolve);
    });
}

async function ATM() {

    let balance = 10000;
    let choice;

    do {
        console.log("\n===== ATM MENU =====");
        console.log("1. Check Balance");
        console.log("2. Deposit Money");
        console.log("3. Withdraw Money");
        console.log("4. Exit");

        choice = Number(await input("Enter your choice: "));

        switch (choice) {

            case 1:
                console.log("Available Balance: Rs. " + balance);
                break;

            case 2:
                let deposit = Number(await input("Enter deposit amount: "));

                if (deposit > 0) {
                    balance = balance + deposit;
                    console.log("Money deposited successfully!");
                    console.log("New Balance: Rs. " + balance);
                }
                else {
                    console.log("Deposit amount must be greater than zero!");
                }
                break;

            case 3:
                let withdraw = Number(await input("Enter withdrawal amount: "));

                if (withdraw <= 0) {
                    console.log("Please enter a valid amount!");
                }
                else if (withdraw % 100 !== 0) {
                    console.log("Amount must be a multiple of 100!");
                }
                else if (withdraw > balance) {
                    console.log("Insufficient balance!");
                }
                else {
                    balance = balance - withdraw;
                    console.log("Withdrawal successful!");
                    console.log("Remaining Balance: Rs. " + balance);
                }
                break;

            case 4:
                console.log("Thank you for using ATM!");
                break;

            default:
                console.log("Invalid choice! Please try again.");
        }

    } while (choice !== 4);

    rl.close();
}

ATM();
