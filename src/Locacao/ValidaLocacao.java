package Locacao;
import Equipamentos.*;

public class ValidaLocacao {
    public void validar(Equipamento e) throws LocacaoException{
        if (e.emUso()) {
            throw new LocacaoException("Equipamento em uso");
        }
            
    }
}
