package com.example.demo.service;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.mapper.ParaMSMapper;
import com.example.demo.repository.ParaMSRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.Predicate;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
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
    private ParaMSMapper paraMSMapper;

    @PersistenceContext
    private EntityManager em;

    public Specification<ParaMS> specification(ParaMSDto paraMSDto){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if(paraMSDto != null){
                if(paraMSDto.getMsgStandard() != null){
                    predicates.add(cb.equal(root.get("msgStandard"), paraMSDto.getMsgStandard()));
                }

                if(paraMSDto.getWebView() != null){
                    predicates.add(cb.equal(root.get("webView"), paraMSDto.getWebView()));
                }

                if(paraMSDto.getParaStatus() != null){
                    predicates.add(cb.equal(root.get("paraStatus"), paraMSDto.getParaStatus()));
                }
                if(paraMSDto.getActiveStatus() != null){
                    predicates.add(cb.equal(root.get("activeStatus"), paraMSDto.getActiveStatus()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
    }


    @Override
    public List<ParaMSDto> getAllParaMS() {
        // Muon lay list dto thi phai lay ra list entity trc
        List<ParaMS> list = paraMSRepository.findAll();

        return paraMSMapper.toDtos(list);
    }

    @Override
    public ParaMSDto addParaMS(ParaMSDto paraMSDto) {
        //kiem tra xem status
        if(paraMSRepository.existsByMsgStandard(paraMSDto.getMsgStandard())){
            throw new RuntimeException();
        }
        // tao 1 tk entity va gan no bang entity dc map tu tk dto ma client nhap vao
        ParaMS paraMS = paraMSMapper.toEntity(paraMSDto);

        // luu vao dto
        paraMSRepository.save(paraMS);

        // tra lai dto de tra ve man hinh tk vua them vao
        return paraMSMapper.toDto(paraMS);

    }

    @Override
    public ParaMSDto updateParaMS(Long id,ParaMSDto paraMSDto) {
        if(paraMSRepository.existsById(id) == false){
            throw new RuntimeException();
        }
        ParaMS paraMS = paraMSMapper.toEntity(paraMSDto);
        paraMS.setMsgStandard(paraMSDto.getMsgStandard());
        paraMS.setWebView(paraMSDto.getWebView());
        paraMS.setParaStatus(paraMSDto.getParaStatus());
        paraMS.setActiveStatus(paraMSDto.getActiveStatus());
        paraMS.setJsonData(paraMSDto.getJsonData());
        paraMSRepository.save(paraMS);

        return paraMSMapper.toDto(paraMS);
    }

    @Override
    public void deleteParaMS(Long id) {
        paraMSRepository.deleteById(id);
    }


    @Override
    public Page<ParaMS> searchBySpec(ParaMSDto paraMSDto, Pageable pageable) {
        Specification<ParaMS> specification = specification(paraMSDto);
        return  paraMSRepository.findAll(specification, pageable);
    }

    @Override
    public Page<ParaMS> searchByNav(ParaMS paraMS, Pageable pageable) {
        // tạo câu lệnh sql
        // nếu sử dụng String thì khi "+" chuỗi (vd : sellect * "+" from abc) nó sẽ tạo ra 1 đối tượng mới -> tạo rác, tốn bộ nhớ
        // StringBuilder dùng append sẽ thao tác trực tiếp với câu lệnh mình đang dùng
        StringBuilder sql = new StringBuilder("select * from PARA_MESSAGE_STANDARD p where 1=1 ");
        StringBuilder countSql = new StringBuilder("select count(*) from PARA_MESSAGE_STANDARD p where 1=1 ");
        Query queryCount = em.createNativeQuery(countSql.toString());
        //điều kiện search
        if(paraMS != null){
            if(paraMS.getMsgStandard() != null )  {
                sql.append(" and p.msgStandard = :msgStandard ");
                countSql.append(" and p.msgStandard = :msgStandard ");
            }
            if(paraMS.getWebView() != null  ) {
                sql.append(" and p.webView = :webView ");
                countSql.append(" and p.webView = :webView ");
            }
            if(paraMS.getParaStatus() != null  ) {
                sql.append(" and p.paraStatus = :paraStatus ");
                countSql.append(" and p.paraStatus = :paraStatus ");
            }
            if(paraMS.getActiveStatus() != null  ) {
                sql.append(" and p.activeStatus = :activeStatus ");
                countSql.append(" and p.activeStatus = :activeStatus ");
            }
        }

        Number count = (Number) queryCount.getSingleResult();

        // thêm sort từ Pageable
        // pageable.getSort().isSorted() kiểm tra xem người dung có request sắp xếp hay không (vd: localhost:8080/search?page=0&size=10&sort=id,asc)
        // nếu có thì trả về "true" và thêm câu lệnh order by để sắp xếp
        if(pageable.getSort().isSorted()){
            sql.append(" order by ");
            List<String> orderList = new ArrayList<>();
            pageable.getSort().forEach(sort -> {
                orderList.add(sort.getProperty() +  " " + (sort.isAscending() ? "ASC" : "DESC"));}
            );
            sql.append(String.join(" ", orderList));
        }

        // Query chính
        Query query = em.createNativeQuery(sql.toString(),ParaMS.class);

        if(paraMS != null){
            if(paraMS.getMsgStandard() != null){
                query.setParameter("msgStandard", paraMS.getMsgStandard());
            }
            if(paraMS.getWebView() != null){
                query.setParameter("webView", paraMS.getWebView());
            }
            if(paraMS.getParaStatus() != null){
                query.setParameter("paraStatus", paraMS.getParaStatus());
            }
            if(paraMS.getActiveStatus() != null){
                query.setParameter("activeStatus", paraMS.getActiveStatus());
            }
        }

        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        List<ParaMS> list = query.getResultList();

        return new PageImpl<>(list,pageable,count.intValue());
    }
}
