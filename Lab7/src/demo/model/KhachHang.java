package demo.model;

public class KhachHang {
    private String maKH;
    private String tenKH;
    private Integer namSinh;
    private String maNhom;

    public KhachHang(String maKH, String tenKH, Integer namSinh, String maNhom) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.namSinh = namSinh;
        this.maNhom = maNhom;
    }

    public String getMaKH() { return maKH; }
    public String getTenKH() { return tenKH; }
    public Integer getNamSinh() { return namSinh; }
    public String getMaNhom() { return maNhom; }

    @Override
    public String toString() {
        return maKH + " | " + tenKH + " | " + namSinh + " | " + maNhom;
    }
}
