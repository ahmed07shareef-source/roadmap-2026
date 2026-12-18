const studentName = "Ahmed";
const marks = [80, 90, 75, 85, 70];

// Calculate total marks
function calculateTotal(marks) {
    let total = 0;

    for (let mark of marks) {
        total += mark;
    }

    return total;
}

// Calculate average marks
function calculateAverage(marks) {
    let total = calculateTotal(marks);
    return total / marks.length;
}

// Check pass or fail
function checkResult(average) {
    if (average >= 40) {
        return "Pass";
    } else {
        return "Fail";
    }
}

// Function calls
const total = calculateTotal(marks);
const average = calculateAverage(marks);
const result = checkResult(average);

// Display student details
console.log("Student:", studentName);
console.log("Total:", total);
console.log("Average:", average);
console.log("Result:", result);