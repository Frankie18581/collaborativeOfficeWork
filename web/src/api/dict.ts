import request from '@/utils/request';


const BASE_URL = `${import.meta.env.VITE_APP_BASE_URL}`

/**
 * 根据字典类型编码查询字典数据
 * GET /dict/options/{dictCode}
 */
export function getDictOptions(dictCode: string) {
    return request({
        url: BASE_URL + `/dict/options/${dictCode}`,
        method: 'get'
    });
}