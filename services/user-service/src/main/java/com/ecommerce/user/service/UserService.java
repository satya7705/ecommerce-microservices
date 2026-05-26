package com.ecommerce.user.service;
import com.ecommerce.user.entity.UserProfile;
import com.ecommerce.user.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service @RequiredArgsConstructor
public class UserService {
    private final UserProfileRepository repo;
    public UserProfile create(UserProfile u){ return repo.save(u); }
    public UserProfile getById(Long id){ return repo.findById(id).orElseThrow(()->new RuntimeException("User not found: "+id)); }
    public UserProfile getByUsername(String u){ return repo.findByUsername(u).orElseThrow(()->new RuntimeException("User not found: "+u)); }
    public List<UserProfile> getAll(){ return repo.findAll(); }
    public UserProfile update(Long id, UserProfile p){ UserProfile u=getById(id); u.setFirstName(p.getFirstName()); u.setLastName(p.getLastName()); u.setPhone(p.getPhone()); u.setAddress(p.getAddress()); u.setCity(p.getCity()); u.setCountry(p.getCountry()); return repo.save(u); }
    public void delete(Long id){ repo.deleteById(id); }
}
