package com.kwkj.collaborativeoffice.controller.sysdict;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.entity.dict.SysDict;
import com.kwkj.collaborativeoffice.service.sysdict.SysDictService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dict")
public class SysDictController extends BaseController {
    @Resource
    private SysDictService sysDictService;

    /**
     * 根据字典类型编码 查询字典数据
     */
    @GetMapping("/options/{dictCode}")
    public RespBodyObj<List<SysDict>> getOptionsByCode(@PathVariable String dictCode){
        List<SysDict> options=sysDictService.findOptionsByCode(dictCode);
        return RespBodyObj.ok(options);
    }
}
