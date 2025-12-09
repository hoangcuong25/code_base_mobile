package com.example.pc_manage;
public class Computer {

    private long id;
    private String name;
    private String vga;
    private int ram;
    private int ssd;

    public Computer(String name, String vga, int ram, int ssd) {
        this.name = name;
        this.vga = vga;
        this.ram = ram;
        this.ssd = ssd;
    }

    public Computer(long id, String name, String vga, int ram, int ssd) {
        this.id = id;
        this.name = name;
        this.vga = vga;
        this.ram = ram;
        this.ssd = ssd;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVga() {
        return vga;
    }

    public void setVga(String vga) {
        this.vga = vga;
    }

        public int getRam() {
        return ram;
    }


    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getSsd() {
        return ssd;
    }

    public void setSsd(int ssd) {
        this.ssd = ssd;
    }
}
