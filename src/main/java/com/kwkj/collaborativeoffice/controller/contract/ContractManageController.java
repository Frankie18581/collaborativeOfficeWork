package com.kwkj.collaborativeoffice.controller.contract;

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
@RequestMapping("/api/contract/search")
public class ContractManageController extends BaseController {
    @Resource
    private ContractManageService contractManageService;

    /**
     * 根据条件查询合同
     */
    @GetMapping
    public RespBodyObj<PageResult<ContractManageVo>> listContracts(QueryDTO query){
        PageResult<ContractManageVo> result=contractManageService.getContractList(query,getUserId());
        return RespBodyObj.ok(result);
    }
}
