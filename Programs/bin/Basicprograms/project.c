#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include <ctype.h>

#define SIZE 10
#define MAX_WORDS 10

struct Word {
    char clue[200];
    char answer[20];
    int row;
    int col;
    char direction; // 'H' = Horizontal, 'V' = Vertical
};

void initializeGrid(char grid[SIZE][SIZE]) {
    for (int i = 0; i < SIZE; i++) {
        for (int j = 0; j < SIZE; j++) {
            grid[i][j] = '#'; // # means blank cell
        }
    }
}

void printGrid(char grid[SIZE][SIZE]) {
    printf("\n=============================\n");
    printf("      CROSSWORD PUZZLE\n");
    printf("=============================\n\n");

    for (int i = 0; i < SIZE; i++) {
        printf(" ");
        for (int j = 0; j < SIZE; j++) {
            printf("%c ", grid[i][j]);
        }
        printf("\n");
    }
    printf("\n");
}

void fillWord(char grid[SIZE][SIZE], struct Word w, char *word) {
    int len = strlen(word);
    for (int i = 0; i < len; i++) {
        if (w.direction == 'H')
            grid[w.row][w.col + i] = toupper(word[i]);
        else
            grid[w.row + i][w.col] = toupper(word[i]);
    }
}

void displayInstructions() {
    printf("\n===== INSTRUCTIONS =====\n");
    printf("1. This is a crossword puzzle with clues provided.\n");
    printf("2. Some words are placed horizontally (H) and others vertically (V).\n");
    printf("3. Enter your answers carefully (no spaces, case-insensitive).\n");
    printf("4. Each correct answer earns you 1 point.\n");
    printf("5. At the end, your total score will be displayed.\n");
    printf("=========================\n\n");
}

void playGame() {
    char grid[SIZE][SIZE];
    initializeGrid(grid);

    struct Word words[MAX_WORDS] = {
        {"1. A programming language known for its simplicity (H)", "PYTHON", 0, 1, 'H'},
        {"2. A markup language for creating web pages (H)", "HTML", 2, 2, 'H'},
        {"3. Device used to input text (V)", "KEYBOARD", 0, 5, 'V'},
        {"4. Short form of Artificial Intelligence (H)", "AI", 5, 1, 'H'},
        {"5. Most popular search engine (V)", "GOOGLE", 1, 9, 'V'},
        {"6. Opposite of HOT (H)", "COLD", 7, 0, 'H'},
        {"7. Portable computer (H)", "LAPTOP", 9, 2, 'H'}
    };

    int totalWords = 7;
    int score = 0;
    char userAnswer[20];

    printf("\nLet's start the Crossword Puzzle Game!\n");
    printGrid(grid);

    for (int i = 0; i < totalWords; i++) {
        printf("%s\n", words[i].clue);
        printf("Enter your answer: ");
        scanf("%s", userAnswer);

        if (strcasecmp(userAnswer, words[i].answer) == 0) {
            printf("✅ Correct!\n");
            fillWord(grid, words[i], userAnswer);
            score++;
        } else {
            printf("❌ Wrong! The correct answer was: %s\n", words[i].answer);
        }
        printGrid(grid);
    }

    printf("\n===================================\n");
    printf("Game Over! Your Final Score: %d/%d\n", score, totalWords);
    printf("===================================\n");

    printf("\nCompleted Crossword Puzzle:\n");
    printGrid(grid);
    printf("Thank you for playing!\n\n");
}

int main() {
    int choice;

    while (1) {
        printf("==================================\n");
        printf("     CROSSWORD PUZZLE GAME\n");
        printf("==================================\n");
        printf("1. Play Game\n");
        printf("2. Instructions\n");
        printf("3. Exit\n");
        printf("Enter your choice: ");
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                playGame();
                break;
            case 2:
                displayInstructions();
                break;
            case 3:
                printf("Exiting... Thanks for playing!\n");
                exit(0);
            default:
                printf("Invalid choice! Please try again.\n");
        }
    }
    return 0;
}
