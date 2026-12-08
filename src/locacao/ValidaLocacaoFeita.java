package locacao;
import trabalho.*;

public class ValidaLocacaoFeita {
    public void validar(Cliente c, int codigo) throws LocacaoException{
        if (c.jaAlocado(codigo)) {
            throw new LocacaoException("Equipamento já foi alocado!");
        }
            
    }
}
