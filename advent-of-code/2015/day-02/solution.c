/*
gcc solution.c && time ./a.out < input.txt
1586300
3737498

________________________________________________________
Executed in    1.66 millis    fish           external
   usr time    1.73 millis  810.00 micros  918.00 micros
   sys time    0.00 millis    0.00 micros    0.00 micros
*/

#include <stdio.h>
#include <stdlib.h>

static int min(int a, int b) { return (a < b) ? a : b; }

static int feet_of_paper(int l, int w, int h)
{
        int a = l * w;
        int b = w * h;
        int c = h * l;
        int wrap = (2 * a) + (2 * b) + (2 * c);
        int slack = min(min(a, b), c);

        return wrap + slack;
}

static int feet_of_ribbon(int l, int w, int h)
{
        int a = l + w;
        int b = w + h;
        int c = h + l;
        int wrap = 2 * min(min(a, b), c);
        int bow = l * w * h;

        return wrap + bow;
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

        int l = 0;
        int w = 0;
        int h = 0;
        int total_paper = 0;
        int total_ribbon = 0;

        while (fscanf(stdin, "%3d x %3d x %3d", &l, &w, &h) == 3) {
                if ((l <= 0) || (w <= 0) || (h <= 0)) {
                        (void)fprintf(stderr,
                                      "All sizes must be >= 0, "
                                      "but dimensions were: %d x %d x %d\n",
                                      l,
                                      w,
                                      h);
                        exit(EXIT_FAILURE);
                }
                total_paper += feet_of_paper(l, w, h);
                total_ribbon += feet_of_ribbon(l, w, h);
        }

        if (!feof(stdin)) {
                perror("Failed to fscanf");
                exit(EXIT_FAILURE);
        }

        (void)printf("%d\n", total_paper);
        (void)printf("%d\n", total_ribbon);

        return EXIT_SUCCESS;
}
