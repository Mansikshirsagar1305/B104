// Create Array
let marks = [];

// Add Marks
function addMark() {

    let mark = document.getElementById("markInput").value;

    if (mark === "" || Number(mark) < 0 || Number(mark) > 100) {

        alert("Please enter marks between 0 and 100");

    }
    else {

        marks.push(Number(mark));

        document.getElementById("markInput").value = "";

        displayMarks();

    }
}

// Display Marks
function displayMarks() {

    let output = "";

    marks.forEach(function(value) {

        output += "<span class='item'>" + value + "</span>";

    });

    document.getElementById("marks").innerHTML =
    "Student Marks: " + output;

}

// Calculate Results
function calculate() {

    if (marks.length === 0) {

        alert("Please add marks first");
        return;

    }

    // Total Marks
    let total = marks.reduce(function(sum, value) {

        return sum + value;

    }, 0);

    // Average Marks
    let average = total / marks.length;

    // Highest Marks
    let highest = Math.max(...marks);

    // Lowest Marks
    let lowest = Math.min(...marks);

    document.getElementById("result").innerHTML =

        "Total Marks: " + total + "<br>" +

        "Average Marks: " + average.toFixed(2) + "<br>" +

        "Highest Mark: " + highest + "<br>" +

        "Lowest Mark: " + lowest;

}

// Reset
function reset() {

    marks = [];

    document.getElementById("marks").innerHTML = "";

    document.getElementById("result").innerHTML = "";

    document.getElementById("markInput").value = "";

}