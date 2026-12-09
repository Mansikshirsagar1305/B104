
const readline = require("readline");

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question("Enter your username: ", function(username) {

    let errors = [];

    // 1. Minimum 5 characters
    if (username.length < 5) {
        errors.push("Username must contain at least 5 characters.");
    }

    // 2. Username must not contain spaces
    if (username.includes(" ")) {
        errors.push("Username must not contain spaces.");
    }

    // 3. Username must start with an alphabet
    let firstChar = username[0];

    if (!((firstChar >= 'A' && firstChar <= 'Z') ||
          (firstChar >= 'a' && firstChar <= 'z'))) {
        errors.push("Username must start with an alphabet.");
    }

    // 4. Username must contain at least one number
    let hasNumber = false;

    for (let i = 0; i < username.length; i++) {
        if (username[i] >= '0' && username[i] <= '9') {
            hasNumber = true;
            break;
        }
    }

    if (!hasNumber) {
        errors.push("Username must contain at least one number.");
    }

    // 5. Username must not end with a number
    let lastChar = username[username.length - 1];

    if (lastChar >= '0' && lastChar <= '9') {
        errors.push("Username must not end with a number.");
    }

    // Display result
    if (errors.length === 0) {
        console.log("\nValid Username!");
    }
    else {
        console.log("\nInvalid Username!");

        for (let i = 0; i < errors.length; i++) {
            console.log((i + 1) + ". " + errors[i]);
        }
    }

    rl.close();
});
