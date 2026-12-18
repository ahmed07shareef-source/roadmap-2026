function checkEvenOdd(number) {
    if (number % 2 === 0) {
        return "Even";
    } else {
        return "Odd";
    }
}

console.log(checkEvenOdd(10)); // Even
console.log(checkEvenOdd(15)); // Odd
console.log(checkEvenOdd(22)); // Even