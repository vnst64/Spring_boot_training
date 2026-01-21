package org.example.crud.service;

import org.example.crud.dto.ParaMSDto;
import org.example.crud.entity.ParaMS;
import org.example.crud.mapper.ParaMSMapper;
import org.example.crud.repository.ParaMSRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class ParaMSService {
    @Autowired
    private ParaMSRepository paraMSRepository;
    @Autowired
    private ParaMSMapper paraMSMapper;

    public List<ParaMS> getList(){
        // repository.findAll() luôn trả về Entity (List<Entity>).
        // Nếu method khai báo trả về List<Dto> thì Java sẽ báo lỗi biên dịch (type mismatch).
        // -> sử dụng modelMapper / mapStruct
        return paraMSRepository.findAll();
    }

    public boolean findId(Long id){
        return paraMSRepository.findById(id).isPresent();
    }

//    public ParaMS getById(Long id){
//       return paraMSRepository.findById(id).orElseThrow(() -> new RuntimeException("id existed"));
//    }


    // Kiểu dữ liệu trả về nên là dto rồi dùng mapper convert object để đảm bảo dữ liệu
    /*
    public PersonDto addPerson(PersonRequestDto dto) {
    Person person = new Person();
    person.setName(dto.getName());
    person.setAge(dto.getAge());
    Person saved = personRepository.save(person);

    // map Entity -> DTO -> map thủ công
    PersonDto result = new PersonDto();
    result.setId(saved.getId());
    result.setName(saved.getName());
    return result;
}

     */
    public ParaMSDto addPara(ParaMSDto paraMSDto){

       if(paraMSRepository.existsByMsgStandard(paraMSDto.getMsgStandard()) ){
           throw new RuntimeException("existed");
       }
        //dto -> entity
        // khai báo 1 đối tượng = đối tượng dto đã đc chuyền thành entity
        ParaMS paraMS = paraMSMapper.toEntity(paraMSDto);

       // lưu vào db
        ParaMS addParaMSDto = paraMSRepository.save(paraMS);

        // entity -> dto
        // chuyển lại entity thành dto để response
        return paraMSMapper.toDto(addParaMSDto);
    }

    public ParaMSDto updatePara(Long id,ParaMSDto paraMSDto){
        if(findId(id)){
            throw new RuntimeException("id existed");
        };
        paraMSDto.setMsgStandard(paraMSDto.getMsgStandard());
        paraMSDto.setWebView(paraMSDto.getWebView());
        paraMSDto.setParaStatus(paraMSDto.getParaStatus());
        paraMSDto.setActiveStatus(paraMSDto.getActiveStatus());
        paraMSDto.setJsonData(paraMSDto.getJsonData());

        //dto -> entity
        ParaMS paraMS = paraMSMapper.toEntity(paraMSDto);

        // lưu entity
        ParaMS updateParaMSDto = paraMSRepository.save(paraMS);

        // entity -> dto để hiển thị
        return paraMSMapper.toDto(updateParaMSDto);
    }

    public void deletePara(Long id){
        if(findId(id) == false){
            throw new RuntimeException("id doesnot exist");
        };

        paraMSRepository.deleteById(id);
    }


}
