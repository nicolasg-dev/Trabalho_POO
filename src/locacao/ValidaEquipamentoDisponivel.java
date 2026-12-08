package locacao;
import equipamentos.*;

public class ValidaEquipamentoDisponivel {
    public void validar(Equipamento e) throws LocacaoException{
        if (e.emUso()) {
            throw new LocacaoException("Equipamento em uso");
        }
            
    }
}
