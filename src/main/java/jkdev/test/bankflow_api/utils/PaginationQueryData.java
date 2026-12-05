package jkdev.test.bankflow_api.utils;

import jkdev.test.bankflow_api.domain.customer.InvalidPageIndexException;
import jkdev.test.bankflow_api.domain.customer.InvalidPageSizeException;

public record PaginationQueryData(int index, int size) {
    public PaginationQueryData {
        if (index < 0) {
            throw new InvalidPageIndexException();
        }
    if (size <= 0 || size > 100) {
        throw new InvalidPageSizeException();

    }
    }

}
