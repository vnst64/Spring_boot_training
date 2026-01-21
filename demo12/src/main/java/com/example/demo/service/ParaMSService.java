package com.example.demo.service;

import com.example.demo.Enum.Status;
import com.example.demo.dto.NativeQueySearch;
import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.mapper.ParaMSMapper;
import com.example.demo.repository.ParaMSRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class ParaMSService {
    @Autowired
    private ParaMSRepository paraMSRepository;

    @Autowired
    private ParaMSMapper paraMSMapper;

    @PersistenceContext
    private EntityManager entityManager;

    // getALl
    public List<ParaMSDto> getALl(){
        // lấy ra danh sách từ db
        List<ParaMS> paraMSList = paraMSRepository.findAll();

        // chuyển -> dto
        return  paraMSMapper.toDtos(paraMSList);
    }

    public ParaMSDto add(ParaMSDto paraMSDto){
        // muốn thêm trước tiên phải kiểm tra
        if(paraMSRepository.existsByMsgStandard(paraMSDto.getMsgStandard())){
            throw new RuntimeException();
        }
        // khai báo 1 tk entity để lưu thông tin client nhập vào = cách chuyển tk dto sang entity
        ParaMS paraMS = paraMSMapper.toEntity(paraMSDto);

        // lưu tk này vào db
        paraMSRepository.save(paraMS);

        // chuyển nó lại dto để hiển thị
        return paraMSMapper.toDto(paraMS);

    }

    public ParaMSDto update(Long id,ParaMSDto paraMSDto){
        //muốn update phải kiemer tra id tòn tại
        if(paraMSRepository.existsById(id) == false){
            throw new RuntimeException();
        }
        // khai báo 1 tk entity để lưu thông tin client nhập vào = cách chuyển tk dto sang entity

        ParaMS paraMS = paraMSMapper.toEntity(paraMSDto);
        paraMS.setMsgStandard(paraMSDto.getMsgStandard());
        paraMS.setWebView(paraMSDto.getWebView());
        paraMS.setParaStatus(paraMSDto.getParaStatus());
        paraMS.setActiveStatus(paraMSDto.getActiveStatus());
        paraMS.setJsonData(paraMSDto.getJsonData());
        //lưu
        paraMSRepository.save(paraMS);

        //trả về dto
        return paraMSMapper.toDto(paraMS);
    }

    public void deleteById(Long id){
        paraMSRepository.deleteById(id);
    }


    // method search trả về page
    public Page<ParaMSDto> searchBySpec(ParaMSDto dto, int page, int size) {
        //tạo đô tượng phân trang
        // page -> số trang(từ 0)
        // size -> số banr ghi mỗi trang
        Pageable pageable = PageRequest.of(page, size);

        // paraMSRepository.findAll((root, query, cb) -> hàm của của JpaSpecificationExecutor
        // root -> đại diện Entity, query -> đối tượng query Jpa, cb -> công cụ tạo điều kiện (Predicate)
        // ds tham số truyền vào + " -> " + body (code chạy) == vd : (x,y) -> x+y
        Page<ParaMS> pageEntity =  paraMSRepository.findAll((root, query, cb) -> {
           //Predicate -> interface chức năng (functional interface)
            // -> đại diện cho một điều kiện kiểm tra, nhận vào một đối tượng và trả về giá trị boolean (true/false)
            List<Predicate> predicates;

            predicates = new ArrayList<>();
            // kiểm tra đk từng field (.like, .qual....) rồi dùng .and tổng hợp
            // sau đó add vào list
            if (dto.getMsgStandard() != null) {
                predicates.add(cb.like(root.get("msgStandard"), "%" + dto.getMsgStandard() + "%"));
            }
            if (dto.getWebView() != null) {
                predicates.add(cb.equal(root.get("webView"), dto.getWebView()));
            }
            if (dto.getParaStatus() != null) {
                predicates.add(cb.equal(root.get("paraStatus"), dto.getParaStatus()));
            }
            if (dto.getActiveStatus() != null) {
                predicates.add(cb.equal(root.get("activeStatus"), dto.getActiveStatus()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        }, pageable);
        return  pageEntity.map(paraMSMapper::toDto);
    }

    public Page<NativeQueySearch> searchByNativeQuery(NativeQueySearch dto) {
        int pageNo = dto.getPageNo() <= 0 ? 0 : dto.getPageNo();
        int pageSize = dto.getPageSize() <= 0 ? 10 : dto.getPageSize();

        StringBuilder sql = new StringBuilder(
                "SELECT a.MSG_STANDARD,a.WEB_VIEW, a.PARA_STATUS,a.ACTIVE_STATUS,a.JSON_DATA FROM PARA_MESSAGE_STANDARD a WHERE 1=1 "
        );
        StringBuilder countSql = new StringBuilder(
                "SELECT COUNT(*) FROM PARA_MESSAGE_STANDARD a WHERE 1=1 "
        );
        Map<String, Object> params = new HashMap<>();

        // chỉ lọc theo msgStandard
        if (dto.getMsgStandard() != null && !dto.getMsgStandard().isEmpty()) {
            sql.append(" AND a.MSG_STANDARD LIKE :msgStandard");
            countSql.append(" AND a.MSG_STANDARD LIKE :msgStandard");
            params.put("msgStandard", "%" + dto.getMsgStandard() + "%");
        }

        Query query = entityManager.createNativeQuery(sql.toString());
        params.forEach(query::setParameter);
        query.setFirstResult(pageNo * pageSize);
        query.setMaxResults(pageSize);

        List<Object[]> rows = query.getResultList();
        List<NativeQueySearch> dtos = new ArrayList<>();
        for (Object[] row : rows) {
            Integer paraStatusValue = row[2] != null ? ((Number) row[2]).intValue() : null;
            Status paraStatusEnum = paraStatusValue != null ? Status.fromValue(paraStatusValue) : null;
            dtos.add(new NativeQueySearch((String) row[0],(Integer) row[1],paraStatusEnum, (Integer) row[3], (String) row[4] ));
        }

        Query countQuery = entityManager.createNativeQuery(countSql.toString());
        params.forEach(countQuery::setParameter);
        long total = ((Number) countQuery.getSingleResult()).longValue();

        return new PageImpl<>(dtos, PageRequest.of(pageNo, pageSize), total);
    }


}

