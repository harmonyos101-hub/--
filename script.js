const posts = [
  {
    title: "高数复盘：极限与连续的关键思路",
    author: "李同学 · 数学与统计学院",
    tag: "课程复盘",
    likes: 128,
    summary: "梳理极限运算的易错点，配合课堂例题形成问题清单。"
  },
  {
    title: "科研入门：如何阅读第一篇顶会论文",
    author: "王同学 · 计算机学院",
    tag: "学术阅读",
    likes: 96,
    summary: "从摘要到实验设置的阅读路线，给出复现思路。"
  },
  {
    title: "挑战杯项目管理：里程碑与协作分工",
    author: "陈同学 · 管理学院",
    tag: "竞赛项目",
    likes: 142,
    summary: "用看板工具拆解项目周期，确保按时完成答辩材料。"
  },
  {
    title: "实验记录：材料性能测试的一周",
    author: "赵同学 · 工学院",
    tag: "科研实践",
    likes: 75,
    summary: "记录实验流程与数据汇总模板，提升实验复现性。"
  }
];

const postsContainer = document.getElementById("posts");
const searchInput = document.getElementById("search");
const tagButtons = document.querySelectorAll(".tag");
const navToggle = document.querySelector(".nav-toggle");
const primaryNav = document.querySelector(".primary-nav");

const renderPosts = (filterTag = "全部", keyword = "") => {
  postsContainer.innerHTML = "";
  const normalized = keyword.trim();
  const filtered = posts.filter((post) => {
    const matchTag = filterTag === "全部" || post.tag === filterTag;
    const matchKeyword = normalized
      ? `${post.title}${post.author}${post.summary}`.includes(normalized)
      : true;
    return matchTag && matchKeyword;
  });

  filtered.forEach((post) => {
    const card = document.createElement("article");
    card.className = "post-card";
    card.innerHTML = `
      <span class="pill">${post.tag}</span>
      <h3>${post.title}</h3>
      <p>${post.summary}</p>
      <div class="meta">
        <small>${post.author}</small>
        <button type="button" data-likes="${post.likes}">👍 ${post.likes}</button>
      </div>
    `;

    const likeBtn = card.querySelector("button");
    likeBtn.addEventListener("click", () => {
      const current = Number(likeBtn.dataset.likes);
      const next = current + 1;
      likeBtn.dataset.likes = String(next);
      likeBtn.textContent = `👍 ${next}`;
    });

    postsContainer.appendChild(card);
  });
};

renderPosts();

searchInput.addEventListener("input", (event) => {
  const activeTag = document.querySelector(".tag.active")?.dataset.tag || "全部";
  renderPosts(activeTag, event.target.value);
});

tagButtons.forEach((button) => {
  button.addEventListener("click", () => {
    tagButtons.forEach((btn) => btn.classList.remove("active"));
    button.classList.add("active");
    renderPosts(button.dataset.tag, searchInput.value);
  });
});

navToggle.addEventListener("click", () => {
  const isOpen = primaryNav.classList.toggle("open");
  navToggle.setAttribute("aria-expanded", String(isOpen));
});

const subscribeForm = document.querySelector(".subscribe");
subscribeForm.addEventListener("submit", (event) => {
  event.preventDefault();
  subscribeForm.reset();
  alert("订阅成功！我们会将最新学习简报发送到你的邮箱。");
});
