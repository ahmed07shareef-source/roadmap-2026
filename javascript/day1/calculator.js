const add = (a, b) => a + b;
const sub = (a, b) => a - b;
const mul = (a, b) => a * b;
const div = (a, b) => {
    if (b === 0) {
        return "Cannot divide by zero";
    }
    return a / b;
};

console.log("Addition:", add(20, 5));       // 25
console.log("Subtraction:", sub(20, 5));    // 15
console.log("Multiplication:", mul(20, 5)); // 100
console.log("Division:", div(20, 5));       // 4
console.log("Division by zero:", div(20, 0));