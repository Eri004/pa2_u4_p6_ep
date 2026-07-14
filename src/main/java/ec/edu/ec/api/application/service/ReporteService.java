package ec.edu.ec.api.application.service;

import ec.edu.ec.api.application.interceptors.Auditar;
import ec.edu.ec.api.application.interceptors.MedirTiempo;
import ec.edu.ec.api.domain.model.Reporte;
import ec.edu.ec.api.infrastructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@Transactional
@ApplicationScoped
public class ReporteService {
    
    @Inject
    ReporteRepositoryImpl reporteRepository;

    public List<Reporte> buscarTodos(){
        return (List<Reporte>)this.reporteRepository.listAll();
    }
    public void crearReporte(Reporte reporte) {
       this.reporteRepository.persist(reporte);
    }

    public List<Reporte> obtenerReportes() {
        return this.reporteRepository.listAll();
    }

    public Reporte obtenerReportePorId(Integer id) {
        return this.reporteRepository.findById(id);
    }

    public void actualizarReporte(Reporte reporte,Integer id) {
        Reporte reporteBase = this.reporteRepository.findById(id);
        reporteBase.setNombre(reporte.getNombre());
        reporteBase.setDescripcion(reporte.getDescripcion());
        reporteBase.setEstado(reporte.getEstado());
        reporteBase.setNombreArchivo(reporte.getNombreArchivo());
        this.reporteRepository.persist(reporteBase);
    }

    public void eliminarReporte(Integer id) {
        Reporte reporte = this.reporteRepository.findById(id);
        if (reporte != null) {
            this.reporteRepository.delete(reporte);
        }
    }
    
    
}
