// app.js - connects the page to the Java server (shows tabs, sends forms, shows results).

// Short helper to find an element by id
function $(id) {
  return document.getElementById(id);
}

// Call the Java server and return the JSON answer.
// If the server says there was an error, we throw it so the page can show it.
async function api(url, options) {
  let response;
  try {
    response = await fetch(url, options);
  } catch (e) {
    throw new Error("Cannot reach the Java server. Is WebMain still running?");
  }
  const data = await response.json();
  if (!response.ok) {
    throw new Error(data.error || "Something went wrong.");
  }
  return data;
}

// Show a message box (type is: good, warn or bad)
function showMessage(box, type, text) {
  box.className = "msg " + type;
  box.textContent = text; // textContent keeps the page safe from bad HTML
  box.hidden = false;
}

function hideMessage(box) {
  box.hidden = true;
}

// ---------- Tabs ----------
function showTab(name) {
  const tabs = document.querySelectorAll(".tab");
  for (const tab of tabs) {
    tab.classList.toggle("active", tab.dataset.tab === name);
  }
  for (const id of ["found", "lost", "all"]) {
    $("tab-" + id).hidden = id !== name;
  }
  // Leaving the admin tab locks it again
  if (name !== "all") {
    lockAdmin();
  }
}

for (const tab of document.querySelectorAll(".tab")) {
  tab.addEventListener("click", function () {
    showTab(tab.dataset.tab);
  });
}

// ---------- Database status ----------
async function checkStatus() {
  const box = $("dbStatus");
  try {
    const data = await api("/api/status");
    if (data.connected) {
      box.className = "status ok";
      box.textContent = "MySQL connected: " + data.database;
    } else {
      box.className = "status bad";
      box.textContent = "MySQL not connected: " + data.message;
    }
  } catch (e) {
    box.className = "status bad";
    box.textContent = e.message;
  }
}

// ---------- Tab 1: found item ----------
$("foundForm").addEventListener("submit", async function (event) {
  event.preventDefault();
  const form = event.target;
  const box = $("foundMsg");
  const button = form.querySelector("button");
  hideMessage(box);
  button.disabled = true;
  try {
    const body = new URLSearchParams(new FormData(form));
    const data = await api("/api/found", { method: "POST", body: body });
    showMessage(box, "good", data.message);
    form.reset();
  } catch (e) {
    showMessage(box, "bad", e.message);
  }
  button.disabled = false;
});

// ---------- Tab 2: lost item ----------
// Build one result card with the finder's details
function makeCard(item) {
  const card = document.createElement("div");
  card.className = "card";

  const title = document.createElement("h3");
  title.textContent = item.itemName + " (" + item.colour + ")";
  card.appendChild(title);

  const list = document.createElement("dl");
  const rows = [
    ["Found at", item.location],
    ["Finder", item.finderName],
    ["Phone", item.phone],
    ["Email", item.email],
  ];
  for (const row of rows) {
    const dt = document.createElement("dt");
    dt.textContent = row[0];
    const dd = document.createElement("dd");
    dd.textContent = row[1];
    list.appendChild(dt);
    list.appendChild(dd);
  }
  card.appendChild(list);
  return card;
}

$("lostForm").addEventListener("submit", async function (event) {
  event.preventDefault();
  const form = event.target;
  const box = $("lostMsg");
  const results = $("lostResults");
  const button = form.querySelector("button");
  hideMessage(box);
  results.innerHTML = "";
  button.disabled = true;
  try {
    const body = new URLSearchParams(new FormData(form));
    const data = await api("/api/search", { method: "POST", body: body });

    // FOUND = green, POSSIBLE = orange, NOT FOUND = red
    let type = "bad";
    if (data.status === "FOUND") {
      type = "good";
    } else if (data.status === "POSSIBLE") {
      type = "warn";
    }
    showMessage(box, type, data.message);

    for (const item of data.matches) {
      results.appendChild(makeCard(item));
    }
  } catch (e) {
    showMessage(box, "bad", e.message);
  }
  button.disabled = false;
});

// ---------- Tab 3: all items (admin only) ----------
// The password is kept only in this variable (never saved) while the admin is unlocked.
let adminPassword = "";

// Hide the table and show the password form again
function lockAdmin() {
  adminPassword = "";
  $("adminView").hidden = true;
  $("allTable").hidden = true;
  $("allTable").querySelector("tbody").innerHTML = "";
  $("adminForm").hidden = false;
  $("adminForm").reset();
  hideMessage($("allMsg"));
}

// Ask the server for all items. The server checks the password.
async function loadAllItems(password) {
  const box = $("allMsg");
  const table = $("allTable");
  const body = table.querySelector("tbody");
  hideMessage(box);
  body.innerHTML = "";
  try {
    const items = await api("/api/admin/items", {
      method: "POST",
      body: new URLSearchParams({ password: password }),
    });
    adminPassword = password;
    $("adminForm").hidden = true;
    $("adminView").hidden = false;
    if (items.length === 0) {
      table.hidden = true;
      showMessage(box, "warn", "No found items have been saved yet.");
      return;
    }
    table.hidden = false;
    items.forEach(function (item, index) {
      const tr = document.createElement("tr");
      const cells = [index + 1, item.itemName, item.colour, item.location,
                     item.finderName, item.phone, item.email];
      for (const value of cells) {
        const td = document.createElement("td");
        td.textContent = value;
        tr.appendChild(td);
      }
      body.appendChild(tr);
    });
  } catch (e) {
    showMessage(box, "bad", e.message);
  }
}

$("adminForm").addEventListener("submit", function (event) {
  event.preventDefault();
  loadAllItems(new FormData(event.target).get("password"));
});
$("refreshBtn").addEventListener("click", function () {
  loadAllItems(adminPassword);
});
$("lockBtn").addEventListener("click", lockAdmin);

// Check the database when the page opens
checkStatus();
