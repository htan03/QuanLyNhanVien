/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.BangLuong;
import Model.ChamCong;
import Model.NhanVien;
import Model_DAO.NhanVienDao;
import org.apache.poi.ss.usermodel.Font;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.TableModel;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author ADMIN
 */
// Lương cơ bản được tính bằng:  số ngày công * lương cơ bản theo ngày - số tiền bị trừ khi đi trễ (20%)
public class BangLuongController {

    public static List<BangLuong> ListBangLuong(List<ChamCong> listCC, int thang) {
        List<BangLuong> listBL = new ArrayList<>();
        List<NhanVien> listNV = NhanVienDao.ListNhanVien();

        // Nhóm danh sách chấm công theo mã nhân viên
        Map<String, List<ChamCong>> chamCongTheoNV = new HashMap<>();
        for (ChamCong cc : listCC) {
            chamCongTheoNV
                    .computeIfAbsent(cc.getMaNhanVien(), k -> new ArrayList<>())
                    .add(cc);
        }

        for (NhanVien nv : listNV) {
            String maNV = nv.getMaNV();
            List<ChamCong> listChamCong = chamCongTheoNV.get(maNV);
            if (listChamCong == null) {
                continue;
            }

            int soNgayCong = listChamCong.size(); // mỗi bản ghi là 1 ngày công
            int soNgayDiTre = 0;

            for (ChamCong cc : listChamCong) {
                if (cc.getTrangThai() == 0) {
                    soNgayDiTre++;
                }
            }

            double luongTheoNgay = nv.getLuongCoBan() / 26;
            double tienPhat = soNgayDiTre * luongTheoNgay / 100 * 20;
            double tongLuong = (soNgayCong * luongTheoNgay) - tienPhat;
            listBL.add(new BangLuong(nv, thang, soNgayCong, soNgayDiTre, tongLuong));
        }

        return listBL;
    }

    public static void exportToExcel(JTable table, String filePath) {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = (Sheet) workbook.createSheet("BangLuong");
            TableModel model = table.getModel();

            // Tạo font đậm cho tiêu đề
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 11);

            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFont(headerFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);

            // Ghi dòng tiêu đề
            Row headerRow = sheet.createRow(0);
            for (int col = 0; col < model.getColumnCount(); col++) {
                Cell cell = headerRow.createCell(col);
                cell.setCellValue(model.getColumnName(col));
                cell.setCellStyle(headerStyle);
            }

            // Ghi dữ liệu từ bảng
            for (int row = 0; row < model.getRowCount(); row++) {
                Row dataRow = sheet.createRow(row + 1);
                for (int col = 0; col < model.getColumnCount(); col++) {
                    Object value = model.getValueAt(row, col);
                    Cell cell = dataRow.createCell(col);

                    if (value instanceof Number) {
                        cell.setCellValue(Double.parseDouble(value.toString()));
                    } else {
                        cell.setCellValue(value != null ? value.toString() : "");
                    }
                }
            }

            // Auto resize các cột
            for (int col = 0; col < model.getColumnCount(); col++) {
                sheet.autoSizeColumn(col);
            }

            // Ghi file
            try (FileOutputStream out = new FileOutputStream(filePath)) {
                workbook.write(out);
                JOptionPane.showMessageDialog(null, "Xuất Excel thành công!");
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi ghi file Excel: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
