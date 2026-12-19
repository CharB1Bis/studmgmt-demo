<script setup>
import { ref, onMounted } from "vue";
import { useRoute } from "vue-router";
import axios from "axios";
const requestId = Number(useRoute().params.id);
const student = ref(null);
async function getStudent() {
  try {
    const response = await axios.get(
      "http://localhost:8080/api/student/" + requestId,
    );
    student.value = response.data;
  } catch (error) {
    console.log("Failed to fetch student:", error);
  }
}
onMounted(() => {
  getStudent();
});
</script>

<template>
  <h2>學生資料</h2>
  <div v-if="student">
    <p>Id：{{ student.id }}</p>
    <p>姓名：{{ student.name }}</p>
    <p>班級 Id：{{ student.classId }}</p>
    <RouterLink to="/student">返回列表</RouterLink>
  </div>
  <p v-else>搜尋中</p>
</template>

<style scoped></style>
