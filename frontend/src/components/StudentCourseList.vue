<script setup>
import { ref, onMounted } from "vue";
import http from "@/api/http";

const props = defineProps({
  studentId: {
    type: Number,
    required: true,
  },
});
const courses = ref([]);

async function getCourses() {
  try {
    const response = await http.get("/student/" + props.studentId + "/courses");
    courses.value = response.data;
  } catch (error) {
    console.log("Failed to fetch courses:", error);
  }
}

onMounted(() => {
  getCourses();
});
</script>

<template>
  <table>
    <caption>
      選修課程
    </caption>
    <thead>
      <tr>
        <th scope="col">名稱</th>
        <th scope="col">ID</th>
        <th scope="col">學分</th>
        <th scope="col">成績</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="item in courses" :key="item.courseId">
        <th scope="row">{{ item.courseName }}</th>
        <td>{{ item.courseId }}</td>
        <td>{{ item.credit }}</td>
        <td>{{ item.score ?? "尚未登錄" }}</td>
      </tr>
    </tbody>
  </table>
</template>

<style scoped></style>
