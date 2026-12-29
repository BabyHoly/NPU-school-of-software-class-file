from sortedcontainers import SortedList


def count_points(n, x, r):
    events = []

    # Generate events for each circle
    for i in range(n):
        left = x[i] - r[i]
        right = x[i] + r[i]
        events.append((left, 1, x[i], r[i]))  # 1 indicates entering event
        events.append((right + 1, -1, x[i], r[i]))  # -1 indicates leaving event

    # Sort events by their x-coordinate
    events.sort()

    active_intervals = SortedList()
    result = set()  # Use a set to ensure each point is counted only once

    for x_event, delta, center, radius in events:
        if delta == 1:  # Entering event
            active_intervals.add((center, radius))
        else:  # Leaving event
            active_intervals.remove((center, radius))

        # Calculate the y-coordinates covered at this x-coordinate
        for center, radius in active_intervals:
            y_start = max(0, int((radius ** 2 - (x_event - center) ** 2) ** 0.5))
            for y in range(-y_start, y_start + 1):
                result.add((x_event, y))

    return len(result)


if __name__ == "__main__":
    import sys

    input = sys.stdin.read
    data = input().split()

    index = 0
    t = int(data[index])
    index += 1

    results = []

    for _ in range(t):
        n = int(data[index])
        m = int(data[index + 1])
        index += 2

        x = list(map(int, data[index:index + n]))
        index += n

        r = list(map(int, data[index:index + n]))
        index += n

        result = count_points(n, x, r)
        print(result)