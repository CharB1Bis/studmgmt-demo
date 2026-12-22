<script setup>
import { ref, onMounted } from "vue";
import { useRoute, useRouter } from "vue-router";
import http from "@/api/http";

import StudentDeleteButton from "@/components/StudentDeleteButton.vue";
import StudentCourseList from "@/components/StudentCourseList.vue";

const requestId = Number(useRoute().params.id);
const student = ref(null);
const router = useRouter();

async function getStudent() {
  try {
    const response = await http.get("/student/" + requestId);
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
    <p>
      <StudentDeleteButton
        :student-id="student.id"
        @deleted="router.push('/student')"
      />
    </p>
    <RouterLink
      :to="{
        name: 'student-update',
        params: { id: requestId },
      }"
      >更新</RouterLink
    >
    <br />
    <StudentCourseList :student-id="student.id" />
    <br />
    <RouterLink to="/student">返回列表</RouterLink>
  </div>
  <p v-else>搜尋中</p>
</template>

<style scoped></style>
