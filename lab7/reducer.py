import sys

current_key = None
total       = 0
count       = 0

for line in sys.stdin:
    line = line.strip()
    if not line:
        continue

    parts = line.split('\t', 1)   # split on first tab only
    if len(parts) != 2:
        continue

    key = parts[0]
    try:
        value = int(parts[1])
    except ValueError:
        continue

    if key == current_key:
        # Still accumulating values for the same key
        total += value
        count += 1
    else:
        # Key changed — flush the previous group
        if current_key is not None:
            average = float(total) / count
            print("{}\t{}".format(current_key, average))

        # Start a new group
        current_key = key
        total       = value
        count       = 1

# Don't forget to flush the very last group
if current_key is not None:
    average = float(total) / count
    print("{}\t{}".format(current_key, average))
