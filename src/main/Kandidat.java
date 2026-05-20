/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

public abstract class Kandidat {
    private int id;
    private String nama;
    private String path;
    private int writing;
    private int coding;
    private int interview;
    private double score;
    private String status;

    public Kandidat(String nama, String path, int writing, int coding, int interview) {
        this.nama = nama;
        this.path = path;
        this.writing = writing;
        this.coding = coding;
        this.interview = interview;
        this.score = hitungScore();
        this.status = (this.score >= 85) ? "Diterima" : "Tidak Diterima";
    }

    // Encapsulation (Getter & Setter)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public String getPath() { return path; }
    public int getWriting() { return writing; }
    public int getCoding() { return coding; }
    public int getInterview() { return interview; }
    public double getScore() { return score; }
    public String getStatus() { return status; }

    // Method untuk menghitung score rata-rata
    public double hitungScore() {
        return (writing + coding + interview) / 3.0;
    }
}