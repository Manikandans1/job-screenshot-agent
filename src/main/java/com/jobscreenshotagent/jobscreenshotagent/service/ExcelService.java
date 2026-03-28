package com.jobscreenshotagent.jobscreenshotagent.service;


import com.jobscreenshotagent.jobscreenshotagent.exception.ExcelReadException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.util.*;

@Service
public class ExcelService {

    private static final String FILE_PATH =
            "src/main/resources/option1_job_links.xlsx";

    public List<String> readUrls() {

        List<String> urls = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(FILE_PATH)) {

            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row != null && row.getCell(3) != null) {
                    urls.add(row.getCell(3).getStringCellValue());
                }
            }

        } catch (Exception e) {
            throw new ExcelReadException("Failed to read Excel file", e);
        }

        return urls;
    }
}