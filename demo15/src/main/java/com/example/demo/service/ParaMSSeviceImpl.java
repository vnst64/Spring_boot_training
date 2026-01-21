package com.example.demo.service;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.repository.ParaMSRepository;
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
public class ParaMSSeviceImpl implements ParaMSService {
    @Autowired
    private ParaMSRepository paraMSRepository;

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<ParaMS> paraMSList() {
        return paraMSRepository.findAll();
    }

    @Override
    public ParaMS addParaMS(ParaMSDto paraMSDto) {
        if(paraMSRepository.existsByMsgStandard(paraMSDto.getMsgStandard())) {
            throw new RuntimeException();
        }
        ParaMS paraMS = new ParaMS();
        paraMS.setMsgStandard(paraMSDto.getMsgStandard());
        paraMS.setWebView(paraMSDto.getWebView());
        paraMS.setParaStatus(paraMSDto.getParaStatus());
        paraMS.setActiveStatus(paraMSDto.getParaStatus());
        paraMS.setJsonData(paraMSDto.getJsonData());
        paraMSRepository.save(paraMS);
        return paraMS;
    }

    @Override
    public ParaMS updateParaMS(ParaMSDto paraMSDto) {
        ParaMS paraMS = paraMSRepository.findById(paraMSDto.getId()).orElseThrow(RuntimeException::new);
        paraMS.setParaStatus(paraMSDto.getParaStatus());
        paraMS.setMsgStandard(paraMSDto.getMsgStandard());
        paraMS.setWebView(paraMSDto.getWebView());
        paraMS.setActiveStatus(paraMSDto.getParaStatus());
        paraMS.setJsonData(paraMSDto.getJsonData());
        paraMSRepository.save(paraMS);
        return paraMS;
    }

    @Override
    public void deleteParaMSById(ParaMSDto paraMSDto) {
        paraMSRepository.deleteById(paraMSDto.getId());
    }

    @Override

