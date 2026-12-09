package locacao;
import trabalho.*;

public class ValidaDias {
    public void validar(int dias) throws LocacaoException{
        if (dias <= 0) {
            throw new LocacaoException("Quantidade de dias deve ser maior que 0");
        }
            
    }
}
