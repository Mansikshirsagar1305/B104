// Create an empty array
let tasks = [];

// Add Task
function addTask() {

    let task = document.getElementById("taskInput").value;

    if (task === "") {

        alert("Please enter a task");

    }
    else {

        tasks.push(task);

        document.getElementById("taskInput").value = "";

        displayTasks();

    }
}

// Display Tasks
function displayTasks() {

    let output = "";

    tasks.forEach(function(task, index) {

        output += "<li>" + task +

        "<button class='delete' onclick='deleteTask(" + index + ")'>Delete</button></li>";

    });

    document.getElementById("taskList").innerHTML = output;

}

// Delete Task
function deleteTask(index) {

    tasks.splice(index, 1);

    displayTasks();

}

// Clear All Tasks
function clearAll() {

    tasks = [];

    displayTasks();

}