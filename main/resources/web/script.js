const board = document.getElementById("board");
const currentNumber = document.getElementById("current-number");
const totalNumber = document.getElementById("total-number");
const prevButton = document.getElementById("prev");
const nextButton = document.getElementById("next");
const jumpForm = document.getElementById("jump-form");
const solutionInput = document.getElementById("solution-input");
const jumpButton = document.getElementById("jump");

let currentIndex = 0;

/** 0から始まるインデックスで解を指定し、盤面を置き換える。 */
function displaySolution(index) {
    if (!Number.isInteger(index) || index < 0 || index >= solutions.length) {
        return;
    }

    const cells = document.createDocumentFragment();
    for (const piece of solutions[index]) {
        const cell = document.createElement("div");
        cell.classList.add("cell", piece);
        cell.textContent = piece;
        cells.appendChild(cell);
    }

    board.replaceChildren(cells);
    currentIndex = index;
    currentNumber.textContent = currentIndex + 1;
    solutionInput.value = currentIndex + 1;
    updateControls();
}

function updateControls() {
    const isEmpty = solutions.length === 0;
    const isLast = currentIndex >= solutions.length - 1;

    prevButton.disabled = isEmpty || currentIndex === 0;
    nextButton.disabled = isLast;
    solutionInput.disabled = isEmpty;
    jumpButton.disabled = isEmpty;
}

prevButton.addEventListener("click", () => displaySolution(currentIndex - 1));
nextButton.addEventListener("click", () => displaySolution(currentIndex + 1));

jumpForm.addEventListener("submit", (event) => {
    event.preventDefault();
    if (solutionInput.validity.valid) {
        displaySolution(solutionInput.valueAsNumber - 1);
    }
});

totalNumber.textContent = solutions.length;
solutionInput.max = solutions.length;
if (solutions.length === 0) {
    currentNumber.textContent = 0;
    updateControls();
} else {
    displaySolution(currentIndex);
}
