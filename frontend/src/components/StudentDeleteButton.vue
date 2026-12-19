<script setup>
import axios from "axios";

const props = defineProps({
  studentId: {
    type: Number,
    required: true,
  },
});
const emit = defineEmits(["deleted"]);

async function deleteStudent() {
  const requestId = props.studentId;
  if (!window.confirm("確定刪除學生？")) {
    return;
  }

  try {
    const response = await axios.delete(
      "http://localhost:8080/api/student/" + requestId,
    );

    console.log("delete sccessfully!");
    emit("deleted", props.studentId);
  } catch (error) {
    console.log("Failed to delete student:", error);
  }
}
</script>

<template>
  <button @click="deleteStudent">刪除學生</button>
</template>

<style scoped></style>
