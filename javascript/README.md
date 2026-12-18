# JavaScript Notes

## Day 1: Basics, variables, functions, arrays

### What JavaScript is
- A high-level, dynamically typed language used for frontend (browsers) and backend (Node.js).
- Java and JavaScript are unrelated. Java is statically typed and class-based. JavaScript is dynamically typed and prototype-based.

### Node.js
- A JavaScript runtime that runs JS outside the browser (built on the V8 engine). Provides APIs for files, networking, servers.
- Run a file with `node filename.js`.

### Variables
| Feature | var | let | const |
|---------|-----|-----|-------|
| Reassign | yes | yes | no |
| Redeclare in same scope | yes | no | no |
| Scope | function | block | block |
| Must initialise | no | no | yes |

- `const` stops reassignment, not mutation. An object or array declared with `const` can still change inside.
- Prefer `const` by default, `let` when reassignment is needed.

### Equality and values
- `==` compares values with type conversion. `===` compares value and type. Prefer `===`.
- `undefined`: declared but not assigned. `null`: intentionally empty.
- `typeof null` returns "object" (a historical quirk).

### Functions
- Declaration, expression, arrow function, default parameters.
- `return` sends a value back. `console.log` only prints.
- A function with no return gives `undefined`.

### Arrays
- Zero-based index. Last index is `length - 1`.
- `push` (add end), `pop` (remove end), `unshift` (add start), `shift` (remove start).

### Practicals
- `day1/studentProfile.js`, `variableExperiment.js`, `functions.js`, `evenOdd.js`, `calculator.js`, `arrays.js`, `fruits.js`, `studentResult.js`

### Mistakes and learning
- Thought `const` makes an object fixed. It only fixes the reference.
- Mixed up `undefined` and `null`.
- Forgot to call the functions after writing them (nothing printed).

### Next
- Loops, array traversal, `map`, `filter`, `reduce`.