    // Method trả về list đã phân trang
    public Page<ParaMS> searchBySpec(ParaMSDto paraMSDto) {
        // Khai báo đối tượng phân trang
        Pageable pageable = PageRequest.of(paraMSDto.getPage(),paraMSDto.getSize());
        // Khai báo đối tượng search (1 hộp rỗng để chứa điều kiện)
        // cho nó bằng 1 biểu thức lamda để triển khai nhét đk vào hộp
        // (root, query,cb) -> {....} hiểu như cho x,y,z -> x+y+z (sau dấu -> phải thực hiện gì đó)
        // root đại diện cho Entity (ParaMS)
        // query là mô tả truy vấn (select, orderby, groupby..), code chưa dùng vì k có sắp xếp hay gì, if chỉ là kiểm tra các field có rỗng hây không
        // cb đại diện cho công cụ để tạo ra các điều kiện (Predicate) như equal, like....
        Specification<ParaMS> filter = (root,query,cb) -> {
            // Muốn thêm đc đk vào hộp thì phải tạo ra 1 list để thêm
            List<Predicate> predicates = new ArrayList<>();
            // mỗi if tương ứng 1 predicates
            if(paraMSDto.getMsgStandard() != null &&  !paraMSDto.getMsgStandard().equals("")) {
                predicates.add(cb.equal(root.get("msgStandard").as(String.class), paraMSDto.getMsgStandard()));
            }
            if(paraMSDto.getParaStatus() != null &&  !paraMSDto.getParaStatus().equals("")) {
                predicates.add(cb.equal(root.get("paraStatus").as(String.class), paraMSDto.getParaStatus()));
            }
            if(paraMSDto.getWebView() != null &&  !paraMSDto.getWebView().equals("")) {
                predicates.add(cb.equal(root.get("webView").as(String.class), paraMSDto.getWebView()));
            }
            if(paraMSDto.getActiveStatus() != null &&  !paraMSDto.getActiveStatus().equals("")) {
                predicates.add(cb.equal(root.get("activeStatus").as(String.class), paraMSDto.getActiveStatus()));
            }
            if(paraMSDto.getJsonData() != null &&  !paraMSDto.getJsonData().equals("")) {
                predicates.add(cb.equal(root.get("jsonData").as(String.class), paraMSDto.getJsonData()));
            }
            // kiểm tra đủ đk rồi nhét vào list
            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
        // trả về là tìm kiếm tất cả kết quả của hộp + phân trang
        return paraMSRepository.findAll(filter,pageable);
    }

    @Override
    // để phân trang trong native query bắt buộc phải có 2 query : lấy dữ liệu(select *) + đếm (select count())
    public Page<ParaMS> searchByNat(ParaMSDto paraMSDto) {
        // Kiểm tra đk để phân trang
        int pageNo = paraMSDto.getPage() <= 0 ? 0 : paraMSDto.getPage(); // nếu <= 0 -> mặc định 0
        int pageSize = paraMSDto.getSize() <= 0 ? 10 : paraMSDto.getSize(); // nếu <= 0 -> mặc định 10
        // Làm native query theo cách 6 với EntityManager -> @Autowired hoặc @PersistenceContext (như nhau)


        // Native query có 5 bước:

        // B1: SQL Base
        // dùng StringBuilder thay cho String để tiết kiệm bộ nhớ, giảm rác (String mỗi lần + chuỗi nó sinh ra đối tượng mới)
        // Where 1=1 -> trick lỏ giúp nối chuỗi nhanh mà k cần kiểm tra đk
        StringBuilder sql = new StringBuilder("SELECT * FROM PARA_MESSAGE_STANDARD p WHERE 1=1 "); //-> lấy dữ liệu
        StringBuilder count = new StringBuilder("SELECT COUNT(*) FROM PARA_MESSAGE_STANDARD p WHERE 1=1 ");


        // B2: Build dynamic = if
        // B1 + B2 = câu lệnh hoàn chỉnh (select * from p (b1) where abcd (b2))
        if(paraMSDto.getMsgStandard() != null &&  !paraMSDto.getMsgStandard().isBlank()) {
            //Đây là + chuỗi của StringBuilder nhưng nó k tạo ra rác như String
            sql.append("AND p.MSG_STANDARD  like % :msgStandard %" );
            count.append(" AND p.MSG_STANDARD like % :msgStandard % ");
        }

        if(paraMSDto.getParaStatus() != null ) {
            sql.append("AND p.PARA_STATUS = :paraStatus ");
            count.append(" AND p.PARA_STATUS = :paraStatus ");
        }

        if(paraMSDto.getWebView() != null ) {
            sql.append("AND p.WEB_VIEW = :webView ");
            count.append(" AND p.WEB_VIEW = :webView ");
        }

        if(paraMSDto.getActiveStatus() != null ) {
            sql.append("AND p.ACTIVE_STATUS = :activeStatus ");
            count.append(" AND p.ACTIVE_STATUS = :activeStatus ");
        }

        if(paraMSDto.getJsonData() != null &&  !paraMSDto.getJsonData().isBlank()) {
            sql.append("AND p.JSON_DATA LIKE % :jsonData %");
            count.append(" AND p.JSON_DATA Like % :jsonData %");
        }

        // B3: Create native query
        Query query = em.createNativeQuery(sql.toString(),ParaMS.class); // map vào Entity để lấy dữ liệu
        Query countQuery = em.createNativeQuery(count.toString()); // chỉ đếm nên k cần map


        // B4: Set param (bắt buộc phải khớp với if)
        if(paraMSDto.getMsgStandard() != null &&  !paraMSDto.getMsgStandard().isBlank()) {
            query.setParameter("msgStandard", paraMSDto.getMsgStandard());
            countQuery.setParameter("msgStandard", paraMSDto.getMsgStandard());
        }

        if(paraMSDto.getParaStatus() != null ) {
            query.setParameter("paraStatus", paraMSDto.getParaStatus());
            countQuery.setParameter("paraStatus", paraMSDto.getParaStatus());
        }

        if(paraMSDto.getWebView() != null ) {
            query.setParameter("webView", paraMSDto.getWebView());
            countQuery.setParameter("webView", paraMSDto.getWebView());
        }

        if (paraMSDto.getActiveStatus() != null ) {
            query.setParameter("activeStatus", paraMSDto.getActiveStatus());
            countQuery.setParameter("activeStatus", paraMSDto.getActiveStatus());
        }

        if (paraMSDto.getJsonData() != null &&  !paraMSDto.getJsonData().isBlank()) {
            query.setParameter("jsonData", paraMSDto.getJsonData());
            countQuery.setParameter("jsonData", paraMSDto.getJsonData());
        }

        //paging
        query.setFirstResult(pageNo * pageSize); // lấy từ trang nào (ví dụ 0*10 =0 -> lấy từ trang 0) ->offset
        query.setMaxResults(pageSize); // -> lấy tối đa bao trang -> limit

        // B5: get result
        List<ParaMS> list =  query.getResultList();
        long total = ((Number) countQuery.getSingleResult()).longValue();


        return new PageImpl<>(list,PageRequest.of(pageNo,pageSize),total);

    }
    @Override
    //
    public Page<ParaMS> searchBySP(ParaMSDto paraMSDto) {
        StoredProcedureQuery query =
                em.createStoredProcedureQuery("SEARCH_PARA_MESSAGE_STANDARD", ParaMS.class);

        query.registerStoredProcedureParameter("p_msg_standard", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_web_view", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_para_status", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_active_status", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_json_data", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_page", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_size", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_result", void.class, ParameterMode.REF_CURSOR);

        query.setParameter("p_msg_standard", paraMSDto.getMsgStandard());
        query.setParameter("p_web_view", paraMSDto.getWebView());
        query.setParameter("p_para_status", paraMSDto.getParaStatus());
        query.setParameter("p_active_status", paraMSDto.getActiveStatus());
        query.setParameter("p_json_data", paraMSDto.getJsonData());
        query.setParameter("p_page", paraMSDto.getPage());
        query.setParameter("p_size", paraMSDto.getSize());

        query.execute();

        query.setFirstResult(paraMSDto.getPage() * paraMSDto.getSize());
        query.setMaxResults(paraMSDto.getSize());
        List<ParaMS> data = query.getResultList(); // nếu map được entity
        long total = data.isEmpty() ? 0 : data.get(0).getTotal();

        return new PageImpl<>(data, PageRequest.of(paraMSDto.getPage(),paraMSDto.getSize()), total);
    }

}
