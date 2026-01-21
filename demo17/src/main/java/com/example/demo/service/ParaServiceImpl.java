package com.example.demo.service;

import com.example.demo.dto.ParaDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.repo.ParaRepo;
import jakarta.persistence.*;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParaServiceImpl implements ParaService {
    @Autowired
    private ParaRepo paraRepo;

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<ParaMS> getAll(){
        return paraRepo.findAll();
    }

    @Override
    public ParaMS add(ParaDto paraDto){
        ParaMS paraMS = new ParaMS();
        paraMS.setMsgStandard(paraDto.getMsgStandard());
        paraMS.setWebView(paraDto.getWebView());
        paraMS.setParaStatus(paraDto.getParaStatus());
        paraMS.setActiveStatus(paraDto.getActiveStatus());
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
        paraMS = paraRepo.save(paraMS);
        return paraMS;
    }

    @Override
    public void delete(ParaDto paraDto){
        paraRepo.deleteById(paraDto.getId());
    }

    @Override
    public Page<ParaMS> searchBySpec(ParaDto paraDto){
        Pageable  pageable = PageRequest.of(paraDto.getPageNo(), paraDto.getPageSize());
        Specification<ParaMS> filter = (root,query,cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if(paraDto.getMsgStandard()!=null && !paraDto.getMsgStandard().isBlank()){
                predicates.add(cb.like(root.get("msgStandard").as(String.class), "%" + paraDto.getMsgStandard() + "%"));
            }
            if (paraDto.getParaStatus()!=null && !paraDto.getParaStatus().equals("")){
                predicates.add(cb.equal(root.get("paraStatus").as(String.class), paraDto.getParaStatus()));
            }
            if (paraDto.getActiveStatus()!=null && !paraDto.getActiveStatus().equals("")){
                predicates.add(cb.equal(root.get("activeStatus").as(String.class), paraDto.getActiveStatus()));
            }
            if (paraDto.getJsonData()!=null && !paraDto.getJsonData().isBlank()){
                predicates.add(cb.like(root.get("jsonData").as(String.class), paraDto.getJsonData()));
            }

            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
        return paraRepo.findAll(filter,pageable);
    }

    @Override
    public Page<ParaMS> searchByNat(ParaDto paraDto){
        int pageNo = paraDto.getPageNo() <= 0 ? 0 : paraDto.getPageNo();
        int pageSize = paraDto.getPageSize() <= 0 ? 10 : paraDto.getPageSize();
        // 5 bước
        // 1: sql base
        StringBuilder sql =  new StringBuilder("select * from PARA_MESSAGE_STANDARD where 1=1 ");
        StringBuilder countsql = new StringBuilder("select count(*) from PARA_MESSAGE_STANDARD where 1=1 ");

        // 2: build dynamic if
        if(paraDto.getMsgStandard()!=null && !paraDto.getMsgStandard().isBlank()){
            sql.append(" and MSG_STANDARD like  :msgStandard ");
            countsql.append(" and MSG_STANDARD like :msgStandard ");
        }
        if(paraDto.getParaStatus()!=null && !paraDto.getParaStatus().equals("")){
            sql.append(" and PARA_STATUS = :paraStatus");
            countsql.append(" and PARA_STATUS = :paraStatus");
        }
        if(paraDto.getActiveStatus()!=null && !paraDto.getActiveStatus().equals("")){
            sql.append(" and ACTIVE_STATUS = :activeStatus");
            countsql.append(" and ACTIVE_STATUS  = :activeStatus");
        }

        if (paraDto.getJsonData()!=null && !paraDto.getJsonData().isBlank()){
            sql.append("and JSON_DATA like   :jsonData% ");
            countsql.append(" and JSON_DATA like :jsonData% ");
        }

        // 3: create native query

        Query query = em.createNativeQuery(sql.toString(),ParaMS.class);
        Query queryCount = em.createNativeQuery(countsql.toString());

        // 4: set param
        if (paraDto.getMsgStandard()!=null && !paraDto.getMsgStandard().isBlank()){
            query.setParameter("msgStandard", "%" + paraDto.getMsgStandard() + "%");
            queryCount.setParameter("msgStandard",  "%" + paraDto.getMsgStandard() + "%");
        }

        if (paraDto.getParaStatus()!=null && !paraDto.getParaStatus().equals("")){
            query.setParameter("paraStatus", paraDto.getParaStatus());
            queryCount.setParameter("paraStatus", paraDto.getParaStatus());
        }

        if (paraDto.getActiveStatus()!=null && !paraDto.getActiveStatus().equals("")){
            query.setParameter("activeStatus", paraDto.getActiveStatus());
            queryCount.setParameter("activeStatus", paraDto.getActiveStatus());
        }
        if (paraDto.getJsonData()!=null && !paraDto.getJsonData().isBlank()){
            query.setParameter("jsonData", "%" + paraDto.getJsonData() + "%");
            queryCount.setParameter("jsonData",   "%" + paraDto.getJsonData() + "%");
        }

        // 5: get result
        // paging
        query.setFirstResult(pageNo * pageSize); // -> offset
        query.setMaxResults(pageSize); // -> limit

        // get result
        List<ParaMS> list = query.getResultList(); // -> trả về 1 list
        long total = ((Number) queryCount.getSingleResult()).longValue(); // -> lấy tổng số trang

        return new PageImpl<>(list,PageRequest.of(pageNo,pageSize),total);
    }

    @Override
    // tương tự như native query + enityManager
    public Page<ParaMS> searchBySP(ParaDto paraDto){
        // 1: sql base
        StoredProcedureQuery query = em.createStoredProcedureQuery("SEARCH_PARA_MESSAGE_STANDARD",ParaMS.class);

        // 2: đăng ký tham số
        query.registerStoredProcedureParameter("p_msg_standard",String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_web_view",Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_para_status",Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_active_status",Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_json_data",String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_page",Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_size",Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_result",void.class,ParameterMode.REF_CURSOR);

        // 3: set param
        query.setParameter("p_msg_standard",paraDto.getMsgStandard());
        query.setParameter("p_web_view",paraDto.getWebView());
        query.setParameter("p_para_status",paraDto.getParaStatus());
        query.setParameter("p_active_status",paraDto.getActiveStatus());
        query.setParameter("p_json_data",paraDto.getJsonData());
        query.setParameter("p_page",paraDto.getPageNo());
        query.setParameter("p_size",paraDto.getPageSize());

        // 4: excute
        query.execute();

        // 5: paging + get result
        query.setFirstResult(paraDto.getPageNo() * paraDto.getPageSize());
        query.setMaxResults(paraDto.getPageSize());

        List<ParaMS> list = query.getResultList();
        long total = list.isEmpty() ? 0 : list.get(0).getTotal();

        return  new PageImpl<>(list,PageRequest.of(paraDto.getPageNo(),paraDto.getPageSize()),total);

    }
}
