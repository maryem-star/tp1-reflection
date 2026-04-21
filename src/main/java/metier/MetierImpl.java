package metier;

import dao.IDao;

public class MetierImpl implements IMetier {
    private IDao dao;

    @Override
    public double calcul() {
        if (dao == null) return 0;
        return dao.getValue() * 2;
    }

    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
