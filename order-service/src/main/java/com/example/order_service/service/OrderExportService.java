package com.example.order_service.service;

import java.io.ByteArrayInputStream;

public interface OrderExportService {

    ByteArrayInputStream exportOrderAsPdf(Long orderId);
    ByteArrayInputStream exportOrderAsHtml(Long orderId);
    ByteArrayInputStream exportOrderAsText(Long orderId);


}
