<script setup>
import { ref, computed, onMounted } from "vue";
import http from "@/api/http";

const props = defineProps({
  studentId: {
    type: Number,
    required: true,
  },
});
const enrolledCourses = ref([]);
const allCourses = ref([]);
const availableCourses = computed(() =>
  allCourses.value.filter(
    (course) =>
      !enrolledCourses.value.some(
        (enrolled) => enrolled.courseId === course.courseId,
      ),
  ),
);

const enrollId = ref(null);

async function getEnrolledCourses() {
  try {
    const enrolledResponse = await http.get(
      "/student/" + props.studentId + "/courses",
    );
    enrolledCourses.value = enrolledResponse.data;
  } catch (error) {
    console.log("Failed to fetch courses:", error);
  }
}
async function getAllCourses() {
  try {
    const allResponse = await http.get("/course");
    allCourses.value = allResponse.data;
  } catch (error) {
    console.log("Failed to fetch courses:", error);
  }
}

onMounted(() => {
  getEnrolledCourses();
  getAllCourses();
});

async function enroll() {
  if (enrollId.value === null) {
    return;
  }
  if (!window.confirm("確定加選？")) {
    return;
  }
  try {
    const enrolledResponse = await await http.post(
      "/student/" + props.studentId + "/courses",
      { courseId: enrollId.value },
    );
    enrolledCourses.value = enrolledResponse.data;
    enrollId.value = null;
  } catch (error) {
    console.log("Fail to enroll:", error);
  }
}

async function withdraw(withdrawId) {
  if (!window.confirm("確定退選？")) {
    return;
  }
  try {
    await http.delete("/student/" + props.studentId + "/courses/" + withdrawId);
    getEnrolledCourses();
  } catch (error) {
    console.log("Fail to withdraw:", error);
  }
}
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
        <th scope="col">操作</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="item in enrolledCourses" :key="item.courseId">
        <th scope="row">{{ item.courseName }}</th>
        <td>{{ item.courseId }}</td>
        <td>{{ item.credit }}</td>
        <td>{{ item.score ?? "尚未登錄" }}</td>
        <td>
          <button v-if="item.score === null" @click="withdraw(item.courseId)">
            退選
          </button>
        </td>
      </tr>
    </tbody>
  </table>
  <br />
  <h2>加選課程</h2>
  <label for="course">
    <select id="course" v-model="enrollId">
      <option :value="null" disabled>請選擇課程</option>
      <option
        v-for="item in availableCourses"
        :key="item.courseId"
        :value="item.courseId"
      >
        [{{ item.courseId }}] {{ item.courseName }} ({{ item.credit }} 學分)
      </option>
    </select>
  </label>
  <button @click="enroll">加選</button>
</template>

<style scoped></style>
