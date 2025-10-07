package DiagnosticoCRUD.FernandoVelasquez.Exceptions;

public class ExceptionUsuarioDuplicado extends RuntimeException {
  public String getCampoDuplicado;

  public ExceptionUsuarioDuplicado(String message) {
        super(message);
    }
}
