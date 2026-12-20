<script setup>
import { ref, onMounted } from "vue";
import { useRoute, useRouter } from "vue-router";
import axios from "axios";

const requestId = Number(useRoute().params.id);
const form = ref({
  name: "",
  classId: null,
});
const errorMessage = ref("");
const router = useRouter();
const isFetched = ref(false);

async function getStudent() {
  try {
    const response = await axios.get(
      "http://localhost:8080/api/student/" + requestId,
    );
    form.value = {
      name: response.data.name,
      classId: response.data.classId,
    };
    isFetched.value = true;
  } catch (error) {
    console.log("Failed to fetch student:", error);
  }
}
async function updateStudent() {
  errorMessage.value = "";
  try {
    const response = await axios.patch(
      "http://localhost:8080/api/student/" + requestId,
      form.value,
    );
    console.log(response.data);

    router.push({
      name: "student-detail",
      params: { id: response.data.id },
    });
  } catch (error) {
    console.log("Failed to fetch students:", error);
    errorMessage.value = error.response?.data?.detail ?? "更新學生失敗";
  }
}
onMounted(() => {
  getStudent();
});
</script>

<template>
  <h2>修改學生資料</h2>

  <form v-if="isFetched" @submit.prevent="updateStudent">
    <p>學生 ID：{{ requestId }}</p>
    <p>
      <label for="name">
        學生姓名：
        <input type="text" id="name" v-model="form.name" />
      </label>
    </p>
    <p>
      <label for="classId">
        班級 ID：
        <input type="number" id="classId" v-model="form.classId" />
      </label>
    </p>
    <p>
      <button type="submit">更新</button>
      <RouterLink
        :to="{
          name: 'student-detail',
          params: { id: requestId },
        }"
        >返回</RouterLink
      >
    </p>
  </form>
  <p v-else>搜尋中</p>
  <p v-if="errorMessage" class="errorMessage">{{ errorMessage }}</p>
</template>

<style scoped></style>
