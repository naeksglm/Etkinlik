package tr.edu.baskent.etkinlik.model;

import java.sql.Timestamp;
import java.util.ArrayList;

public class DBEtkinlikModel extends DBEtkinlikModelAbstract {
    protected DBEtkinlikModel(){}

    @Override
    public void ekle(EtkinlikModel p_etkinlikModel) throws Exception{
        for (EtkinlikModel e2 : data) {
            if(e2.getEtkinlikId()==p_etkinlikModel.getEtkinlikId()) {
                throw new Exception(p_etkinlikModel.getEtkinlikId()+"+ nolu etkinlik zaten tanımlı");
            }
        }
        data.add(p_etkinlikModel);
    }

    @Override
    public void guncelle(EtkinlikModel p_etkinlikModel) throws Exception{
        for (EtkinlikModel e2 : data) {
            if(e2.getEtkinlikId()==p_etkinlikModel.getEtkinlikId()) {
                data.set(data.indexOf(e2),p_etkinlikModel);
            }
        }
        throw new Exception(p_etkinlikModel.getEtkinlikId()+"+ nolu etkinlik sistemde tanimli değil");
    }

    @Override
    public void sil(EtkinlikModel p_etkinlikModel)  throws Exception {
        for (EtkinlikModel e2 : data) {
            if(e2.getEtkinlikId()==p_etkinlikModel.getEtkinlikId()) {
                data.remove(e2);
                return;
            }
        }
        throw new Exception(p_etkinlikModel.getEtkinlikId()+"+ nolu etkinlik sistemde tanimli değil");
    }

    @Override
    public ArrayList<EtkinlikModel> sorgula(Timestamp p_baslangic, Timestamp p_bitis){
        if(p_baslangic==null||p_bitis==null) return sorgula();
        ArrayList<EtkinlikModel> returnList = new ArrayList<EtkinlikModel>();
        if(p_baslangic.after(p_bitis))
            return returnList;
        for (EtkinlikModel e : data){
            if(
                    (e.getEtkinlikZamani().equals(p_baslangic) || e.getEtkinlikZamani().after(p_baslangic))
                            && (e.getEtkinlikZamani().equals(p_bitis) || e.getEtkinlikZamani().before(p_bitis))
            ){
                returnList.add(e);
            }
        }
        return returnList;
    }

    @Override
    public ArrayList<EtkinlikModel> sorgula(){
        return data;
    }

    @Override
    public EtkinlikModel sorgula(int p_etkinlikId){
        for (EtkinlikModel e : data) {
            if(e.getEtkinlikId()==p_etkinlikId) {
                return e;
            }
        }
        return null;
    }

    @Override
    public ArrayList<KullaniciModel> sorgulaKatilimciListesi(EtkinlikModel p_etkinlikModel){
        for (EtkinlikModel e2 : data) {
            if(e2.getEtkinlikId()==p_etkinlikModel.getEtkinlikId()) {
                return e2.getKatilimciListesi();
            }
        }
        return new ArrayList<KullaniciModel>();
    }

    @Override
    public ArrayList<EtkinlikModel> sorgula(Timestamp p_baslangic, Timestamp p_bitis, String p_kullaniciAdi){
        ArrayList<EtkinlikModel> returnList = new ArrayList<EtkinlikModel>();
        ArrayList<EtkinlikModel> list = sorgula(p_baslangic,p_bitis);
        for (EtkinlikModel e : list){
            ArrayList<KullaniciModel> katilimciListesi = e.getKatilimciListesi();
            for(KullaniciModel k : katilimciListesi){
                if(k.getKullaniciAdi().equals(p_kullaniciAdi)){
                    returnList.add(e);
                    break;
                }
            }
        }
        return returnList;
    }

    @Override
    public ArrayList<EtkinlikModel> sorgulaKayitliOlmadigim(Timestamp p_baslangic, Timestamp p_bitis, String p_kullaniciAdi){
        ArrayList<EtkinlikModel> returnList = new ArrayList<EtkinlikModel>();
        ArrayList<EtkinlikModel> list = sorgula(p_baslangic,p_bitis);
        etkinlik:
        for (EtkinlikModel e : list){
            ArrayList<KullaniciModel> katilimciListesi = e.getKatilimciListesi();
            for(KullaniciModel k : katilimciListesi){
                if(k.getKullaniciAdi().equals(p_kullaniciAdi)){
                    continue etkinlik;
                }
            }
            returnList.add(e);
        }

        return returnList;
    }

    @Override
    public int sorgulaToplamAktifEtkinlikAdedi() {
        return data.size();
    }

    @Override
    public int sorgulaToplamAktifKatilimciAdedi() {
        int toplam=0;
        for (EtkinlikModel e : data){
            ArrayList<KullaniciModel> katilimciListesi = e.getKatilimciListesi();
            toplam += katilimciListesi.size();
        }
        return toplam;
    }
}
