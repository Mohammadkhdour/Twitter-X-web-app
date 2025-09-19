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