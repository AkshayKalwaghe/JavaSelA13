package FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {

	public static String single(String sheet, int row, int colom) throws EncryptedDocumentException, IOException {
		// Note: Filename is partially obscured in the image, assuming standard path
		// based on context

		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\CreateAdmin.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		return sh.getRow(row).getCell(colom).toString();
	}
}