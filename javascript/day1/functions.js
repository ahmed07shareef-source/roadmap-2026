function calculateTotal(a, b, c) {
    return a + b + c;
}

function calculateAverage(a, b, c) {
    return (a + b + c) / 3;
}

const total = calculateTotal(80, 90, 70);
const average = calculateAverage(80, 90, 70);

console.log("Total Marks:", total);     // 240
console.log("Average Marks:", average); // 80