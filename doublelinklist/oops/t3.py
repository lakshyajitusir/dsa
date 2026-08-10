class Time:
    def __init__(self, hours=0, minutes=0, seconds=0):
        self.hours = hours
        self.minutes = minutes
        self.seconds = seconds
        self.normalize_time()  # Ensure time is in proper format

    def normalize_time(self):
        """Normalizes time so seconds < 60 and minutes < 60."""
        self.minutes += self.seconds // 60
        self.seconds %= 60
        self.hours += self.minutes // 60
        self.minutes %= 60

    def __add__(self, other):
        """Overloads the + operator to add two Time objects."""
        if isinstance(other, Time):
            return Time(
                self.hours + other.hours,
                self.minutes + other.minutes,
                self.seconds + other.seconds
            )
        raise TypeError("Unsupported type for addition with Time object")

    def __str__(self):
        """Formats time as a string."""
        return f"{self.hours:02d}:{self.minutes:02d}:{self.seconds:02d}"

# Example Usage
time1 = Time(1, 45, 50)  # 1 hour, 45 minutes, 50 seconds
time2 = Time(2, 30, 40)  # 2 hours, 30 minutes, 40 seconds

total_time = time1 + time2  # Calls __add__

print("Time 1:", time1)
print("Time 2:", time2)
print("Total Time:", total_time)