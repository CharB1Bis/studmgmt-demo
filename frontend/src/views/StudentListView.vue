<script setup>
import { ref, onMounted } from "vue";
import axios from "axios";
import StudentDeleteButton from "@/components/StudentDeleteButton.vue";

const students = ref([]);

async function getStudents() {
  try {
    const response = await axios.get("http://localhost:8080/api/student");
    students.value = response.data;
  } catch (error) {
    console.log("Failed to fetch students:", error);
  }
}
onMounted(() => {
  getStudents();
});
</script>

<template>
  <table>
    <caption>
      所有學生
    </caption>
    <thead>
      <tr>
        <th scope="col">學生 Id</th>
        <th scope="col">學生姓名</th>
        <th scope="col">班級 Id</th>
        <th scope="col">詳情</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="student in students" :key="student.id">
        <th scope="row">{{ student.id }}</th>
        <td>{{ student.name }}</td>
        <td>{{ student.classId }}</td>
        <td>
          <RouterLink
            :to="{
              name: 'student-detail',
              params: { id: student.id },
            }"
            >詳情</RouterLink
          >
        </td>
        <td>
          <StudentDeleteButton
            :student-id="student.id"
            @deleted="getStudents"
          />
        </td>
      </tr>
    </tbody>
  </table>
</template>

<style scoped></style>
