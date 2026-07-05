package ar.edu.utn.frba.ddsi.analisis.repositories;

import ar.edu.utn.frba.ddsi.analisis.models.clima.RegistroHistorico;
import java.util.List;
import java.util.Optional;

public interface RegistroHistoricoRepository {

  void guardar(RegistroHistorico registro);

  Optional<RegistroHistorico> buscarUltimo();

  List<RegistroHistorico> listarTodos();
}
