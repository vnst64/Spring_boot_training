package com.example.demo.service;

import com.example.demo.dto.ParaDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.repository.ParaRepo;
import jakarta.persistence.*;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParaServiceImpl implements ParaService {
    @Autowired
    private ParaRepo  paraRepo;

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<ParaMS> getAll(){
        return paraRepo.findAll();
    }

    @Override
    public ParaMS add(ParaDto paraDto){
        ParaMS paraMS = new ParaMS();
        paraMS.setWebView(paraDto.getWebView());
        paraMS.setParaStatus(paraDto.getParaStatus());
        paraMS.setActiveStatus(paraDto.getActiveStatus());
        paraMS.setMsgStandard(paraDto.getMsgStandard());
        paraMS.setJsonData(paraDto.getJsonData());

        paraRepo.save(paraMS);
        return paraMS;
    }

    @Override
    public ParaMS update(ParaDto paraDto){
        ParaMS paraMS = paraRepo.findById(paraDto.getId()).orElseThrow(() -> new RuntimeException());
        paraMS.setMsgStandard(paraDto.getMsgStandard());
        paraMS.setWebView(paraDto.getWebView());
        paraMS.setParaStatus(paraDto.getParaStatus());
        paraMS.setActiveStatus(paraDto.getActiveStatus());
        paraMS.setJsonData(paraDto.getJsonData());
        paraRepo.save(paraMS);
        return paraMS;
    }

    @Override
    public void delete(ParaDto paraDto){
        paraRepo.deleteById(paraDto.getId());
    }

    @Override
    public Page<ParaMS> searchbySpec(ParaDto paraDto){
        Pageable pageable = PageRequest.of(paraDto.getPageNo(), paraDto.getPageSize());
        Specification<ParaMS> filter = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if(paraDto.getMsgStandard() != null && !paraDto.getMsgStandard().equals("")){
                predicates.add(cb.like(root.get("msgStandard").as(String.class), "%"+paraDto.getMsgStandard()+"%"));
            }
            if(paraDto.getWebView() != null && !paraDto.getWebView().equals("")){
                predicates.add(cb.equal(root.get("webView").as(Integer.class), paraDto.getWebView()));
            }

            if(paraDto.getParaStatus() != null && !paraDto.getParaStatus().equals("")){
                predicates.add(cb.equal(root.get("paraStatus").as(Integer.class), paraDto.getParaStatus()));
            }

            if(paraDto.getActiveStatus() != null && !paraDto.getActiveStatus().equals("")){
                predicates.add(cb.equal(root.get("activeStatus").as(Integer.class), paraDto.getActiveStatus()));
            }

            if(paraDto.getJsonData() != null && !paraDto.getJsonData().equals("")){
                predicates.add(cb.like(root.get("jsonData").as(String.class), "%" + paraDto.getJsonData() + "%"));
            }
            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
        // trả về 1 list tìm theo đki lọc của spec và phân trang
        return paraRepo.findAll(filter, pageable);
    }

    @Override
    public Page<ParaMS> searchbyNat(ParaDto paraDto){
        int pageNo = paraDto.getPageNo() <= 0 ? 0 : paraDto.getPageNo();
        int pageSize = paraDto.getPageSize() <= 0 ? 10 : paraDto.getPageSize();

        // 5 bước native + EntityManager
        StringBuilder sql = new StringBuilder("select * from PARA_MESSAGE_STANDARD where 1=1 ");
        StringBuilder countSql = new StringBuilder("select count(*) from PARA_MESSAGE_STANDARD where 1=1 ");

        if (paraDto.getMsgStandard() != null && !paraDto.getMsgStandard().equals("")) {
            sql.append(" and MSG_STANDARD like :msgStandard ");
            countSql.append(" and MSG_STANDARD like :msgStandard ");
        }

        if (paraDto.getWebView() != null && !paraDto.getWebView().equals("")) {
            sql.append(" and WEB_VIEW = :webView ");
            countSql.append(" and WEB_VIEW = :webView ");
        }

        if (paraDto.getParaStatus() != null && !paraDto.getParaStatus().equals("")) {
            sql.append(" and PARA_STATUS = :paraStatus ");
            countSql.append(" and PARA_STATUS = :paraStatus ");
        }

        if (paraDto.getActiveStatus() != null && !paraDto.getActiveStatus().equals("")) {
            sql.append(" and ACTIVE_STATUS = :activeStatus ");
            countSql.append(" and ACTIVE_STATUS = :activeStatus ");
        }

        if (paraDto.getJsonData() != null && !paraDto.getJsonData().equals("")) {
            sql.append(" and JSON_DATA like :jsonData ");
            countSql.append(" and JSON_DATA like :jsonData ");
        }

        Query query = em.createNativeQuery(sql.toString(), ParaMS.class);
        Query countQuery = em.createNativeQuery(countSql.toString());

        if(paraDto.getMsgStandard() != null && !paraDto.getMsgStandard().equals("")){
            query.setParameter("msgStandard", "%" + paraDto.getMsgStandard() + "%");
            countQuery.setParameter("msgStandard", "%" + paraDto.getMsgStandard() + "%");
        }

        if(paraDto.getWebView() != null && !paraDto.getWebView().equals("")){
            query.setParameter("webView", paraDto.getWebView());
            countQuery.setParameter("webView", paraDto.getWebView());
        }

        if(paraDto.getParaStatus() != null && !paraDto.getParaStatus().equals("")){
            query.setParameter("paraStatus", paraDto.getParaStatus());
            countQuery.setParameter("paraStatus", paraDto.getParaStatus());
        }
        if(paraDto.getActiveStatus() != null && !paraDto.getActiveStatus().equals("")){
            query.setParameter("activeStatus", paraDto.getActiveStatus());
            countQuery.setParameter("activeStatus", paraDto.getActiveStatus());
        }

        if(paraDto.getJsonData() != null && !paraDto.getJsonData().equals("")){
            query.setParameter("jsonData", "%" + paraDto.getJsonData() + "%");
            countQuery.setParameter("jsonData", "%" + paraDto.getJsonData() + "%");
        }

        // Phân trang
        query.setMaxResults(pageSize); // -> limit
        query.setFirstResult(pageNo * pageSize); // -> offset

        // get result
        List<ParaMS> list = query.getResultList();
        long total = ((Number) countQuery.getSingleResult()).longValue();

        return new PageImpl<>(list, PageRequest.of(pageNo, pageSize), total);
    }

    @Override
    public Page<ParaMS> searchbySP(ParaDto paraDto){
        StoredProcedureQuery sql = em.createNamedStoredProcedureQuery("SEARCH_PARA_MESSAGE_STANDARD");
        sql.registerStoredProcedureParameter("p_msgStandard", String.class, ParameterMode.IN);
        sql.registerStoredProcedureParameter("p_webView", Integer.class, ParameterMode.IN);
        sql.registerStoredProcedureParameter("p_paraStatus", Integer.class, ParameterMode.IN);
        sql.registerStoredProcedureParameter("p_activeStatus", Integer.class, ParameterMode.IN);
        sql.registerStoredProcedureParameter("p_jsonData", String.class, ParameterMode.IN);
        sql.registerStoredProcedureParameter("p_page", Integer.class, ParameterMode.IN);
        sql.registerStoredProcedureParameter("p_size", Integer.class, ParameterMode.IN);
        sql.registerStoredProcedureParameter("p_result", void.class, ParameterMode.REF_CURSOR);


        sql.setParameter("p_msgStandard", paraDto.getMsgStandard());
        sql.setParameter("p_webView", paraDto.getWebView());
        sql.setParameter("p_paraStatus", paraDto.getParaStatus());
        sql.setParameter("p_activeStatus", paraDto.getParaStatus());
        sql.setParameter("p_jsonData", paraDto.getJsonData());
        sql.setParameter("p_page", paraDto.getPageNo());
        sql.setParameter("p_size", paraDto.getPageSize());

        // run
        sql.execute();

        sql.setFirstResult(paraDto.getPageNo() * paraDto.getPageSize());
        sql.setMaxResults(paraDto.getPageSize());

        List<ParaMS> list = sql.getResultList();
        long total = list.isEmpty() ? 0 : list.get(0).getTotal();

        return new PageImpl<>(list,PageRequest.of(paraDto.getPageNo(), paraDto.getPageSize()), total);
    }
}
