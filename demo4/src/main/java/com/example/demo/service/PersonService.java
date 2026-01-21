package com.example.demo.service;

import com.example.demo.dto.request.PersonRequestDto;
import com.example.demo.entity.Person;
import com.example.demo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {
    // service goi den repo de lay du lieu va xu ly nghiep vu
    @Autowired
    private PersonRepository personRepository;


    // Service không trực tiếp giao tiếp với http request/response
    // nó chỉ nhận dữ liệu đã được Controller xử lý và truyê vào dưới dạng OBJECT
    // -> không quan tâm dữ liệu đến từ đâu (http,file,message queue...), chỉ nhận object và xử lý
    public Person addPerson(PersonRequestDto personRequestDto){
        // tao 1 doi tuong person
        Person person = new Person();
        // set thong tin person thong qua get tư dto
        person.setLastName(personRequestDto.getLastName());
        person.setFirstName(personRequestDto.getFirstName());
        person.setGender(personRequestDto.getGender());
        person.setSalary(personRequestDto.getSalary());
        return personRepository.save(person);
    }

    public List<Person> getPersonList(){
        return personRepository.findAll();
    }

    public Person getPersonById(Long personId){
        // findById(personId) là 1 Optional<T>, vì khi tìm theo id có thể k có
        // Optional<T> yêu cầu phải xử lý trường hợp k có dữ liệu
        return personRepository.findById(personId).orElseThrow(() -> new RuntimeException("Không tìm thấy id"));
    }

    public void deletePersonById(Long personId){
        Person person = getPersonById(personId);
            personRepository.delete(person);
            System.out.println("xóa thành công");
    }

    public Person updatePerson(PersonRequestDto personRequestDto,Long personId){
        Person person = getPersonById(personId);
        person.setLastName(personRequestDto.getLastName());
        person.setFirstName(personRequestDto.getFirstName());
        person.setGender(personRequestDto.getGender());
        person.setSalary(personRequestDto.getSalary());
        return personRepository.save(person);
    }
}
