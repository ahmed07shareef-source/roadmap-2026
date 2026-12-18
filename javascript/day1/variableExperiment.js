// var allows redeclaration in the same scope
var fruit = "Mango";
var fruit = "Strawberry";
console.log(fruit); // Strawberry

// let allows reassignment (but not redeclaration in the same scope)
let age = 18;
age = 19;
console.log(age); // 19

// const cannot be reassigned
const ID = 101;
console.log(ID); // 101

// This throws a TypeError, so it is wrapped in try/catch to let the file keep running
try {
    ID = 102;
} catch (error) {
    console.log(error.message); // Assignment to constant variable.
}