package siparissepeti;

public class SepetUrunu {
    private String ad;
    private double birimFiyat;
    private int adet;
    private boolean secili;

    public SepetUrunu(String ad, double birimFiyat, int adet) {
        this.ad = ad;
        this.birimFiyat = birimFiyat;
        this.adet = adet;
        this.secili = false;
    }

    public double getToplamFiyat() {
        return birimFiyat * adet;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public double getBirimFiyat() {
        return birimFiyat;
    }

    public void setBirimFiyat(double birimFiyat) {
        this.birimFiyat = birimFiyat;
    }

    public int getAdet() {
        return adet;
    }

    public void setAdet(int adet) {
        this.adet = adet;
    }

    public boolean isSecili() {
        return secili;
    }

    public void setSecili(boolean secili) {
        this.secili = secili;
    }
}