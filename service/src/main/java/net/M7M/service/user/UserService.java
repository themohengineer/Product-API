package net.M7M.service.user;


import lombok.SneakyThrows;
import net.M7M.common.exceptions.NotFoundExceptionss;
import net.M7M.common.exceptions.ValidationException;
import net.M7M.common.utils.HashUtil;
import net.M7M.dataaccess.entity.user.User;
import net.M7M.dataaccess.repository.user.PermissionRepository;
import net.M7M.dataaccess.repository.user.RoleRepository;
import net.M7M.dataaccess.repository.user.UserRepository;
import net.M7M.dto.user.LimitedUserDto;
import net.M7M.dto.user.LoginDto;
import net.M7M.dto.user.UserDto;
import net.M7M.util.JwtUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    private final JwtUtil jwtUtil;

    private final ModelMapper mapper;

    @Autowired
    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PermissionRepository permissionRepository, JwtUtil jwtUtil, ModelMapper mapper
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.jwtUtil = jwtUtil;
        this.mapper = mapper;
    }


    //متد زیر برای DTO داشتن از سمت کلاینت به سرور است!
    // یعنی برعکس قبلی ها که از سرور به کلاینت بود.


    public LimitedUserDto login(LoginDto dto) throws Exception {

        String password = HashUtil.toSHA1(dto.getPassword());

        User user = userRepository
                .findFirstByUsernameEqualsIgnoreCaseAndPassword(
                        dto.getUsername(),
                        password
                )
                .orElseThrow(NotFoundExceptionss::new);

        if (!user.getEnable()) {
            throw new ValidationException("Your user is disable. contact with support.");
        }

        LimitedUserDto result = mapper.map(user, LimitedUserDto.class);
        result.setToken(jwtUtil.generateToken(result.getUsername()));

        return result;
    }


    @SneakyThrows
    public UserDto getUserByUserName(String username){
        User user=userRepository.findFirstByUsername(username)
                .orElseThrow(NotFoundExceptionss::new);

        return mapper.map(user, UserDto.class);
    }


    @SneakyThrows
    public UserDto getUserById(Long id){
        User user=userRepository.findById(id)
                .orElseThrow(NotFoundExceptionss::new);

        return mapper.map(user, UserDto.class);
    }




}
