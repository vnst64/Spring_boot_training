package com.example.demo.service;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.exception.DuplicateRecordException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.ValidationException;
import com.example.demo.repository.ParaMSRepo;
import jakarta.persistence.*;
import jakarta.persistence.criteria.Predicate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParaMSServiceIpml implements ParaMSService {

    private static final Logger log = LoggerFactory.getLogger(ParaMSServiceIpml.class);
    @Autowired
    private ParaMSRepo paraMSRepo;

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<ParaMS> getParaMS() {
        return paraMSRepo.findAll();
    }

    @Override
    public ParaMS addParaMS(ParaMSDto paraMSDto) {
       if(paraMSRepo.existsParaMSByMsgStandard(paraMSDto.getMsgStandard())){
           throw new DuplicateRecordException("Msg has exsisted");
        }
        ParaMS paraMS= new ParaMS();
        paraMS.setMsgStandard(paraMSDto.getMsgStandard());
        if(paraMSDto.getWebView() == null) {
            throw new ValidationException("WebView must be either 0 or 1");
        }
        if(paraMSDto.getWebView() < 0 || paraMSDto.getWebView() > 1){
            throw new ValidationException("WebView must be either 0 or 1");
        }
        paraMS.setWebView(paraMSDto.getWebView());
        if(paraMSDto.getParaStatus() == null) {
            throw new ValidationException("ParaStatus must be between 0 and 5");
        }
        if(paraMSDto.getParaStatus() < 0 || paraMSDto.getParaStatus() > 5 ){
            throw new ValidationException("ParaStatus must be between 0 and 5");
        }
        paraMS.setParaStatus(paraMSDto.getParaStatus());
        if(paraMSDto.getActiveStatus() == null){
            throw new ValidationException("ActiveStatus must be either 0 or 1");
        }
        if(paraMSDto.getActiveStatus() < 0 || paraMSDto.getActiveStatus() > 1){
            throw new ValidationException("ActiveStatus must be either 0 or 1");
        }
        paraMS.setActiveStatus(paraMSDto.getActiveStatus());
        paraMS.setJsonData(paraMSDto.getJsonData());
        paraMSRepo.save(paraMS);

       return paraMS;
    }

    @Override
    public ParaMS updateParaMS(ParaMSDto paraMSDto) {
        ParaMS paraMS = paraMSRepo.findById(paraMSDto.getId()).orElseThrow(() -> new ResourceNotFoundException("ID not found"));
        paraMS.setMsgStandard(paraMSDto.getMsgStandard());
        if(paraMSDto.getWebView() == null) {
            throw new ValidationException("WebView must be either 0 or 1");
        }

        if(paraMSDto.getWebView() < 0 || paraMSDto.getWebView() > 1 ){
            throw new ValidationException("WebView must be either 0 or 1");
        }
        paraMS.setWebView(paraMSDto.getWebView());

        if(paraMSDto.getParaStatus() == null) {
            throw new ValidationException("ParaStatus must be between 0 and 5");
        }
        if(paraMSDto.getParaStatus() < 0 || paraMSDto.getParaStatus() > 5){
            throw new ValidationException("ParaStatus must be between 0 and 5");
        }

        if(paraMSDto.getActiveStatus() == null){
            throw new ValidationException("ActiveStatus must be either 0 or 1");
        }
        paraMS.setParaStatus(paraMSDto.getParaStatus());
        if(paraMSDto.getActiveStatus() < 0 || paraMSDto.getActiveStatus() > 1){
            throw new ValidationException("ActiveStatus must be either 0 or 1");
        }
        paraMS.setActiveStatus(paraMSDto.getActiveStatus());
        paraMS.setJsonData(paraMSDto.getJsonData());
        paraMSRepo.save(paraMS);
        return paraMS;
    }

    @Override
    public void delete(Long id) {
        ParaMS paraMS = paraMSRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("ID not found"));
        paraMSRepo.delete(paraMS);
    }

    @Override
    public Page<ParaMS> searchBySpec(ParaMSDto paraMSDto){
        Pageable pageable = PageRequest.of(paraMSDto.getPageNo(), paraMSDto.getPageSize(), Sort.by("id").ascending());
        Specification<ParaMS> filter = (root,query,cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (paraMSDto.getMsgStandard() != null && !paraMSDto.getMsgStandard().isBlank()) {
                predicates.add(
                        cb.like(
                                root.get("msgStandard"),
                                "%" + paraMSDto.getMsgStandard() + "%"
                        )
                );
            }

            if (paraMSDto.getWebView() != null) {
                predicates.add(cb.equal(root.get("webView"), paraMSDto.getWebView()));
            }

            if (paraMSDto.getParaStatus() != null) {
                predicates.add(cb.equal(root.get("paraStatus"), paraMSDto.getParaStatus()));
            }

            if (paraMSDto.getActiveStatus() != null) {
                predicates.add(cb.equal(root.get("activeStatus"), paraMSDto.getActiveStatus()));
            }

            if (paraMSDto.getJsonData() != null && !paraMSDto.getJsonData().isBlank()) {
                predicates.add(
                        cb.like(root.get("jsonData"), "%" + paraMSDto.getJsonData() + "%")
                );
            }
            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
        return paraMSRepo.findAll(filter,pageable);
    }

    @Override
    public Page<ParaMS> searchByNat(ParaMSDto paraMSDto){
        int pageNo = paraMSDto.getPageNo() <= 0 ? 0 : paraMSDto.getPageNo();
        int pageSize = paraMSDto.getPageSize()  <= 0 ? 10 : paraMSDto.getPageSize();

        // Native query + EntityManager có 5 bước + paging phải có thêm sql đếm
        //B1 : Sql Base
        StringBuilder sql=  new StringBuilder("SELECT * FROM PARA_MESSAGE_STANDARD p WHERE 1=1 ");
        StringBuilder countSql = new StringBuilder("SELECT COUNT(*) FROM PARA_MESSAGE_STANDARD p WHERE 1=1 ");

        //B2: Build dynamic = if
        if(paraMSDto.getMsgStandard()!=null && !paraMSDto.getMsgStandard().equals("")){
            sql.append("AND p.MSG_STANDARD like  :msgStandard ");
            countSql.append("AND p.MSG_STANDARD like  :msgStandard  ");
        }
        if(paraMSDto.getWebView()!=null && !paraMSDto.getWebView().equals("")){
            sql.append("AND p.WEB_VIEW = :webView ");
            countSql.append("AND p.WEB_VIEW = :webView ");
        }
        if(paraMSDto.getParaStatus()!=null && !paraMSDto.getParaStatus().equals("")){
            sql.append("AND p.PARA_STATUS = :paraStatus ");
            countSql.append("AND p.PARA_STATUS = :paraStatus ");
        }
        if(paraMSDto.getActiveStatus()!=null && !paraMSDto.getActiveStatus().equals("")){
            sql.append("AND p.ACTIVE_STATUS = :activeStatus ");
            countSql.append("AND p.ACTIVE_STATUS = :activeStatus ");
        }
        if(paraMSDto.getJsonData()!=null && !paraMSDto.getJsonData().equals("")){
            sql.append("AND p.JSON_DATA like  :jsonData  ");
            countSql.append("AND p.JSON_DATA = :jsonData ");
        }

        //B3: Create native query
        Query query = em.createNativeQuery(sql.toString(),ParaMS.class);
        Query countQuery = em.createNativeQuery(countSql.toString());

        //B4: Set param (phải khớp với if)
        if(paraMSDto.getMsgStandard()!=null && !paraMSDto.getMsgStandard().equals("")){
            query.setParameter("msgStandard","%" + paraMSDto.getMsgStandard() + "%");
            countQuery.setParameter("msgStandard","%" + paraMSDto.getMsgStandard() + "%");
        }

        if(paraMSDto.getWebView()!=null && !paraMSDto.getWebView().equals("")){
            query.setParameter("webView",paraMSDto.getWebView());
            countQuery.setParameter("webView",paraMSDto.getWebView());
        }

        if(paraMSDto.getParaStatus()!=null && !paraMSDto.getParaStatus().equals("")){
            query.setParameter("paraStatus",paraMSDto.getParaStatus());
            countQuery.setParameter("paraStatus",paraMSDto.getParaStatus());
        }

        if(paraMSDto.getActiveStatus()!=null && !paraMSDto.getActiveStatus().equals("")){
            query.setParameter("activeStatus",paraMSDto.getActiveStatus());
            countQuery.setParameter("activeStatus",paraMSDto.getActiveStatus());
        }

        if(paraMSDto.getJsonData()!=null && !paraMSDto.getJsonData().equals("")){
            query.setParameter("jsonData", "%" + paraMSDto.getJsonData() + "%");
            countQuery.setParameter("jsonData","%" + paraMSDto.getJsonData() + "%");
        }

        //Paging phải làm trc khi get result
        query.setFirstResult(pageNo*pageSize); // -> Bỏ qua page * size trang -> offset
        query.setMaxResults(pageSize); // -> limit trang

        //B5: Get result
        List<ParaMS> list = query.getResultList(); // -> Trả về list
        long total = ((Number) countQuery.getSingleResult()).longValue(); // -> Trả về tổng trang



        // Trả về 1 class PageImpl triển khai mặc định của interface Page<T>
        // Dùng khi muốn tạo đối tượng phân trang với list có sẵn thay vì lấy trực tiếp từ repo
        // Cấu trúc PageImpl<T> (content(list), pageable,...)
        return new PageImpl<> (list,PageRequest.of(pageNo,pageSize),total);

    }

    @Override
    // Tương tự như Native Query, chỉ khác chỗ đặt sql
    public Page<ParaMS> searchBySP(ParaMSDto paraMSDto){

        //B1 : SQL base
        StoredProcedureQuery query = em.createStoredProcedureQuery("SEARCH_PARA_MESSAGE_STANDARD",ParaMS.class);

        //B2 :đăng ký tham số
        query.registerStoredProcedureParameter("p_msg_standard", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_web_view", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_para_status", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_active_status", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_json_data", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_page", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_size", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_result", void.class, ParameterMode.REF_CURSOR);

        //B3 : set param
        query.setParameter("p_msg_standard", paraMSDto.getMsgStandard());
        query.setParameter("p_web_view", paraMSDto.getWebView());
        query.setParameter("p_para_status", paraMSDto.getParaStatus());
        query.setParameter("p_active_status", paraMSDto.getActiveStatus());
        query.setParameter("p_json_data", paraMSDto.getJsonData());
        query.setParameter("p_page", paraMSDto.getPageNo());
        query.setParameter("p_size", paraMSDto.getPageSize());

        //B4: run
        query.execute();

        query.setFirstResult(paraMSDto.getPageNo() * paraMSDto.getPageSize());
        query.setMaxResults(paraMSDto.getPageSize());

        List<ParaMS> list = query.getResultList();
        long total = list.isEmpty() ? 0 : list.get(0).getTotal();

        return new PageImpl<>(list,PageRequest.of(paraMSDto.getPageNo(),paraMSDto.getPageSize()),total);

    }

}
