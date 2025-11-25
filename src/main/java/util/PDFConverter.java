package util;

import java.io.File;
import java.io.FileOutputStream;

import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.text.PDFTextStripper;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;

public class PDFConverter {

    public static void convert(String inputFilePath, String outputFilePath) throws Exception {
        System.out.println("[LOG] Bắt đầu convert PDF: " + inputFilePath);

        File input = new File(inputFilePath);
        if (!input.exists()) {
            throw new Exception("[ERROR] File PDF không tồn tại: " + inputFilePath);
        }
        System.out.println("[LOG] File PDF tồn tại.");

        // Chờ file upload hoàn tất (tránh lỗi EOF)
        Thread.sleep(500);

        File output = new File(outputFilePath);
        if (!output.getParentFile().exists()) {
            System.out.println("[LOG] Tạo thư mục output: " + output.getParentFile().getAbsolutePath());
            if (!output.getParentFile().mkdirs()) {
                throw new Exception("[ERROR] Không thể tạo thư mục output");
            }
        }

        try (PDDocument pdf = PDDocument.load(input)) 
         {

            int pageCount = pdf.getNumberOfPages();
            System.out.println("[LOG] PDF loaded, số trang: " + pageCount);

            if (pageCount == 0) {
                throw new Exception("[ERROR] File PDF rỗng — không thể convert!");
            }

            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(pdf);

            System.out.println("[LOG] Text extracted, độ dài: " + text.length());

            if (text.trim().isEmpty()) {
                throw new Exception("[ERROR] PDF không có text!");
            }

            try (XWPFDocument docx = new XWPFDocument();
                 FileOutputStream fos = new FileOutputStream(output)) {

                String[] lines = text.split("\\r?\\n");
                System.out.println("[LOG] Bắt đầu ghi DOCX, số dòng: " + lines.length);

                for (String line : lines) {
                    XWPFParagraph p = docx.createParagraph();
                    p.createRun().setText(line);
                }

                docx.write(fos);
                System.out.println("[LOG] Hoàn tất DOCX: " + outputFilePath);
            }

        } catch (Exception e) {
            System.err.println("[ERROR] Lỗi convert: " + e.getMessage());
            throw e;
        }
         new File(inputFilePath).delete();
    }
}
