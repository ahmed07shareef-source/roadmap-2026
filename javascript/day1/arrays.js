const marks = [80, 90, 75, 85, 95];

console.log(marks);                          // full array
console.log("First:", marks[0]);             // 80
console.log("Last:", marks[marks.length - 1]); // 95
console.log("Length:", marks.length);        // 5

marks.push(88);   // add at end
marks.pop();      // remove last
marks[1] = 92;    // update second element

console.log(marks); // [80, 92, 75, 85, 95]