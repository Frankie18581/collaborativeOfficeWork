// 管理表单数据 UI状态
import {defineStore} from "pinia";
import {ref,reactive} from "vue";
import {ElMessage} from "element-plus";
import {saveDraft, getContractDetail} from "@/api/contract";

export const useContractStore=defineStore('contract',()=>{
    // State
    const contractForm=reactive({
        id:null,
        type:'',
        name:'',
        amount:null,
        partyA:'',
        partyB:'',
        startDate:'',
        endDate:'',
        description:''
    });

    // 协办人列表
    const collaborators=ref([]);
    // UI状态
    const isEditable=ref(true);
    //是否是从模板加载的模式
    const isTemplateMode=ref(false);
    const isLoading=ref(false);

    // actions
    // 加载模板数据

    // 重置表单
    const resetForm=()=>{
        Object.assign(contractForm,{
            id:null,
            type:'',
            name:'',
            amount:null,
            partyA:'',
            partyB:'',
            startDate:'',
            endDate:''
        });
        collaborators.value=[];
        isEditable.value=true;
        isTemplateMode.value=false;
    }

    // 保存草稿
    const handleSaveDraft=async ()=>{
        if(!contractForm.name){
            ElMessage.warning('请至少填写合同名称');
            return;
        }
        isLoading.value=true;

    }
})