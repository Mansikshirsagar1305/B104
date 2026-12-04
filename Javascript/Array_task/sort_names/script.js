let names = ["Gaurav", "Kajal", "Maithili", "Anushka", "Vishwas"];

// Display Names
function displayNames() {
    let output = "<ul>";

    names.forEach(function(name) {
        output += "<li>" + name + "</li>";
    });

    output += "</ul>";

    document.getElementById("result").innerHTML = output;
}

// Add Name
function addName() {
    let name = document.getElementById("nameInput").value;

    if (name == "") {
        alert("Please enter a name");
    }
    else {
        names.push(name);

        document.getElementById("nameInput").value = "";

        displayNames();
    }
}

// Sort Names
function sortNames() {
    names.sort(function(a, b) {
        return a.localeCompare(b);
    });

    displayNames();
}

// Reset Names
function resetNames() {
    names = [];

    displayNames();
}

// Initial Display
displayNames();