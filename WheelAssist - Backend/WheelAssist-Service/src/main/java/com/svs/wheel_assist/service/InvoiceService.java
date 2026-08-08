package com.svs.wheel_assist.service;

import com.svs.wheel_assist.dto.request.InvoiceDTO;
import com.svs.wheel_assist.dto.response.InvoiceResponseDTO;

import java.util.List;

public interface InvoiceService {

    // Only the job card's assigned mechanic can generate the invoice,

    InvoiceResponseDTO generateInvoice(InvoiceDTO dto);

    InvoiceResponseDTO getInvoiceById(Long invoiceId);

    InvoiceResponseDTO getInvoiceByJobCard(Long jobId);

    List<InvoiceResponseDTO> getAllInvoices();
}
