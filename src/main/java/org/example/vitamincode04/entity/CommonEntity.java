package org.example.vitamincode04.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;

/**
 * Các thuộc tính audit dùng chung cho những entity có cột tương ứng trong DB.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommonEntity {
    private Date createDate;
    private Date updateDate;
    private String createdBy;
    private String updatedBy;
}
