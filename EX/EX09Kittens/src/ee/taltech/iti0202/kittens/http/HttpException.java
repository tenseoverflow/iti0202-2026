package ee.taltech.iti0202.kittens.http;

public class HttpException extends RuntimeException {
    private final int code;

    /**
     * An exception that is to be thrown when something went wrong with an HTTP request
     *
     * @param code Error code associated with the exception
     */
    public HttpException(int code) {
        this.code = code;
    }

    /**
     * Return the error code that is associated with the exception
     *
     * @return Error code that is associated with the exception
     */
    public int getCode() {
        return code;
    }
}
