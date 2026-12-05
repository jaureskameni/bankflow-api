package jkdev.test.bankflow_api.utils;

import jkdev.test.bankflow_api.domain.customer.InvalidPageIndexException;
import jkdev.test.bankflow_api.domain.customer.InvalidPageSizeException;

import java.util.List;

public record PaginationResponseData<T>(long totalElements, int totalPages, List<T> elements) {}
