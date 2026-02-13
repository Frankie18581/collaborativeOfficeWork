import { defineStore } from "pinia";
import { ref, reactive } from "vue";
import { ElMessage } from "element-plus";
import { saveDraft, getContractDetail } from "@/api/contract";

export const useContractStore = defineStore('contract', () => {
    // 初始表单状态
    const initialForm = {
        id: null,
        templateId: null,
        contractType: '',
        contractName: '',
        totalAmount: null,
        partyA: '',
        partyB: '',
        startDate: '',
        endDate: '',
        description: ''
    };

    // 合同表单
    const contractForm = reactive({ ...initialForm });
    const collaborators = ref([]);
    // 是否可编辑
    const isEditable = ref(true);
    const isTemplateMode = ref(false); // 是否处于模板填充模式
    const isLoading = ref(false);
    const refreshTrigger = ref(0); // 用于通知左侧列表刷新的计数器

    // 加载模板
    const loadTemplate = (data: any) => {
        // 解析contentJson
        let content = data.contentJson;
        if (typeof content === 'string') {
            try {
                content = JSON.parse(content);
            } catch (e) {
                console.error(e);
            }
        }

        // 填充表单（排除ID，因为这是新起草）
        Object.assign(contractForm, content);
        contractForm.id = null;
        contractForm.templateId = data.id;

        isTemplateMode.value = true;
        isEditable.value = false; // 模板加载后默认锁定，需手动点“开始编辑”
        ElMessage.success('模板加载成功，点击“开始编辑”进行填写');
    };

    // 开启编辑
    const startEditing = () => {
        isEditable.value = true;
    };

    // 重置
    const resetForm = () => {
        Object.assign(contractForm, initialForm);
        collaborators.value = [];
        isEditable.value = true;
        isTemplateMode.value = false;
    };

    // 保存草稿
    const handleSaveDraft = async () => {
        if (!contractForm.contractName) {
            ElMessage.warning('请填写合同名称');
            return;
        }
        isLoading.value = true;
        try {
            const res = await saveDraft({ ...contractForm });
            if (res.data) contractForm.id = res.data;
            ElMessage.success('草稿保存成功');
        } finally {
            isLoading.value = false;
        }
    };

    return {
        contractForm, collaborators, isEditable, isTemplateMode, isLoading, refreshTrigger,
        loadTemplate, startEditing, resetForm, handleSaveDraft
    };
});