package com.himanshu.EnterpriseOperationsManager.service.serviceImpl;

import com.himanshu.EnterpriseOperationsManager.dto.CustomerOrderRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.InvoiceResponseDto;
import com.himanshu.EnterpriseOperationsManager.dto.OrderItemDto;
import com.himanshu.EnterpriseOperationsManager.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.openpdf.text.*;
import org.openpdf.text.pdf.*;
import org.openpdf.text.pdf.draw.LineSeparator;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final OrderServiceImpl orderService;

    @Override
    public ByteArrayInputStream createInvoice(CustomerOrderRequestDto requestDto) {

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {

            Document document = new Document(PageSize.A4, 40, 40, 40, 40);
            PdfWriter.getInstance(document, out);
            document.open();

            // FONTS
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22);
            Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10);
            Font redBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.RED);
            Font headerFont = new Font(Font.HELVETICA, 11, Font.BOLD, Color.WHITE);
            Font bodyFont = new Font(Font.HELVETICA, 10);

            // -----------------------------
            // INVOICE TITLE
            // -----------------------------
            Paragraph title = new Paragraph("Invoice", titleFont);
            title.setSpacingAfter(10);
            document.add(title);
            document.add(new LineSeparator());

            // -----------------------------
            // FETCH INVOICE DATA
            // -----------------------------
            InvoiceResponseDto invoice = orderService.createInvoice(requestDto).get(0);

            // -----------------------------
            // HEADER TABLE (Company + Invoice Data)
            // -----------------------------
            PdfPTable headerTable = new PdfPTable(2);
            headerTable.setWidthPercentage(100);
            headerTable.setWidths(new float[]{60f, 40f});
            headerTable.setSpacingBefore(15f);

            // LEFT SIDE – COMPANY
            Paragraph company = new Paragraph();
            company.add(new Phrase("Enterprise Operations Manager\n", boldFont));
            company.add(new Phrase(
                    "NH-24, Ahead Masuri Canal,\nOpp. Jindal Nagar\nGhazizabad-201302, Delhi-NCR\n+91 9839688410",
                    normalFont
            ));

            PdfPCell companyCell = new PdfPCell(company);
            companyCell.setBorder(Rectangle.NO_BORDER);
            headerTable.addCell(companyCell);

            // RIGHT SIDE – ORDER INFO
            Paragraph orderInfo = new Paragraph();
            orderInfo.add(new Phrase("Invoice: INV-" + invoice.getOrderId() + "\n", boldFont));
            orderInfo.add(new Phrase("Order ID: " + invoice.getOrderId() + "\n", normalFont));
            orderInfo.add(new Phrase("Date: " + invoice.getDate() + "\n", normalFont));

            if (Boolean.FALSE.equals(invoice.getPaymentStatus())) {
                orderInfo.add(new Phrase("Payment Status: "));
                orderInfo.add(new Chunk("Unpaid", redBold));
            } else {
                orderInfo.add(new Phrase("Payment Status: Paid", boldFont));
            }

            PdfPCell orderCell = new PdfPCell(orderInfo);
            orderCell.setBorder(Rectangle.NO_BORDER);
            orderCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            headerTable.addCell(orderCell);

            document.add(headerTable);

            // -----------------------------
            // BILL TO
            // -----------------------------
            Paragraph billTo = new Paragraph("\nBill To:", boldFont);
            document.add(billTo);

            Paragraph customer = new Paragraph(
                    invoice.getCustomerName() + "\n" +
                            invoice.getUsername() + "\n" +
                            invoice.getPhone(),
                    normalFont
            );
            customer.setSpacingAfter(15);
            document.add(customer);

            // -----------------------------
            // ITEM TABLE
            // -----------------------------
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{3f, 1.2f, 1.2f, 1.2f});
            table.setSpacingBefore(10f);

            // HEADER CELL USING JAVA LAMBDA
            Function<String, PdfPCell> headerCell = text -> {
                PdfPCell cell = new PdfPCell(new Phrase(text, headerFont));
                cell.setBackgroundColor(new Color(50, 50, 50));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setPadding(8f);
                return cell;
            };

            // TABLE HEADER
            table.addCell(headerCell.apply("ITEM"));
            table.addCell(headerCell.apply("QUANTITY"));
            table.addCell(headerCell.apply("PRICE"));
            table.addCell(headerCell.apply("TOTAL"));

            // ITEMS
            double subtotal = 0;

            for (OrderItemDto item : invoice.getOrderItems()) {

                table.addCell(new PdfPCell(new Phrase(item.getProductName(), bodyFont)));

                PdfPCell qty = new PdfPCell(new Phrase(String.valueOf(item.getQuantity()), bodyFont));
                qty.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(qty);

                PdfPCell price = new PdfPCell(new Phrase("₹ " + String.format("%,.2f", item.getPrice()), bodyFont));
                price.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(price);

                PdfPCell total = new PdfPCell(new Phrase("₹ " + String.format("%,.2f", item.getTotalPrice()), bodyFont));
                total.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(total);

                subtotal += item.getTotalPrice();
            }

            document.add(table);

            // -----------------------------
            // TOTALS TABLE
            // -----------------------------
            PdfPTable totalTable = new PdfPTable(2);
            totalTable.setWidthPercentage(35);
            totalTable.setHorizontalAlignment(Element.ALIGN_RIGHT);

            totalTable.addCell(noBorder("Subtotal:", boldFont));
            totalTable.addCell(noBorder("₹ " + String.format("%,.2f", subtotal), normalFont));

            double tax = subtotal * 0.08;

            totalTable.addCell(noBorder("Tax (8%):", boldFont));
            totalTable.addCell(noBorder("₹ " + String.format("%,.2f", tax), normalFont));

            PdfPCell label = new PdfPCell(new Phrase("Total:", boldFont));
            label.setBorder(Rectangle.TOP);
            totalTable.addCell(label);

            PdfPCell value = new PdfPCell(new Phrase("₹ " + String.format("%,.2f", subtotal + tax), boldFont));
            value.setBorder(Rectangle.TOP);
            totalTable.addCell(value);

            document.add(totalTable);

            // FOOTER
            document.add(new Paragraph("\nThank you for your business!", normalFont));

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to generate invoice: " + e.getMessage());
        }

        return new ByteArrayInputStream(out.toByteArray());
    }

    // NO-BORDER CELL
    private PdfPCell noBorder(String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBorder(Rectangle.NO_BORDER);
        return cell;
    }
}
