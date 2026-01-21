package com.example.demo.service;

import com.example.demo.dto.request.ParaMSDtoRequest;
import com.example.demo.dto.response.ParaMSDtoResponse;
import com.example.demo.entity.ParaMS;
import com.example.demo.mapper.ParaMSMappter;
import com.example.demo.repository.ParaMSRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.Predicate;
import jakarta.transaction.Transactional;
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
@Transactional
public class ParaMSServiceImpl implements ParaMSService {
    @Autowired
    private ParaMSRepository paraMSRepository;

    @Autowired
    private ParaMSMappter paraMSMappter;

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<ParaMSDtoResponse> getAll() {
        List<ParaMS> list = paraMSRepository.findAll();

        return paraMSMappter.responseToDtos(list);
    }

    @Override
    public ParaMSDtoResponse add(ParaMSDtoRequest paraMSDtoRequest) {
        if (paraMSRepository.existsByMsgStandard(paraMSDtoRequest.getMsgStandard())) {
            throw new RuntimeException();
        }
        ParaMS paraMS = new ParaMS();
        paraMS.setMsgStandard(paraMSDtoRequest.getMsgStandard());
        paraMS.setWebView(paraMSDtoRequest.getWebView());
        paraMS.setParaStatus(paraMSDtoRequest.getParaStatus());
        paraMS.setActiveStatus(paraMSDtoRequest.getActiveStatus());
        paraMS.setJsonData(paraMSDtoRequest.getJsonData());
        paraMSRepository.save(paraMS);

        return paraMSMappter.responseToDto(paraMS);
    }

    @Override
    public ParaMSDtoResponse update(Long id,ParaMSDtoRequest paraMSDtoRequest) {

        ParaMS paraMS = paraMSRepository.findById(id).orElseThrow(() -> new RuntimeException());
        paraMS.setMsgStandard(paraMSDtoRequest.getMsgStandard());
        paraMS.setWebView(paraMSDtoRequest.getWebView());
        paraMS.setParaStatus(paraMSDtoRequest.getParaStatus());
        paraMS.setActiveStatus(paraMSDtoRequest.getActiveStatus());
        paraMS.setJsonData(paraMSDtoRequest.getJsonData());
        paraMSRepository.save(paraMS);
        return paraMSMappter.responseToDto(paraMS);
    }

    @Override
    public Page<ParaMS> search(ParaMSDtoRequest paraMSDtoRequest) {
        Pageable pageable = PageRequest.of(0,10);
         Specification<ParaMS> filter = (root,query,cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if(paraMSDtoRequest.getMsgStandard() != null &&  !paraMSDtoRequest.getMsgStandard().equals("")) {
                predicates.add(cb.equal(root.get("msgStandard"), paraMSDtoRequest.getMsgStandard()));
            }
            if(paraMSDtoRequest.getParaStatus() != null && !paraMSDtoRequest.getParaStatus().equals("")) {
                predicates.add(cb.equal(root.get("paraStatus"), paraMSDtoRequest.getParaStatus()));
            }
            if(paraMSDtoRequest.getActiveStatus() != null && !paraMSDtoRequest.getActiveStatus().equals("")) {
                predicates.add(cb.equal(root.get("activeStatus"), paraMSDtoRequest.getActiveStatus()));
            }
            if(paraMSDtoRequest.getJsonData() != null &&  !paraMSDtoRequest.getJsonData().equals("")) {
                predicates.add(cb.equal(root.get("jsonData"),paraMSDtoRequest.getJsonData()));
            }

            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
        return  paraMSRepository.findAll(filter,pageable);
    }

    @Override
    // Native query
    public Page<ParaMS> nativeQuery(ParaMSDtoRequest paraMSDtoRequest) {
        // Đk cho paging
        int page = paraMSDtoRequest.getPage() <= 0 ? 0 : paraMSDtoRequest.getPage();
        int size = paraMSDtoRequest.getSize() <= 10 ? 0 : paraMSDtoRequest.getSize();

        // SQL base
        StringBuilder sql = new StringBuilder("SELECT * FROM PARA_MESSAGE_STANDARD WHERE 1=1");
        StringBuilder sqlCount = new StringBuilder("SELECT COUNT(*) FROM PARA_MESSAGE_STANDARD WHERE 1=1");
        // Build Dynamic = if
        if (paraMSDtoRequest.getMsgStandard() != null && !paraMSDtoRequest.getMsgStandard().equals("")) {
            sql.append(" AND MSG_STANDARD = :msgStandard");
            sqlCount.append(" AND MSG_STANDARD = :msgStandard");
        }
        if (paraMSDtoRequest.getParaStatus() != null &&  !paraMSDtoRequest.getParaStatus().equals("")) {
            sql.append(" AND PARA_STATUS = :paraStatus");
            sqlCount.append(" AND PARA_STATUS = :paraStatus");
        }
        if (paraMSDtoRequest.getActiveStatus() != null &&  !paraMSDtoRequest.getActiveStatus().equals("")) {
            sql.append(" AND ACTIVE_STATUS = :activeStatus");
            sqlCount.append(" AND ACTIVE_STATUS = :activeStatus");
        }
        if (paraMSDtoRequest.getJsonData() != null &&  !paraMSDtoRequest.getJsonData().equals("")) {
            sql.append(" AND JSON_DATA = :jsonData");
            sqlCount.append(" AND JSON_DATA = :jsonData");
        }

        // Create native query
        Query query = em.createNativeQuery(sql.toString(), ParaMS.class);
        Query queryCount = em.createNativeQuery(sqlCount.toString());

        // Set param

        if (paraMSDtoRequest.getMsgStandard() != null && !paraMSDtoRequest.getMsgStandard().equals("")) {
           query.setParameter("msgStandard", paraMSDtoRequest.getMsgStandard());
           queryCount.setParameter("msgStandard", paraMSDtoRequest.getMsgStandard());
        }
        if (paraMSDtoRequest.getParaStatus() != null  && !paraMSDtoRequest.getParaStatus().equals("")) {
            query.setParameter("paraStatus", paraMSDtoRequest.getParaStatus());
            queryCount.setParameter("paraStatus", paraMSDtoRequest.getParaStatus());
        }
        if (paraMSDtoRequest.getActiveStatus() != null  && !paraMSDtoRequest.getActiveStatus().equals("")) {
            query.setParameter("activeStatus", paraMSDtoRequest.getActiveStatus());
            queryCount.setParameter("activeStatus", paraMSDtoRequest.getActiveStatus());
        }
        if (paraMSDtoRequest.getJsonData() != null && !paraMSDtoRequest.getJsonData().equals("")) {
           query.setParameter("jsonData", paraMSDtoRequest.getJsonData());
           queryCount.setParameter("jsonData", paraMSDtoRequest.getJsonData());
        }

        //Paging
        query.setFirstResult(page * size);
        query.setMaxResults(size);


        // Get result
        List<ParaMS> list = query.getResultList();
        long total =((Number) queryCount.getSingleResult()).longValue();

        return new PageImpl<>(list,PageRequest.of(page,size),total);
    }



}
