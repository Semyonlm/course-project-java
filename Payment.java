public sealed interface Payment permits Cash, Card, BonusPoints {
}
record Cash(Price amount) implements Payment {}
record Card(Price amount, String lastDigits) implements Payment {}
record BonusPoints(int points) implements Payment {}