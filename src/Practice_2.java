import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

abstract class HangHoa {
    protected String maHang;
    protected String tenHang;
    protected int soLuongTon;
    protected  double donGia;

    public HangHoa(String maHang, String tenHang, int soLuongTon, double donGia) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.soLuongTon = soLuongTon;
        this.donGia = donGia;
    }

    public String getMaHang() {
        return maHang;
    }

    public abstract double tinhVAT();
    public abstract String danhGia();
}

class HangThucPham extends HangHoa {
    private LocalDate ngaySX;
    private LocalDate ngayHH;
    private String nhaCungCap;

    public HangThucPham(
            String maHang,
            String tenHang,
            int soLuongTon,
            double donGia,
            LocalDate ngaySX,
            LocalDate ngayHH,
            String nhaCungCap) {

        super(
                maHang,
                tenHang,
                soLuongTon,
                donGia
        );

        if (ngayHH.isAfter(ngaySX)
                || ngayHH.isEqual(ngaySX)) {

            this.ngaySX = ngaySX;
            this.ngayHH = ngayHH;
        }

        this.nhaCungCap = nhaCungCap;
    }

    @Override
    public double tinhVAT() {
        return donGia * 0.05;
    }

    @Override
    public String danhGia() {
        if(soLuongTon > 0
                && ngayHH.isBefore(
                LocalDate.now())) {

            return "Hard to sell";
        }

        return "Normal";
    }
}

class HangDienMay extends HangHoa {
    private int baoHanh;
    private double congSuat;

    public HangDienMay(
            String maHang,
            String tenHang,
            int soLuongTon,
            double donGia,
            int baoHanh,
            double congSuat) {

        super(
                maHang,
                tenHang,
                soLuongTon,
                donGia
        );

        this.baoHanh =
                Math.max(0, baoHanh);

        this.congSuat =
                Math.max(0, congSuat);
    }

    @Override
    public double tinhVAT() {
        return donGia * 0.1;
    }

    @Override
    public String danhGia() {
        if(soLuongTon < 3) {

            return "Selling well";
        }

        return "Normal";
    }
}

class HangSanhSu
        extends HangHoa {

    private String nhaSX;
    private LocalDate ngayNhapKho;

    public HangSanhSu(
            String maHang,
            String tenHang,
            int soLuongTon,
            double donGia,
            String nhaSX,
            LocalDate ngayNhapKho) {

        super(
                maHang,
                tenHang,
                soLuongTon,
                donGia
        );

        this.nhaSX = nhaSX;
        this.ngayNhapKho =
                ngayNhapKho;
    }

    @Override
    public double tinhVAT() {

        return donGia * 0.1;
    }

    @Override
    public String danhGia() {

        long days =
                ChronoUnit.DAYS
                        .between(
                                ngayNhapKho,
                                LocalDate.now());

        if(soLuongTon > 50
                && days > 10) {

            return "Slow sale";
        }

        return "Normal";
    }
}

class DSHH {
    private  HangHoa[] ds;
    private int count;
    public DSHH(int size) {
        ds = new HangHoa[size];
    }

    public boolean themHang(
            HangHoa h) {

        for (int i = 0;
             i < count;
             i++) {

            if (ds[i]
                    .getMaHang()
                    .equals(
                            h.getMaHang())) {

                return false;
            }
        }

        ds[count++] = h;

        return true;
    }

    public void danhSach() {
        for (int i=0;i < count; i++) {
            System.out.println(ds[i]);
            System.out.println("VAT: " + ds[i].tinhVAT());
            System.out.println("Status: " + ds[i].danhGia());
        }
    }

}

public class Practice_2 {
    static void main(String[] args) {
        DSHH ds = new DSHH(100);

        ds.themHang(
                new HangThucPham(
                        "TP01",
                        "Milk",
                        10,
                        20,
                        LocalDate.now()
                                .minusDays(20),
                        LocalDate.now()
                                .minusDays(1),
                        "Vinamilk"
                )
        );

        ds.themHang(
                new HangDienMay(
                        "DM01",
                        "TV",
                        2,
                        500,
                        24,
                        1.5
                )
        );

        ds.themHang(
                new HangSanhSu(
                        "SS01",
                        "Bowl",
                        60,
                        15,
                        "BatTrang",
                        LocalDate.now()
                                .minusDays(15)
                )
        );

        ds.danhSach();
    }
}
