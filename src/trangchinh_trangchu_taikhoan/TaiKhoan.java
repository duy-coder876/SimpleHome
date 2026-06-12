package trangchinh_trangchu_taikhoan;


import java.time.LocalDateTime;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class TaiKhoan {
    private int MaTaiKhoan;
    private String TenDangNhap;
    private String MatKhau;
    private String Email;
    private String SoDienThoai;
    private String VaiTro;
    private String TrangThai;
    private LocalDateTime NgayTao;

    public TaiKhoan() {
    }

    public TaiKhoan(int MaTaiKhoan, String TenDangNhap, String MatKhau, String Email, String SoDienThoai, String VaiTro, String TrangThai, LocalDateTime NgayTao) {
        this.MaTaiKhoan = MaTaiKhoan;
        this.TenDangNhap = TenDangNhap;
        this.MatKhau = MatKhau;
        this.Email = Email;
        this.SoDienThoai = SoDienThoai;
        this.VaiTro = VaiTro;
        this.TrangThai = TrangThai;
        this.NgayTao = NgayTao;
    }

    public TaiKhoan(String TenDangNhap, String MatKhau, String Email, String SoDienThoai, String VaiTro) {
        this.TenDangNhap = TenDangNhap;
        this.MatKhau = MatKhau;
        this.Email = Email;
        this.SoDienThoai = SoDienThoai;
        this.VaiTro = VaiTro;
        this.TrangThai = "Hoạt động";
        this.NgayTao = LocalDateTime.now();
    }

    public int getMaTaiKhoan() {
        return MaTaiKhoan;
    }

    public void setMaTaiKhoan(int MaTaiKhoan) {
        this.MaTaiKhoan = MaTaiKhoan;
    }

    public String getTenDangNhap() {
        return TenDangNhap;
    }

    public void setTenDangNhap(String TenDangNhap) {
        this.TenDangNhap = TenDangNhap;
    }

    public String getMatKhau() {
        return MatKhau;
    }

    public void setMatKhau(String MatKhau) {
        this.MatKhau = MatKhau;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getSoDienThoai() {
        return SoDienThoai;
    }

    public void setSoDienThoai(String SoDienThoai) {
        this.SoDienThoai = SoDienThoai;
    }

    public String getVaiTro() {
        return VaiTro;
    }

    public void setVaiTro(String VaiTro) {
        this.VaiTro = VaiTro;
    }

    public String getTrangThai() {
        return TrangThai;
    }

    public void setTrangThai(String TrangThai) {
        this.TrangThai = TrangThai;
    }

    public LocalDateTime getNgayTao() {
        return NgayTao;
    }

    public void setNgayTao(LocalDateTime NgayTao) {
        this.NgayTao = NgayTao;
    }
}
