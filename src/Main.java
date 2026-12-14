import tr.edu.baskent.etkinlik.controller.EtkinlikController;
import tr.edu.baskent.etkinlik.controller.KullaniciController;
import tr.edu.baskent.etkinlik.model.EtkinlikModel;
import tr.edu.baskent.etkinlik.model.KullaniciModel;
import tr.edu.baskent.etkinlik.view.GUIEtkinlik;

import javax.swing.*;
import java.sql.Timestamp;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Controller ve Model
        EtkinlikController etkinlikController = new EtkinlikController();
        KullaniciController kullaniciController = new KullaniciController();

        //View
        new GUIEtkinlik(etkinlikController,kullaniciController).start();

        //Baslangic icin Verilerin Girilmesi
        try {
            kullaniciVerileriniGir();
            etkinlikVerileriniGir();
            etkinliklereKayitYaptir(etkinlikController);
        } catch (Exception e) {
            System.err.println("Veriler yüklenirken hata oluştu:"+e);
            e.printStackTrace();
        }



    }

    private static void kullaniciVerileriniGir() throws Exception{
        KullaniciModel.ekle(new KullaniciModel("admin","admin","admin","admin",GUIEtkinlik.ROL_YONETICI));
        KullaniciModel.ekle(new KullaniciModel("kerems","Kerem","Sağlam","ybs2026",GUIEtkinlik.ROL_OGRENCI));
        KullaniciModel.ekle(new KullaniciModel("muratp","Murat Paşa","Uysal","ybs2026",GUIEtkinlik.ROL_PERSONEL));
        KullaniciModel.ekle(new KullaniciModel("a","Ali","Sağlam","a",GUIEtkinlik.ROL_YONETICI));
        KullaniciModel.ekle(new KullaniciModel("b","b","b","b",GUIEtkinlik.ROL_OGRENCI));
    }

    private static void etkinlikVerileriniGir() throws Exception{
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-1","Ankara",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-2","İstanbul",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-3","İzmir",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-4","Adana",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-5","Antalya",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-6","Konya",rastgeleZaman(),rastgeleSure()));
    }

    private static void etkinliklereKayitYaptir(EtkinlikController etkinlikController) throws Exception{
        for (int i = 6; i < 12; i++) {
            etkinlikController.etkinligeKayitOl(i+"","admin");
            etkinlikController.etkinligeKayitOl(i+"","kerems");
            etkinlikController.etkinligeKayitOl(i+"","muratp");
            if(i==6)etkinlikController.etkinligeKayitOl(i+"","a");
            etkinlikController.etkinligeKayitOl(i+"","b");
        }
    }

    private static Timestamp rastgeleZaman(){
        // Eklenecek rastgele hafta sayısı (0-52 arası)
        int haftaSayisi = (int)(Math.random()*52d);

        // Şimdiki zamana belirlenen hafta sayısı eklendikten sonra hesaplanan milisaniye cinsinden zaman bilgisi
        long zamanMilisaniye = System.currentTimeMillis() + (1000L*60*60*24*haftaSayisi) ;
        return new Timestamp(zamanMilisaniye);
    }

    private static int rastgeleSure(){
        // Hesaplanan rastgele süre (0-180 dk arası)
        return (int)(Math.random()*180);
    }
}