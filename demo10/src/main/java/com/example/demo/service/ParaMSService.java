package com.example.demo.service;

import com.example.demo.dto.ParaMSDto;
import com.example.demo.entity.ParaMS;
import com.example.demo.mapper.ParaMSMapper;
import com.example.demo.repository.ParaMSRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParaMSService {
    // gọi đến repo để  lấy dữ liệu và xử lý nghiệp vụ
    @Autowired
    private ParaMSRepository paraMSRepository;

    // do dữ liệu muốn trả về là dto nên phải thông qua thằng mapper để chuyển đổi qua lại với entity
    @Autowired
    private ParaMSMapper paraMSMapper;

    //xử lý trả về all
    public List<ParaMSDto> findAll(){
        //Khai báo 1 list entity = repo.findAll();
        List<ParaMS> list = paraMSRepository.findAll();

        //Chuyển list này thành dto rồi in ra
        return paraMSMapper.toListDto(list);
    }

    //Vốn di khi client gửi request là đã nhập vào thông tin rồi
    //Nhiệm vụ của service chỉ là kiểm tra điều kiện và trả về dto cho controller
    public ParaMSDto add(ParaMSDto paraMSDto){
        //Kiểm tra xem msgStandard đã tốn tại hay chưa
        // method này lấy từ repo (giống như ví dụ DI driver tiêm interface car vào, trong car có method run)
        if(paraMSRepository.existsByMsgStandard(paraMSDto.getMsgStandard()) ){
            throw new RuntimeException();
        }

        // chuyển đối tượng dto client nhập vào sang entity để lưu vào db
        ParaMS paraMS = paraMSMapper.toEntity(paraMSDto);

        //lưu vào db
        paraMSRepository.save(paraMS);

        //chuyển lại ra dto để trả v
        return paraMSMapper.toDto(paraMS);

    }


    public ParaMSDto update(ParaMSDto paraMSDto, Long id){
        if(paraMSRepository.existsById(id) == false){
            throw new RuntimeException("id not found");
        }

        //Muốn update thì trước tiên phải chuyển từ dto -> entity
        ParaMS paraMS = paraMSMapper.toEntity(paraMSDto);
        paraMS.setMsgStandard(paraMSDto.getMsgStandard());
        paraMS.setWebView(paraMSDto.getWebView());
        paraMS.setParaStatus(paraMSDto.getParaStatus());
        paraMS.setActiveStatus(paraMSDto.getActiveStatus());
        paraMS.setJsonData(paraMSDto.getJsonData());
        paraMSRepository.save(paraMS);

        //chuyển lại về dto và trả về
        return paraMSMapper.toDto(paraMS);
    }

    public void deleteById(Long id){
        paraMSRepository.deleteById(id);
    }

}
