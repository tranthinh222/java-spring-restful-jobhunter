package vn.hoidanit.jobhunter.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity (name = "companies")
@Data
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @Column(columnDefinition = "MEDIUMTEXT")
    private String description;

    private String address;
    private String logo;
    private Instant createAt;
    private Instant updateAt;
    private String createdBy;
    private String updatedBy;

}
