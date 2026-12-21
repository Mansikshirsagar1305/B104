
let ToDo = [];

const todoinput = document.querySelector("#taskInput");
const addtask = document.querySelector("#addtask");
const cleartask = document.querySelector("#clear");
const listOfDoElement = document.querySelector("#taskList");

// Add new task
function addnewtask() {

    let tasktitle = todoinput.value.trim();

    if (tasktitle === "") {
        alert("Please enter a task");
        return;
    }

    ToDo.push(tasktitle);

    console.log(ToDo);

    todoinput.value = "";

    renderToDo();
}

// Add button event
addtask.addEventListener("click", addnewtask);

// Clear all tasks
cleartask.addEventListener("click", () => {

    ToDo = [];

    renderToDo();

});

// Display tasks
function renderToDo() {

    if (ToDo.length === 0) {

        listOfDoElement.textContent = "No Task Available";

    } else {

        listOfDoElement.innerHTML = ToDo.map((task, index) => `
            <li class="list-group-item">

                <i>${task}</i>

                <button class="btn btn-danger"
                onclick="deleteToDo(${index})">

                    Delete

                </button>

            </li>
        `).join("");

    }
}

// Delete task
function deleteToDo(index) {

    ToDo.splice(index, 1);

    renderToDo();

}

// Initial display
renderToDo();
