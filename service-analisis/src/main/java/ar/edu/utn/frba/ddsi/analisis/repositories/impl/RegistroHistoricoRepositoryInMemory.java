package ar.edu.utn.frba.ddsi.analisis.repositories.impl;

import ar.edu.utn.frba.ddsi.analisis.models.clima.RegistroHistorico;
import ar.edu.utn.frba.ddsi.analisis.repositories.RegistroHistoricoRepository;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Repository;

@Repository
public class RegistroHistoricoRepositoryInMemory implements RegistroHistoricoRepository {

  private final List<RegistroHistorico> registros = new CopyOnWriteArrayList<>();

  @Override
  public void guardar(RegistroHistorico registro) {
    registros.add(registro);
  }

  @Override
  public Optional<RegistroHistorico> buscarUltimo() {
    if (registros.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(registros.get(registros.size() - 1));
  }

  @Override
  public List<RegistroHistorico> listarTodos() {
    return List.copyOf(registros);
  }
}
