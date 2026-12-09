
const readline = require("readline");

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question("Enter a number: ", function(input) {

    let n = Number(input);

    if (!Number.isInteger(n) || n <= 0) {
        console.log("Please enter a valid positive integer.");
    }
    else {

        console.log("\nForward Pattern:");

        // Forward Pattern
        for (let i = 1; i <= n; i++) {

            let pattern = "";

            for (let j = 1; j <= i; j++) {
                pattern = pattern + j;
            }

            console.log(pattern);
        }

        console.log("\nReverse Pattern:");

        // Reverse Pattern
        for (let i = n; i >= 1; i--) {

            let pattern = "";

            for (let j = 1; j <= i; j++) {
                pattern = pattern + j;
            }

            console.log(pattern);
        }
    }

    rl.close();
});
