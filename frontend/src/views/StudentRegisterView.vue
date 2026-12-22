<script setup>
import { ref } from "vue";
import { useRouter } from "vue-router";
import http from "@/api/http";
import ClassSelect from "@/components/ClassSelect.vue";

const form = ref({
  name: "",
  classId: null,
});
const errorMessage = ref("");
const router = useRouter();

async function registerStudent() {
  errorMessage.value = "";
  try {
    const response = await http.post("/student", form.value);
    console.log(response.data);

    router.push({
      name: "student-detail",
      params: { id: response.data.id },
    });
  } catch (error) {
    console.log("Failed to fetch students:", error);
    errorMessage.value = error.response?.data?.detail ?? "註冊學生失敗";
  }
}
</script>

<template>
  <h2>註冊學生</h2>
  <form @submit.prevent="registerStudent">
    <label for="name">
      學生姓名
      <input type="text" id="name" v-model="form.name" />
    </label>
    <class-select v-model="form.classId" />
    <button type="submit">註冊</button>
  </form>
  <p v-if="errorMessage" class="errorMessage">{{ errorMessage }}</p>
</template>

<style scoped>
.errorMessage {
  color: red;
}
</style>
