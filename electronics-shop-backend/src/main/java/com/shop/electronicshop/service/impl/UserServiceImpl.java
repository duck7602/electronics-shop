package com.shop.electronicshop.service.impl;

import com.shop.electronicshop.entity.Role;
import com.shop.electronicshop.entity.User;
import com.shop.electronicshop.repository.IUserRepository;
import com.shop.electronicshop.dto.request.AuthRequest;
import com.shop.electronicshop.dto.request.ChangePasswordRequest;
import com.shop.electronicshop.dto.request.RegisterUserRequest;
import com.shop.electronicshop.dto.response.AuthResponse;
import com.shop.electronicshop.dto.response.UserResponse;
import com.shop.electronicshop.security.CustomUserDetail;
import com.shop.electronicshop.security.JWTUtils;
import com.shop.electronicshop.service.IUserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
public class UserServiceImpl implements IUserService {

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private JWTUtils jwtUtils;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public Page<UserResponse> findAll(int page, String username, String fullname, String email, String phone) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("id").descending());
        ///                                 page        size        sort

        Page<User> page1 = userRepository.findAll(pageable);

        Specification<User> spec = (root, query, cb) -> cb.conjunction();
        //                       select * from users                            where username = '?'



        spec = spec.and((root, query, cb) ->
                cb.like(root.get("role"), "USER"));
        // where role = 'USER'


        if (username != null && !username.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("username")), "%" + username.toLowerCase() + "%"));
            // and username like '%.....%'
        }

        if (email != null && !email.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("email")), "%" + email.toLowerCase() + "%"));
            // and email like '%.....%'
        }

        if (phone != null && !phone.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(root.get("phone"), "%" + phone + "%"));
            // and phone like '%.....%'
        }

        if (fullname != null && !fullname.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(root.get("fullName"), "%" + fullname + "%"));
            // and fullname like '%.....%'
        }
        Page<User> userPage = userRepository.findAll(spec, pageable);// select * from users where username like '%.....%' and email like '%.....%'



//        userRepository.findAll()
        return userPage.map(UserResponse::new);
    }

    @Override
    public void changeStatus(Integer id) {
        Optional<User> oUSer = userRepository.findById(id);
        if (!oUSer.isPresent()) {
            throw new RuntimeException("User not found");
        }
        User user = oUSer.get();
        String oldStatus = user.getStatus();
        String newStatus = "0".equals(oldStatus) ? "1" : "0";
        user.setStatus(newStatus);
        userRepository.save(user);
    }

    @Override
    public AuthResponse login(AuthRequest request, boolean isAdmin) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        User user;
        if (isAdmin) {
            user = userRepository.findByUsernameAndRole(request.getUsername(), Role.ADMIN);
        } else {
            user = userRepository.findByUsernameAndStatus(request.getUsername(), "0");
        }
        if (user == null) {
            throw new UsernameNotFoundException("Username not found");
        }
        String token = jwtUtils.getJWTToken(user.getUsername());
        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUsername(user.getUsername());
        return response;
    }

    @Override
    public void register(RegisterUserRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UsernameNotFoundException("Username already exists");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);
        user.setStatus("0");
        user.setAddress(request.getAddress());
        user.setFullName(request.getFullname());
        user.setPhone(request.getPhone());
        user.setEmail(request.getEmail());

        userRepository.save(user);
    }

    @Override
    public void changePassword(ChangePasswordRequest request) {
        Integer userId = ((CustomUserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getId();
        User user = userRepository.findById(userId).get();
        // kiem tra xem mat khau cu có dung ko
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw  new RuntimeException("Old password not match");
        }// kierm tra mk moi co trung voi mat khau cu ko
        if (passwordEncoder.matches(user.getPassword(), request.getNewPassword())) {
            throw  new RuntimeException("The new password must not be the same as the current password");
        }
        // ma hoa mat khau truoc khi luu
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    public void forgetPassword(RegisterUserRequest request) {
        String email = request.getEmail();
        // tu email ->> tim ra user tuong ung
        User user = userRepository.findByEmail(email);
        this.demo();
        if (user != null) {
            String newPassword = "abc123";
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
            // gui email đen ng dung
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(user.getEmail());
            mail.setSubject("Reset mật khẩu");
            mail.setText("Mật khẩu mới là: "+ newPassword);
            mailSender.send(mail);
        }
    }


    public void demo() {
        System.out.println("demo1");
        System.out.println("demo2");
        System.out.println("demo3");
        System.out.println("demo4");
    }

//    SELECT * FROM products
//    ORDER BY created_at DESC
//    LIMIT 20 OFFSET 40;
    // page:  code 2   -> thực tế : 3
    // size = 20

    // page : 3
    // size 50
    // sort: giá, asc
}
