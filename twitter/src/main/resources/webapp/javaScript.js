  function toggleButton(textarea, buttonId) {
    const button = document.getElementById(buttonId);
    const hasText = textarea.value.trim().length > 0;

    if (hasText) {
      button.disabled = false;
      button.classList.remove('disabled');
    } else {
      button.disabled = true;
      button.classList.add('disabled');
    }
  }

  function toggleTheme() {
  const currentTheme = document.documentElement.getAttribute("data-bs-theme");
  const newTheme = currentTheme === "dark" ? "light" : "dark";
  const label = document.querySelector('label[for="themeSwitch"]');
  label.textContent = newTheme === "light" ? "Light Mode" : "Dark Mode";
  document.documentElement.setAttribute("data-bs-theme", newTheme);
}

function toggleLikeButton(button) {
button.classList.toggle('btn-outline-secondary');
  button.classList.toggle('btn-primary');
}

function toggleSearchBox2() {
  if(window.getComputedStyle(document.getElementById('searchBox')).display!=='none'){
    document.getElementById('searchBox').focus();
  }
  else{
  document.getElementById('searchBox2').classList.toggle('d-none');
   document.getElementById('searchBox2').focus();
  }
}

document.addEventListener("DOMContentLoaded", function() {

  const input1 = document.getElementById("searchBox");
  const div1 = document.getElementById("results");

  const input2 = document.getElementById("searchBox2");
  const div2 = document.getElementById("resultsSmallPage");

  div1.innerHTML = "";
  div2.innerHTML = "";

  let isMouseOverDiv1 = false;

  div1.addEventListener("mouseenter", () => isMouseOverDiv1 = true);
  div1.addEventListener("mouseleave", () => isMouseOverDiv1 = false);

  let isMouseOverDiv2 = false;

  div2.addEventListener("mouseenter", () => isMouseOverDiv2 = true);
  div2.addEventListener("mouseleave", () => isMouseOverDiv2 = false);


  input1.addEventListener("blur", function() {
    if (document.getElementById("searchBox").value.trim()=="" || !div1.matches(':hover')) {
      div1.innerHTML = "";
    }
  });

  input2.addEventListener("blur", function() {
    if (document.getElementById("searchBox2").value.trim()=="" || !div2.matches(':hover')) {
      div2.innerHTML = "";
    }
  });
});