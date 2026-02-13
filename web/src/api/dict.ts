import request from '@/utils/request';

/**
 * 根据字典类型编码查询字典数据
 * GET /api/dict/options/{dictCode}
 */
export function getDictOptions(dictCode: string) {
    return request({
        url: `/api/dict/options/${dictCode}`,
        method: 'get'
    });
}