//package models.repositories.dinamica.impl;
//
//import models.dtos.input.PageInputDTO;
//import models.entities.Dinamica.HechoDinamica;
//import models.repositories.dinamica.IDinamicaHechoRepository;
//import org.springframework.context.annotation.Profile;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.concurrent.atomic.AtomicLong;
//
//@Profile("Dinamica")
//@Repository
//public class DinamicaHechoRepository implements IDinamicaHechoRepository {
//    @Override
//    public List<HechoDinamica> getAllByPage(PageInputDTO paginacion) {
//        List<HechoDinamica> hechos = this.findAll();
//
//        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
//        int endIndex = Math.min(starIndex + paginacion.getLimit(), hechos.size());
//
//        return hechos.subList(starIndex, endIndex);
//    }
//
//    private List<HechoDinamica> findAll() {
//        return null;
//    }
//
//    @Override
//    public List<HechoDinamica> getHechosEditables() {
//        List<HechoDinamica> hechos = this.findAll();
//
//        return hechos.stream().filter(HechoDinamica::getSePuedeModificar).toList();
//    }
//}
