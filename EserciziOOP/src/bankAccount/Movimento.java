package bankAccount;

import java.util.Date;

public class Movimento {
    TipoMovimento operazione;
    Date data;
    int importo;
    
    public Movimento(TipoMovimento operazione, Date data, int importo){    
        this.setOperazione(operazione);
        this.setData(data);
        this.setImporto(importo);
    }

    public TipoMovimento getOperazione() {
        return operazione;
    }

    private void setOperazione(TipoMovimento operazione) {
        if (operazione == null) {
            throw new IllegalArgumentException("Operazione nulla");
        }
        this.operazione = operazione;
    }

    public Date getData() {
        return data;
    }

    private void setData(Date data) {
        if (data == null) {
            throw new IllegalArgumentException("Data nulla");
        }
        this.data = data;
    }

    public int getImporto() {
        return importo;
    }

    private void setImporto(int importo) {
        if (importo > 0) {
            this.importo = importo;
        } else {
            throw new IllegalArgumentException("Importo non valido");
        }
    }

    @Override
    public String toString() {
        return "Movimento [operazione=" + operazione + ", data=" + data + ", importo=" + importo + "]";
    }
}
