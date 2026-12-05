package jkdev.test.bankflow_api.application.port.outbound;

import jkdev.test.bankflow_api.application.views.CustomerView;
import jkdev.test.bankflow_api.domain.customer.Customer;
import jkdev.test.bankflow_api.domain.customer.CustomerId;
import jkdev.test.bankflow_api.domain.customer.EmailAddress;
import jkdev.test.bankflow_api.domain.customer.PhoneNumber;
import jkdev.test.bankflow_api.utils.PaginationQueryData;
import jkdev.test.bankflow_api.utils.PaginationResponseData;

public interface CustomerRepository {
    void insert(Customer customer);

    PaginationResponseData<CustomerView> loadAllasView(PaginationQueryData data);

    CustomerView loadAsView(CustomerId customerId);

    Customer loadAggregate(CustomerId customerId);

    void update(Customer customer);
}
