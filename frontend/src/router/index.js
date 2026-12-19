import { createRouter, createWebHistory } from "vue-router";

import StudentListView from "@/views/StudentListView.vue";
import StudentDetailView from "@/views/StudentDetailView.vue";
import StudentRegisterView from "@/views/StudentRegisterView.vue";

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: "/" },
    { path: "/student", component: StudentListView },
    {
      path: "/student/:id",
      name: "student-detail",
      component: StudentDetailView,
    },
    { path: "/student/register", component: StudentRegisterView },
  ],
});

export default router;
