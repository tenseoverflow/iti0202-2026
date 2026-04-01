package ee.taltech.iti0202.kittens.http;

public record Response<T>(int httpStatus, T body) {

    private static final int HTTP_CODE_OK = 200;

    /**
     * Check if the response was successful
     *
     * @return True, if response code is 200
     */
    public boolean isOk() {
        return httpStatus == HTTP_CODE_OK;
    }
}
