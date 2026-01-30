<script setup lang="ts">
import NavBar from '@/components/NavBar.vue'
import TopHeader from '@/components/TopHeader.vue'
import Footer from '@/components/Footer.vue'
</script>

<template>
    <div class="admin-layout">
        <NavBar/>
        <TopHeader/>
        
        <div class="layout-main">
            <div class="main-wrapper">
                <div class="main-content">
                    <!-- 路由出口 -->
                    <router-view v-slot="{ Component }">
                        <transition name="fade-slide" mode="out-in">
                            <component :is="Component" />
                        </transition>
                    </router-view>
                </div>
            </div>
            <Footer/>
        </div>
    </div>
</template>

<style scoped lang="scss">
.main-wrapper
{
    padding-top:$header-height;
    padding-bottom: $footer-height;
}

.layout-main
{
    background-color: #eeee;
}

</style>