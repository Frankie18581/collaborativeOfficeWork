import { defineStore } from "pinia";
import { ref } from "vue";
import { getDictOptions } from "@/api/dict";

export const useDictStore = defineStore('dict', () => {
    // 用一个对象存储所有已加载的字典，Key 是 dictCode，Value 是选项数组
    const dictMap = ref<Record<string, any[]>>({});

    /**
     * 获取字典选项（带缓存逻辑）
     * @param dictCode 字典类型编码
     */
    const getDict = async (dictCode: string) => {
        // 如果缓存里已经有了，直接返回
        if (dictMap.value[dictCode]) {
            return dictMap.value[dictCode];
        }
        // 否则去后端查
        try {
            const res = await getDictOptions(dictCode);
            dictMap.value[dictCode] = res.data || [];
            return dictMap.value[dictCode];
        } catch (error) {
            console.error(`全局字典加载失败 [${dictCode}]:`, error);
            return [];
        }
    };

    /**
     * 刷新指定字典缓存
     */
    const refreshDict = async (dictCode: string) => {
        delete dictMap.value[dictCode];
        return await getDict(dictCode);
    };

    return { dictMap, getDict, refreshDict };
});