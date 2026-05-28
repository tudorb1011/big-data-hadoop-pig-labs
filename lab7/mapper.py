import sys

for line in sys.stdin:
    words = line.strip().split()
    for word in words:
        if len(word) > 0:
            first_letter = word[0]
            word_length  = len(word)
            print("{}\t{}".format(first_letter, word_length))
