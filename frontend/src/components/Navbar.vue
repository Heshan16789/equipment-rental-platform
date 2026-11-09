<script setup lang="ts">
import { computed } from 'vue'
import { useRouter,RouterLink } from 'vue-router'
import { clearSession,currentUser } from '../lib/api'
const router=useRouter();const user=computed(()=>currentUser())
function logout(){clearSession();router.push('/')}
</script>
<template>
<nav class="site-nav"><div class="nav-inner">
 <RouterLink to="/" class="brand"><span class="brand-mark">ER</span><span><b>Equipment Rental</b><small>Management Platform</small></span></RouterLink>
 <div class="nav-links"><RouterLink to="/">Home</RouterLink><RouterLink to="/equipment">Equipment</RouterLink><RouterLink v-if="user" to="/dashboard">Dashboard</RouterLink><RouterLink v-if="!user" to="/login" class="nav-cta">Sign In</RouterLink><button v-else class="nav-cta" @click="logout">Sign out</button></div>
</div></nav>
</template>
