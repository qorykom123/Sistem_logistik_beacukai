package com.nadella.beacukai.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "logistik")
public class Logistik {

    @Id
    private String id;

    @NotBlank(message = "Kode logistik wajib diisi")
    @Pattern(
        regexp = "^NDL-BC-\\d{4}-\\d{4}$",
        message = "Format kode harus NDL-BC-XXXX-YYYY"
    )
    private String kodeLogistik;

    @NotBlank(message = "Nama barang wajib diisi")
    private String namaBarang;

    private String jenisKegiatan;

    @NotBlank(message = "Negara wajib diisi")
    private String negara;

    @NotBlank(message = "Pelabuhan/Bandara wajib diisi")
    private String pelabuhan;

    private String jalur;

    private String status;

    private LocalDate tanggalPendaftaran;

    @NotBlank(message = "Nomor dokumen wajib diisi")
    @Pattern(
        regexp = "^\\d{12}$",
        message = "Nomor dokumen harus 12 digit angka"
    )
    private String nomorDokumen;

    @NotBlank(message = "Email petugas wajib diisi")
    @Email(message = "Format email tidak valid")
    @Pattern(
        regexp = "^[A-Za-z0-9._%+-]+@nadella\\.beacukai\\.go\\.id$",
        message = "Email harus menggunakan domain @nadella.beacukai.go.id"
    )
    private String emailPetugas;

    // ===== GETTER SETTER =====

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getKodeLogistik() {
        return kodeLogistik;
    }

    public void setKodeLogistik(String kodeLogistik) {
        this.kodeLogistik = kodeLogistik;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public String getJenisKegiatan() {
        return jenisKegiatan;
    }

    public void setJenisKegiatan(String jenisKegiatan) {
        this.jenisKegiatan = jenisKegiatan;
    }

    public String getNegara() {
        return negara;
    }

    public void setNegara(String negara) {
        this.negara = negara;
    }

    public String getPelabuhan() {
        return pelabuhan;
    }

    public void setPelabuhan(String pelabuhan) {
        this.pelabuhan = pelabuhan;
    }

    public String getJalur() {
        return jalur;
    }

    public void setJalur(String jalur) {
        this.jalur = jalur;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getTanggalPendaftaran() {
        return tanggalPendaftaran;
    }

    public void setTanggalPendaftaran(LocalDate tanggalPendaftaran) {
        this.tanggalPendaftaran = tanggalPendaftaran;
    }

    public String getNomorDokumen() {
        return nomorDokumen;
    }

    public void setNomorDokumen(String nomorDokumen) {
        this.nomorDokumen = nomorDokumen;
    }

    public String getEmailPetugas() {
        return emailPetugas;
    }

    public void setEmailPetugas(String emailPetugas) {
        this.emailPetugas = emailPetugas;
    }
}
