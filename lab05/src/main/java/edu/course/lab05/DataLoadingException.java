package edu.course.lab05;

 // Ошибка возникающая при неверном источнике данных: файл отсутствует, недоступен или в UTF-8
 // Ошибки отдельных записей сюда не попадают: они возвращаются в LoadResult
public final class DataLoadingException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DataLoadingException(String message, Throwable cause) {
        super(message, cause);
    }
}
