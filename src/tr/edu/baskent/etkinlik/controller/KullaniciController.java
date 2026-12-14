package tr.edu.baskent.etkinlik.controller;

import tr.edu.baskent.etkinlik.model.DBKullaniciModelAbstract;
import tr.edu.baskent.etkinlik.model.KullaniciModel;

public class KullaniciController {

    //private DBKullaniciModelAbstract v_dbKullaniciModel;

    public KullaniciController(){}

    /*public KullaniciController(DBKullaniciModelAbstract p_dbKullaniciModel){
        v_dbKullaniciModel =p_dbKullaniciModel;
    }*/

    public void yeniKullaniciKaydet(KullaniciModel p_kullaniciModel) throws Exception {
        KullaniciModel.ekle(p_kullaniciModel);
    }

    public boolean kimlikDogrula(String p_kullaniciAdi, String p_sifre) {
        KullaniciModel kullaniciModel = KullaniciModel.sorgulaKullanici(p_kullaniciAdi);
        if(kullaniciModel==null) return false;
        if(kullaniciModel.getSifre().equals(p_sifre)){
            return true;
        }else{
            return false;
        }
    }

    public String adiSoyadi(String p_kullaniciAdi){
        KullaniciModel kullaniciModel= KullaniciModel.sorgulaKullanici(p_kullaniciAdi);
        return kullaniciModel.getAdi()+" "+kullaniciModel.getSoyadi();
    }

    public int rolu(String p_kullaniciAdi){
        KullaniciModel kullaniciModel= KullaniciModel.sorgulaKullanici(p_kullaniciAdi);
        return kullaniciModel.getRol();
    }
}
