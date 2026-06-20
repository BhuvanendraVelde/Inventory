package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.model.Sale;
import com.inventory.model.Supplier;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.SaleRepository;
import com.inventory.repository.SupplierRepository;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ReportService {

    private final ProductRepository productRepository;
    private final SaleRepository saleRepository;
    private final SupplierRepository supplierRepository;

    public ReportService(ProductRepository productRepository, SaleRepository saleRepository, SupplierRepository supplierRepository) {
        this.productRepository = productRepository;
        this.saleRepository = saleRepository;
        this.supplierRepository = supplierRepository;
    }

    public byte[] generateInventoryPdf() throws DocumentException {
        List<Product> products = productRepository.findAll();
        Document document = new Document();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, outputStream);
        document.open();
        document.add(new Paragraph("Inventory Report"));
        PdfPTable table = new PdfPTable(5);
        table.addCell("Product ID");
        table.addCell("Name");
        table.addCell("Category");
        table.addCell("Quantity");
        table.addCell("Supplier ID");
        for (Product product : products) {
            table.addCell(product.getProductId());
            table.addCell(product.getName());
            table.addCell(product.getCategory());
            table.addCell(String.valueOf(product.getQuantity()));
            table.addCell(product.getSupplierId());
        }
        document.add(table);
        document.close();
        return outputStream.toByteArray();
    }

    public byte[] generateInventoryExcel() throws IOException {
        List<Product> products = productRepository.findAll();
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Inventory");
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Product ID");
            header.createCell(1).setCellValue("Name");
            header.createCell(2).setCellValue("Category");
            header.createCell(3).setCellValue("Quantity");
            header.createCell(4).setCellValue("Supplier ID");
            int rowIndex = 1;
            for (Product product : products) {
                Row row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(product.getProductId());
                row.createCell(1).setCellValue(product.getName());
                row.createCell(2).setCellValue(product.getCategory());
                row.createCell(3).setCellValue(product.getQuantity());
                row.createCell(4).setCellValue(product.getSupplierId());
            }
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }

    public byte[] generateSalesPdf() throws DocumentException {
        List<Sale> sales = saleRepository.findAll();
        Document document = new Document();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, outputStream);
        document.open();
        document.add(new Paragraph("Sales Report"));
        PdfPTable table = new PdfPTable(4);
        table.addCell("Invoice");
        table.addCell("Date");
        table.addCell("User");
        table.addCell("Total");
        for (Sale sale : sales) {
            table.addCell(sale.getInvoiceNumber());
            table.addCell(sale.getSaleDate().toString());
            table.addCell(sale.getUserId());
            table.addCell(String.valueOf(sale.getTotalAmount()));
        }
        document.add(table);
        document.close();
        return outputStream.toByteArray();
    }

    public byte[] generateSalesExcel() throws IOException {
        List<Sale> sales = saleRepository.findAll();
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Sales");
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Invoice");
            header.createCell(1).setCellValue("Date");
            header.createCell(2).setCellValue("User");
            header.createCell(3).setCellValue("Total");
            int rowIndex = 1;
            for (Sale sale : sales) {
                Row row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(sale.getInvoiceNumber());
                row.createCell(1).setCellValue(sale.getSaleDate().toString());
                row.createCell(2).setCellValue(sale.getUserId());
                row.createCell(3).setCellValue(sale.getTotalAmount());
            }
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }

    public byte[] generateSupplierPdf() throws DocumentException {
        List<Supplier> suppliers = supplierRepository.findAll();
        Document document = new Document();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, outputStream);
        document.open();
        document.add(new Paragraph("Supplier Report"));
        PdfPTable table = new PdfPTable(4);
        table.addCell("Supplier ID");
        table.addCell("Name");
        table.addCell("Email");
        table.addCell("Phone");
        for (Supplier supplier : suppliers) {
            table.addCell(supplier.getSupplierId());
            table.addCell(supplier.getName());
            table.addCell(supplier.getEmail());
            table.addCell(supplier.getPhone());
        }
        document.add(table);
        document.close();
        return outputStream.toByteArray();
    }

    public byte[] generateSupplierExcel() throws IOException {
        List<Supplier> suppliers = supplierRepository.findAll();
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Suppliers");
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Supplier ID");
            header.createCell(1).setCellValue("Name");
            header.createCell(2).setCellValue("Email");
            header.createCell(3).setCellValue("Phone");
            int rowIndex = 1;
            for (Supplier supplier : suppliers) {
                Row row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(supplier.getSupplierId());
                row.createCell(1).setCellValue(supplier.getName());
                row.createCell(2).setCellValue(supplier.getEmail());
                row.createCell(3).setCellValue(supplier.getPhone());
            }
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }
}
