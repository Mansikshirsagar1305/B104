
const readline = require("readline");

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question("Enter electricity units consumed: ", function(input) {

    let units = Number(input);

    let bill = 0;
    let surcharge = 0;

    if (units < 0 || !Number.isFinite(units)) {
        console.log("Please enter valid units.");
    }
    else {

        // Calculate electricity bill
        if (units <= 100) {
            bill = units * 2;
        }
        else if (units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
        }
        else {
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
        }

        // Calculate 5% surcharge
        if (bill > 1000) {
            surcharge = bill * 0.05;
        }

        let finalBill = bill + surcharge;

        // Display bill details
        console.log("\n----- ELECTRICITY BILL -----");
        console.log("Units Consumed: " + units);
        console.log("Electricity Charges: Rs. " + bill);
        console.log("Surcharge: Rs. " + surcharge);
        console.log("Final Bill Amount: Rs. " + finalBill);
    }

    rl.close();
});
