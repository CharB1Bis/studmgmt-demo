<script setup>
import NavBar from "./components/NavBar.vue";
import StudentListView from "./views/StudentListView.vue";
</script>

<template>
  <h1>Student Management System™</h1>
  <NavBar />
  <main><RouterView /></main>
</template>

<style scoped></style>
