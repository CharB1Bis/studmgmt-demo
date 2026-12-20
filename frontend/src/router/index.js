import { createRouter, createWebHistory } from "vue-router";

import StudentDetailView from "@/views/StudentDetailView.vue";
import StudentListView from "@/views/StudentListView.vue";
import StudentRegisterView from "@/views/StudentRegisterView.vue";
import StudentUpdateView from "@/views/StudentUpdateView.vue";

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
    {
      path: "/student/:id/update",
      name: "student-update",
      component: StudentUpdateView,
    },
    { path: "/student/register", component: StudentRegisterView },
  ],
});

export default router;
