import tr.edu.baskent.etkinlik.controller.EtkinlikController;
import tr.edu.baskent.etkinlik.controller.KullaniciController;
import tr.edu.baskent.etkinlik.model.DBEtkinlikModel;
import tr.edu.baskent.etkinlik.model.DBKullaniciModel;
import tr.edu.baskent.etkinlik.model.EtkinlikModel;
import tr.edu.baskent.etkinlik.model.KullaniciModel;
import tr.edu.baskent.etkinlik.view.GUIEtkinlik;

import javax.swing.*;
import java.sql.Timestamp;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main1(String[] args) {
        String baslangic = new Timestamp(System.currentTimeMillis()).toString().substring(0,10)+" 00:00";
        String bitis = new Timestamp(System.currentTimeMillis()+1000*60*60*24*30).toString().substring(0,10)+" 00:00";
        System.out.println(baslangic+"                     "+bitis);
        System.out.println(new Timestamp(System.currentTimeMillis()).toString());
        System.out.println(new Timestamp(System.currentTimeMillis()+1000L*60*60*24*25).toString());
    }
    public static void main(String[] args) {

        //DB nesnelerinin olsturulmasi
        //DBEtkinlikModel dbEtkinlikModel = new DBEtkinlikModel();
        //DBKullaniciModel dbKullaniciModel = new DBKullaniciModel();

        //controller nesnelerinin olusturulmasi
        EtkinlikController etkinlikController = new EtkinlikController();
        KullaniciController kullaniciController = new KullaniciController();

        //Baslangic icin Veritabanınına Verilerin Girilmesi
        try {
            kullaniciVerileriniGir(dbKullaniciModel);
            etkinlikVerileriniGir(dbEtkinlikModel);
            etkinliklereKayitYaptir(etkinlikController);
        } catch (Exception e) {
            System.err.println("Veriler yüklenirken hata oluştu:"+e);
        }

        //View nesnesinin Olusturulması
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new GUIEtkinlik(etkinlikController,kullaniciController).start();            }
        });


    }

    private static void kullaniciVerileriniGir(DBKullaniciModel dbKullaniciModel) throws Exception{
        dbKullaniciModel.ekle(new KullaniciModel("admin","admin","admin","admin",GUIEtkinlik.ROL_YONETICI));
        dbKullaniciModel.ekle(new KullaniciModel("kerems","Kerem","Sağlam","ybs2026",GUIEtkinlik.ROL_OGRENCI));
        dbKullaniciModel.ekle(new KullaniciModel("muratp","Murat Paşa","Uysal","ybs2026",GUIEtkinlik.ROL_PERSONEL));
        dbKullaniciModel.ekle(new KullaniciModel("a","Ali","Sağlam","a",GUIEtkinlik.ROL_YONETICI));
        dbKullaniciModel.ekle(new KullaniciModel("b","b","b","b",GUIEtkinlik.ROL_OGRENCI));
    }

    private static void etkinlikVerileriniGir(DBEtkinlikModel dbEtkinlikModel) throws Exception{
        dbEtkinlikModel.ekle(new EtkinlikModel("Etkinlik-1","Ankara",rastgeleZaman(),rastgeleSure()));
        dbEtkinlikModel.ekle(new EtkinlikModel("Etkinlik-2","İstanbul",rastgeleZaman(),rastgeleSure()));
        dbEtkinlikModel.ekle(new EtkinlikModel("Etkinlik-3","İzmir",rastgeleZaman(),rastgeleSure()));
        dbEtkinlikModel.ekle(new EtkinlikModel("Etkinlik-4","Adana",rastgeleZaman(),rastgeleSure()));
        dbEtkinlikModel.ekle(new EtkinlikModel("Etkinlik-5","Antalya",rastgeleZaman(),rastgeleSure()));
        dbEtkinlikModel.ekle(new EtkinlikModel("Etkinlik-6","Konya",rastgeleZaman(),rastgeleSure()));
    }

    private static void etkinliklereKayitYaptir(EtkinlikController etkinlikController) throws Exception{
        for (int i = 1; i < 7; i++) {
            etkinlikController.etkinligeKayitOl(i+"","admin");
            etkinlikController.etkinligeKayitOl(i+"","kerems");
            etkinlikController.etkinligeKayitOl(i+"","muratp");
            if(i==1)etkinlikController.etkinligeKayitOl(i+"","a");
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