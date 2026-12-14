package tr.edu.baskent.etkinlik.model;

import java.util.ArrayList;

public abstract class ModelAbstract {
    private static int ETKINLIK_ID_SAYACI=0;
    protected final static ArrayList data = new ArrayList();

    private int id=-1;

    protected ModelAbstract(){
        ETKINLIK_ID_SAYACI++;
        id=ETKINLIK_ID_SAYACI;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public abstract String getModelName();
}
