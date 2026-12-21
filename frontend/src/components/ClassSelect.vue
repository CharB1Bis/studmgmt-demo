<script setup>
import { ref, onMounted } from "vue";
import axios from "axios";

const classes = ref([]);
const classId = defineModel();

async function getClasses() {
  try {
    const response = await axios.get("http://localhost:8080/api/class");
    classes.value = response.data;
  } catch (error) {
    console.log("Failed to fetch classes:", error);
  }
}
onMounted(() => {
  getClasses();
});
</script>

<template>
  <label for="classId">
    <select id="classId" v-model="classId">
      <option :value="null" disabled>請選擇班級</option>
      <option v-for="item in classes" :key="item.id" :value="item.id">
        {{ item.id }} 班: {{ item.teacher }}
      </option>
    </select>
  </label>
</template>

<style scoped></style>
