<template>
    <div class="admin-footer">
        <div class="footer-content">© 2026 协同办公系统 版本号: v1.0.0</div>
    </div>
</template>

<script setup lang="ts">

</script>

<style scoped lang="scss">
.admin-footer
{
    border-top: none !important;
    background-color: #eeee !important; 

    width: auto !important; /* 配合 left/right 自动计算 */
    display: flex !important;
    justify-content: center !important;

}
.footer-content
{
    justify-content: center;
    height: 100%;
    user-select: none;
}
</style>