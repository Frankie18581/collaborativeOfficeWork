package com.kwkj.collaborativeoffice.bean.entity.contract;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_collaborator")
public class ContractCollaborator extends BaseBean {
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 合同ID */
    @TableField("contract_id")
    private Long contractId;

    /** 协作人用户ID */
    @TableField("user_id")
    private Long userId;

    /** 协作人姓名 */
    @TableField("user_name")
    private String userName;
}
