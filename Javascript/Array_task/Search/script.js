// Predefined Array
let cars = ["BMW", "Audi", "Tata", "Honda", "Toyota"];

// Display Array
function displayArray(searchValue = "") {

    let output = "";

    cars.forEach(function(car) {

        if (car.toLowerCase() === searchValue.toLowerCase()) {

            output += "<span class='item found'>" + car + "</span>";

        }
        else {

            output += "<span class='item'>" + car + "</span>";

        }

    });

    document.getElementById("result").innerHTML = output;
}

// Search Function
function searchArray() {

    let searchValue = document.getElementById("searchInput").value.trim();

    if (searchValue === "") {

        document.getElementById("message").innerHTML =
        "Please enter a value.";

        displayArray();

        return;
    }

    let index = cars.findIndex(function(car) {

        return car.toLowerCase() === searchValue.toLowerCase();

    });

    if (index !== -1) {

        document.getElementById("message").innerHTML =
        "Element Found at Position: " + (index + 1);

        displayArray(searchValue);

    }
    else {

        document.getElementById("message").innerHTML =
        "Not Found!";

        displayArray();

    }

}

// Initial Display
displayArray();