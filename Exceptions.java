class OutOfStockException extends RuntimeException {
    OutOfStockException(String title) {
        super("Нет в наличии: " + title);
    }
}

class BookNotFoundException extends RuntimeException {
    BookNotFoundException(String query) {
        super("Книга не найдена: " + query);
    }
}

class InvalidRatingException extends RuntimeException {
    InvalidRatingException(int rating) {
        super("Недопустимая оценка: " + rating);
    }
}