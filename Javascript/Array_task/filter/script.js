let numbers = [];

let evenNumbers = [];
let oddNumbers = [];

// Add Number
function addNumber() {

    let num = document.getElementById("numInput").value;

    if (num === "" || !Number.isInteger(Number(num))) {

        document.getElementById("message").innerHTML =
            "Please enter a valid whole number.";

    }
    else {

        numbers.push(Number(num));

        document.getElementById("numInput").value = "";

        document.getElementById("message").innerHTML = "";

        displayOriginal();
    }
}

// Display Original Array
function displayOriginal() {

    let output = "";

    numbers.forEach(function(value) {

        output += "<span class='item'>" + value + "</span>";

    });

    document.getElementById("original").innerHTML = output;
}

// Show Even Numbers
function showEven() {

    evenNumbers = numbers.filter(function(value) {

        return value % 2 === 0;

    });

    let output = "";

    evenNumbers.forEach(function(value) {

        output += "<span class='item'>" + value + "</span>";

    });

    document.getElementById("even").innerHTML = output;
}

// Show Odd Numbers
function showOdd() {

    oddNumbers = numbers.filter(function(value) {

        return value % 2 !== 0;

    });

    let output = "";

    oddNumbers.forEach(function(value) {

        output += "<span class='item'>" + value + "</span>";

    });

    document.getElementById("odd").innerHTML = output;
}

// Clear All Arrays
function clearArray() {

    numbers = [];

    evenNumbers = [];

    oddNumbers = [];

    document.getElementById("original").innerHTML = "";

    document.getElementById("even").innerHTML = "";

    document.getElementById("odd").innerHTML = "";

    document.getElementById("message").innerHTML = "";

}