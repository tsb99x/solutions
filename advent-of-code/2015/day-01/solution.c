/*
gcc solution.c && time ./a.out < input.txt
232
1783

________________________________________________________
Executed in    1.69 millis    fish           external
   usr time    1.75 millis  759.00 micros  986.00 micros
   sys time    0.00 millis    0.00 micros    0.00 micros
*/

#include <stdio.h>
#include <stdlib.h>

static int char_to_movement(char ch)
{
        switch (ch) {
        case '(':
                return 1;
        case ')':
                return -1;
        default:
                return 0;
        }
}

int main(int argc, char *argv[])
{
        if (argc > 1) {
                (void)fprintf(stderr,
                              "No arguments are accepted!\n"
                              "Use IO redirection: %s < input\n",
                              argv[0]);
                return EXIT_FAILURE;
        }

        int floor = 0;
        int position = 1;
        int basement_enter = -1;

        int ch = 0;
        while ((ch = fgetc(stdin)) != EOF) {
                floor += char_to_movement((char)ch);
                if (floor < 0 && basement_enter < 0) {
                        basement_enter = position;
                }
                position++;
        }

        if (!feof(stdin)) {
                perror("Failed to fgetc");
                exit(EXIT_FAILURE);
        }

        (void)printf("%d\n", floor);
        if (position < 0) {
                (void)puts("Santa has not visited the basement");
                return EXIT_FAILURE;
        }
        (void)printf("%d\n", basement_enter);

        return EXIT_SUCCESS;
}
