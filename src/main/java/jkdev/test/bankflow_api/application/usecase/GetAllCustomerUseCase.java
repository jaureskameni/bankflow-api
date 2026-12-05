package jkdev.test.bankflow_api.application.usecase;

import jkdev.test.bankflow_api.application.port.outbound.CustomerRepository;
import jkdev.test.bankflow_api.application.views.CustomerView;
import jkdev.test.bankflow_api.utils.PaginationQueryData;
import jkdev.test.bankflow_api.utils.PaginationResponseData;

import java.util.List;

public class GetAllCustomerUseCase {

    private final CustomerRepository customerRepository;

    public GetAllCustomerUseCase(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Response execute(PaginationQueryData data) {
        PaginationResponseData<CustomerView> responseData = customerRepository.loadAllasView(data);
        return new Response(responseData.totalElements(), responseData.totalPages(), responseData.elements());
    }

    public record Response(long totalElements, int totalPages, List<CustomerView> customerViews){}

}
