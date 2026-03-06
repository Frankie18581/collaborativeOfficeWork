package com.kwkj.collaborativeoffice.controller.contract;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.PageResult;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.dto.contract.QueryDTO;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractManageVo;
import com.kwkj.collaborativeoffice.service.contract.ContractManageService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/contract")
public class ContractManageController extends BaseController {
    @Resource
    private ContractManageService contractManageService;

    /**
     * 根据条件查询合同
     */
    @GetMapping("/search")
    public RespBodyObj<Page<ContractManageVo>> findContractPageBySearch(QueryDTO query){
        Page<ContractManageVo> result=contractManageService.findContractPageBySearch(query,getUserId());
        return RespBodyObj.ok(result);
    }
}
