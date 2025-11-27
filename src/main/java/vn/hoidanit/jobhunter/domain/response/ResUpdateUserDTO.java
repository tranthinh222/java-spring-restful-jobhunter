package vn.hoidanit.jobhunter.domain.response;

import lombok.Data;
import vn.hoidanit.jobhunter.util.constant.GenderEnum;
import java.time.Instant;

@Data
public class ResUpdateUserDTO {
    private long id;
    private String name;
    private int age;
    private GenderEnum gender;
    private String address;
    private Instant updatedAt;
}
