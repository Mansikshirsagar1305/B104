
const readline = require("readline");

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question("Enter a sentence: ", function(str) {

    let characters = 0;
    let vowels = 0;
    let consonants = 0;
    let spaces = 0;

    // Count characters, vowels, consonants and spaces
    for (let i = 0; i < str.length; i++) {

        let ch = str[i].toLowerCase();

        if (ch === " ") {
            spaces++;
        }
        else if (ch >= 'a' && ch <= 'z') {
            characters++;

            if ("aeiou".includes(ch)) {
                vowels++;
            }
            else {
                consonants++;
            }
        }
        else {
            characters++;
        }
    }

    // Reverse the sentence
    let reverse = "";

    for (let i = str.length - 1; i >= 0; i--) {
        reverse = reverse + str[i];
    }

    // Find the longest word
    let words = str.split(" ");
    let longest = "";

    for (let i = 0; i < words.length; i++) {

        if (words[i].length > longest.length) {
            longest = words[i];
        }
    }

    // Display results
    console.log("\n----- WORD ANALYZER -----");
    console.log("Total Characters (excluding spaces): " + characters);
    console.log("Number of Vowels: " + vowels);
    console.log("Number of Consonants: " + consonants);
    console.log("Number of Spaces: " + spaces);
    console.log("Reverse Sentence: " + reverse);
    console.log("Longest Word: " + longest);

    rl.close();
});
