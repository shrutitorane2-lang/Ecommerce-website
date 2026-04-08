const USERS_KEY = "shopEasyUsers";
const CURRENT_USER_KEY = "currentUser";

function readUsers() {
  const raw = localStorage.getItem(USERS_KEY);
  if (!raw) {
    return [];
  }

  try {
    const users = JSON.parse(raw);
    return Array.isArray(users) ? users : [];
  } catch (error) {
    return [];
  }
}

function saveUsers(users) {
  localStorage.setItem(USERS_KEY, JSON.stringify(users));
}

function showMessage(element, text, type) {
  element.textContent = text;
  element.className = `form-message ${type}`;
}

function handleSignup() {
  const form = document.getElementById("signupForm");
  if (!form) {
    return;
  }

  const message = document.getElementById("signupMessage");

  form.addEventListener("submit", (event) => {
    event.preventDefault();

    const name = form.name.value.trim();
    const email = form.email.value.trim().toLowerCase();
    const password = form.password.value;

    if (!name || !email || password.length < 6) {
      showMessage(message, "Please enter valid details.", "error");
      return;
    }

    const users = readUsers();
    const alreadyExists = users.some((user) => user.email === email);

    if (alreadyExists) {
      showMessage(message, "Email already registered. Please login.", "error");
      return;
    }

    users.push({ name, email, password });
    saveUsers(users);

    localStorage.setItem(CURRENT_USER_KEY, email);

    showMessage(message, "Signup successful! Redirecting to home...", "success");
    form.reset();

    setTimeout(() => {
      window.location.href = "index.html";
    }, 900);
  });
}

function handleLogin() {
  const form = document.getElementById("loginForm");
  if (!form) {
    return;
  }

  const message = document.getElementById("loginMessage");

  form.addEventListener("submit", (event) => {
    event.preventDefault();

    const email = form.email.value.trim().toLowerCase();
    const password = form.password.value;

    const users = readUsers();
    const user = users.find((entry) => entry.email === email && entry.password === password);

    if (!user) {
      showMessage(message, "Invalid email or password.", "error");
      return;
    }

    localStorage.setItem(CURRENT_USER_KEY, user.email);

    showMessage(message, `Welcome ${user.name}! Redirecting to home...`, "success");

    setTimeout(() => {
      window.location.href = "index.html";
    }, 800);
  });
}

handleSignup();
handleLogin();
