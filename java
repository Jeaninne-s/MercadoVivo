/* =========================================================
   BASE DE DATOS SIMULADA DEL MERCADO VIDO
   (Actualizable dinámicamente para catálogos y ferias)
========================================================= */
const mercadoData = {
  usuario: {
    nombre: "María",
    perfil: "familia",
    historial: ["Verduras Orgánicas", "Feria Gastronómica"]
  },
  locales: [
    {
      id: "P-01",
      nombre: "Huerta Doña Rosa",
      rubro: "Frutas y Verduras",
      abierto: true,
      horario: "07:00 AM - 08:30 PM",
      distancia: "A 25m de Puerta Principal",
      pagos: "Yape, Plin, Tarjeta y Efectivo",
      facilidades: "Pasillo ancho, entrega en bolsa ecológica",
      destacado: "Tomate italiano, palta fuerte y espinaca fresca",
      coords: { top: "30%", left: "22%" }
    },
    {
      id: "P-02",
      nombre: "Avícola El Buen Pollo",
      rubro: "Carnes y Aves",
      abierto: true,
      horario: "06:30 AM - 07:30 PM",
      distancia: "A 40m (Pasillo Central)",
      pagos: "Yape, Plin y Efectivo",
      facilidades: "Corte limpio a pedido sin costo",
      destacado: "Pechuga fileteada, pollo de corral y huevos pardos",
      coords: { top: "32%", left: "65%" }
    },
    {
      id: "P-03",
      nombre: "Panadería Artesanal Trigo Vivo",
      rubro: "Panadería y Lácteos",
      abierto: true,
      horario: "06:00 AM - 09:00 PM",
      distancia: "A 15m de Puerta Principal",
      pagos: "Todos los medios de pago",
      facilidades: "Atención preferencial adulto mayor",
      destacado: "Pan integral de masa madre, queso fresco artesanal",
      coords: { top: "70%", left: "30%" }
    },
    {
      id: "P-04",
      nombre: "Pescadería Puerto Azul",
      rubro: "Pescados y Mariscos",
      abierto: false,
      horario: "06:00 AM - 02:00 PM",
      distancia: "A 55m (Zona Norte)",
      pagos: "Yape, Plin y Efectivo",
      facilidades: "Cadena de frío certificada",
      destacado: "Bonito fresco, filete de perico (Vuelve mañana 6 AM)",
      coords: { top: "72%", left: "72%" }
    }
  ],
  temporada: [
    { nombre: "Palta Fuerte", precio: "S/ 7.50 / kg", puesto: "Huerta Doña Rosa", beneficio: "Ideal para desayunos rápidos y ensaladas" },
    { nombre: "Mandarina sin pepa", precio: "S/ 4.20 / kg", puesto: "Huerta Doña Rosa", beneficio: "Rica en vitamina C, cosecha de esta semana" },
    { nombre: "Queso Fresco Andino", precio: "S/ 18.00 / kg", puesto: "Panadería Artesanal Trigo Vivo", beneficio: "Bajo en sal, ideal para toda la familia" }
  ],
  recetas: [
    {
      titulo: "Ensalada Power de 10 Minutos",
      tiempo: "10 min • Ideal post-trabajo",
      ingredientes: "1 palta fuerte, 2 tomates, queso fresco y pechuga a la plancha.",
      puestos: ["Huerta Doña Rosa", "Avícola El Buen Pollo"]
    },
    {
      titulo: "Sopa Nutritiva de Verduras y Pollo",
      tiempo: "25 min • Familiar y reconfortante",
      ingredientes: "1/2 pollo trozado, zanahoria, apio, papa amarilla y espinaca.",
      puestos: ["Avícola El Buen Pollo", "Huerta Doña Rosa"]
    }
  ],
  ferias: [
    {
      id: "F-01",
      titulo: "Feria de Productores Orgánicos y Miel",
      fecha: "Sábado 12 de Diciembre • 09:00 AM - 03:00 PM",
      lugar: "Explanada Central Mercado Vido",
      presupuesto: "Ingreso libre • Productos desde S/ 5.00",
      actividades: "Degustación gratuita de miel, venta directa sin intermediarios y zona de descanso con sombra.",
      normas: "Se permite ingreso con coches de bebé y sillas de ruedas. Traer bolsa reutilizable."
    },
    {
      id: "F-02",
      titulo: "Taller Familiar: Biohuerto en Casa",
      fecha: "Domingo 13 de Diciembre • 11:00 AM",
      lugar: "Sala Comunitaria (Nivel 1 - Acceso por rampa)",
      presupuesto: "Costo simbólico S/ 10.00 (Incluye maceta y semillas)",
      actividades: "Aprende a cultivar hierbas aromáticas en espacios pequeños junto a tus hijos o nietos.",
      normas: "Cupos limitados a 25 personas. Registro previo recomendado."
    }
  ]
};

/* =========================================================
   PASOS DEL TUTORIAL INTERACTIVO (ONBOARDING)
========================================================= */
const tutorialSteps = [
  {
    icon: "🏪",
    title: "1. Revisa qué puestos están abiertos",
    desc: "En la parte superior verás horarios, productos de temporada y recetas. Así no vienes por gusto si un puesto ya cerró."
  },
  {
    icon: "🤖",
    title: "2. Usa el Mapa y el Asistente Vido",
    desc: "Toca cualquier punto del mapa para ver dónde queda el puesto, si acepta Yape/Tarjeta o escribe al chat qué deseas comprar."
  },
  {
    icon: "🛒",
    title: "3. Haz tu Pedido Anticipado",
    desc: "Si tienes poco tiempo o prefieres no hacer fila, presiona 'Hacer Pedido Anticipado' y el casero tendrá tu bolsa lista."
  }
];

let currentTutStep = 0;

/* =========================================================
   INICIALIZACIÓN Y EVENTOS PRINCIPALES
========================================================= */
document.addEventListener("DOMContentLoaded", () => {
  initLogin();
  initTutorial();
  initTabs();
  renderMapPins();
  initChatbot();
  initModals();
  populateOrderStores();
});

/* --- 1. LÓGICA DE LOGIN OBLIGATORIO --- */
function initLogin() {
  const loginForm = document.getElementById("login-form");
  loginForm.addEventListener("submit", (e) => {
    e.preventDefault();
    const nameInput = document.getElementById("user-name").value.trim();
    const profileInput = document.getElementById("user-profile").value;

    mercadoData.usuario.nombre = nameInput || "María";
    mercadoData.usuario.perfil = profileInput;

    // Adaptar interfaz según perfil (Ej. Adulto mayor = letra grande)
    if (profileInput === "mayor") {
      document.body.classList.add("senior-mode");
    } else {
      document.body.classList.remove("senior-mode");
    }

    // Actualizar nombre en cabecera e IA
    document.getElementById("header-username").textContent = mercadoData.usuario.nombre;
    updateAIGreeting();

    // Cerrar login y abrir tutorial obligatorio
    document.getElementById("login-overlay").classList.remove("active");
    currentTutStep = 0;
    renderTutorialStep();
    document.getElementById("tutorial-overlay").classList.add("active");
  });
}

/* --- 2. LÓGICA DEL TUTORIAL INTERACTIVO --- */
function initTutorial() {
  const prevBtn = document.getElementById("tut-prev");
  const nextBtn = document.getElementById("tut-next");

  prevBtn.addEventListener("click", () => {
    if (currentTutStep > 0) {
      currentTutStep--;
      renderTutorialStep();
    }
  });

  nextBtn.addEventListener("click", () => {
    if (currentTutStep < tutorialSteps.length - 1) {
      currentTutStep++;
      renderTutorialStep();
    } else {
      document.getElementById("tutorial-overlay").classList.remove("active");
      addBotMessage(`¡Listo, ${mercadoData.usuario.nombre}! ¿Qué te gustaría comprar o consultar hoy?`);
    }
  });
}

function renderTutorialStep() {
  const step = tutorialSteps[currentTutStep];
  document.getElementById("tut-indicator").textContent = `Paso ${currentTutStep + 1} de ${tutorialSteps.length}`;
  document.getElementById("tut-icon").textContent = step.icon;
  document.getElementById("tut-title").textContent = step.title;
  document.getElementById("tut-desc").textContent = step.desc;

  document.getElementById("tut-prev").disabled = currentTutStep === 0;
  document.getElementById("tut-next").textContent =
    currentTutStep === tutorialSteps.length - 1 ? "¡Empezar a usar!" : "Siguiente";
}

/* --- 3. PESTAÑAS SUPERIORES (LOCALES, TEMPORADA, RECETAS, FERIAS, NORMAS) --- */
function initTabs() {
  const tabBtns = document.querySelectorAll(".tab-btn");
  tabBtns.forEach((btn) => {
    btn.addEventListener("click", () => {
      tabBtns.forEach((b) => b.classList.remove("active"));
      btn.classList.add("active");
      renderTabContent(btn.dataset.tab);
    });
  });

  // Render inicial: Locales y Horarios
  renderTabContent("locales");
}

function renderTabContent(tab) {
  const container = document.getElementById("tab-content-area");

  if (tab === "locales") {
    container.innerHTML = `
      <div class="section-header">
        <div>
          <h2>🏪 Locales y Cronograma de Atención</h2>
          <p>Consulta horarios en tiempo real, pasarelas de pago y ubicación exacta.</p>
        </div>
        <span class="tag-yellow">3 de 4 puestos abiertos ahora</span>
      </div>
      <div class="cards-grid">
        ${mercadoData.locales.map(local => `
          <article class="item-card">
            <div>
              <span class="status-badge ${local.abierto ? "status-open" : "status-closed"}">
                ${local.abierto ? "● Abierto ahora" : "● Cerrado"}
              </span>
              <h3 style="margin-top:0.5rem">${local.nombre} (${local.id})</h3>
              <p><strong>Rubro:</strong> ${local.rubro}</p>
              <p><strong>Horario:</strong> ${local.horario}</p>
              <p><strong>Ubicación:</strong> ${local.distancia}</p>
              <p><strong>Pagos:</strong> ${local.pagos}</p>
              <p style="margin-top:0.4rem; font-size:0.9rem;">✨ ${local.destacado}</p>
            </div>
            <button class="btn btn-primary" onclick="openOrderWithStore('${local.nombre}')">
              Pedir a este puesto
            </button>
          </article>
        `).join("")}
      </div>
    `;
  } else if (tab === "temporada") {
    container.innerHTML = `
      <div class="section-header">
        <div>
          <h2>🍎 Productos Frescos de Temporada</h2>
          <p>Catálogo actualizado hoy con los mejores precios y frescura.</p>
        </div>
      </div>
      <div class="cards-grid">
        ${mercadoData.temporada.map(prod => `
          <article class="item-card">
            <div>
              <span class="tag-yellow">${prod.precio}</span>
              <h3 style="margin-top:0.5rem">${prod.nombre}</h3>
              <p><strong>Disponible en:</strong> ${prod.puesto}</p>
              <p>${prod.beneficio}</p>
            </div>
            <button class="btn btn-accent" onclick="openOrderWithItem('${prod.puesto}', '${prod.nombre}')">
              + Reservar producto
            </button>
          </article>
        `).join("")}
      </div>
    `;
  } else if (tab === "recetas") {
    container.innerHTML = `
      <div class="section-header">
        <div>
          <h2>🍲 Recetas Prácticas con Insumos del Mercado</h2>
          <p>¿No sabes qué cocinar hoy? Pide todos los ingredientes con un clic.</p>
        </div>
      </div>
      <div class="cards-grid">
        ${mercadoData.recetas.map(rec => `
          <article class="item-card">
            <div>
              <span class="status-badge status-open">${rec.tiempo}</span>
              <h3 style="margin-top:0.5rem">${rec.titulo}</h3>
              <p><strong>Ingredientes:</strong> ${rec.ingredientes}</p>
              <p><strong>Puestos sugeridos:</strong> ${rec.puestos.join(", ")}</p>
            </div>
            <button class="btn btn-primary" onclick="openOrderWithItem('${rec.puestos[0]}', 'Ingredientes para: ${rec.titulo}')">
              Pedir ingredientes
            </button>
          </article>
        `).join("")}
      </div>
    `;
  } else if (tab === "ferias") {
    container.innerHTML = `
      <div class="section-header">
        <div>
          <h2>🎪 Ferias, Talleres y Folletos Informativos</h2>
          <p>Recomendados según tu historial de interés en productos saludables y familia.</p>
        </div>
      </div>
      <div class="cards-grid">
        ${mercadoData.ferias.map(feria => `
          <article class="item-card" style="border: 2px solid var(--yellow-accent);">
            <div>
              <span class="tag-yellow">📄 Folleto Disponible</span>
              <h3 style="margin-top:0.5rem">${feria.titulo}</h3>
              <p><strong>Fecha:</strong> ${feria.fecha}</p>
              <p><strong>Lugar:</strong> ${feria.lugar}</p>
              <p><strong>Presupuesto:</strong> ${feria.presupuesto}</p>
            </div>
            <button class="btn btn-accent" onclick="openFlyer('${feria.id}')">
              Ver Folleto Completo
            </button>
          </article>
        `).join("")}
      </div>
    `;
  } else if (tab === "detalles") {
    container.innerHTML = `
      <div class="section-header">
        <h2>ℹ️ Información del Mercado, Normas y Facilidades</h2>
      </div>
      <div class="cards-grid">
        <article class="item-card">
          <h3>♿ Accesibilidad y Facilidades</h3>
          <p>• Rampas antideslizantes en todas las puertas.</p>
          <p>• Sillas de ruedas disponibles gratis en informes.</p>
          <p>• Baños familiares y cambiadores para bebés.</p>
          <p>• Zona de espera con bancas y sombra.</p>
        </article>
        <article class="item-card">
          <h3>💳 Pasarelas de Pago y Presupuesto</h3>
          <p>• Todos los puestos aceptan Yape, Plin y efectivo.</p>
          <p>• 85% de puestos cuentan con POS para tarjetas.</p>
          <p>• Módulo de pedido anticipado sin recargo adicional.</p>
        </article>
        <article class="item-card">
          <h3>📋 Normas de Convivencia</h3>
          <p>• Mascotas permitidas en coche o con correa corta en áreas abiertas.</p>
          <p>• Fomentamos el uso de bolsas de tela o canastas.</p>
          <p>• Atención preferencial permanente a adultos mayores y embarazadas.</p>
        </article>
      </div>
    `;
  }
}

/* --- 4. IA PERSONALIZADA Y MAPA INTERACTIVO --- */
function updateAIGreeting() {
  const abiertos = mercadoData.locales.filter(l => l.abierto).map(l => l.nombre).join(", ");
  const msg = `Hola ${mercadoData.usuario.nombre}, estos son los locales que se encuentran abiertos: ${abiertos}. Además, según tu historial, este sábado tenemos la Feria de Productores Orgánicos.`;
  document.getElementById("ai-dynamic-message").textContent = msg;
}

function renderMapPins() {
  const container = document.getElementById("map-pins-container");
  container.innerHTML = "";

  mercadoData.locales.forEach((local) => {
    const pin = document.createElement("button");
    pin.type = "button";
    pin.className = `map-pin ${local.abierto ? "" : "closed"}`;
    pin.style.top = local.coords.top;
    pin.style.left = local.coords.left;
    pin.textContent = `${local.id}: ${local.nombre.split(" ")[0]}`;
    pin.setAttribute("aria-label", `Ver puesto ${local.nombre}`);

    pin.addEventListener("click", () => {
      document.querySelectorAll(".map-pin").forEach(p => p.classList.remove("selected"));
      pin.classList.add("selected");

      const detailBox = document.getElementById("map-selected-detail");
      detailBox.innerHTML = `
        <div style="display:flex; justify-content:space-between; align-items:center; flex-wrap:wrap; gap:0.5rem;">
          <div>
            <strong>${local.nombre}</strong> (${local.abierto ? "🟢 Abierto" : "⚪ Cerrado"})<br/>
            <span>📍 ${local.distancia} | 💳 ${local.pagos}</span><br/>
            <small>✨ Hoy tiene: ${local.destacado}</small>
          </div>
          <button class="btn btn-primary" onclick="openOrderWithStore('${local.nombre}')">Pedir aquí</button>
        </div>
      `;
    });

    container.appendChild(pin);
  });
}

/* --- 5. CHATBOT INTERACTIVO --- */
function initChatbot() {
  const chatForm = document.getElementById("chat-form");
  const chatInput = document.getElementById("chat-input");

  chatForm.addEventListener("submit", (e) => {
    e.preventDefault();
    const text = chatInput.value.trim();
    if (!text) return;
    addUserMessage(text);
    chatInput.value = "";
    processBotResponse(text);
  });

  document.querySelectorAll(".chip-btn").forEach((chip) => {
    chip.addEventListener("click", () => {
      const intent = chip.dataset.intent;
      addUserMessage(chip.textContent);
      handleBotIntent(intent);
    });
  });
}

function addUserMessage(text) {
  const win = document.getElementById("chat-messages");
  const div = document.createElement("div");
  div.className = "chat-msg user";
  div.textContent = text;
  win.appendChild(div);
  win.scrollTop = win.scrollHeight;
}

function addBotMessage(text, actionButtonHTML = "") {
  const win = document.getElementById("chat-messages");
  const div = document.createElement("div");
  div.className = "chat-msg bot";
  div.innerHTML = `<p>${text}</p>${actionButtonHTML}`;
  win.appendChild(div);
  win.scrollTop = win.scrollHeight;
}

function handleBotIntent(intent) {
  if (intent === "comprar") {
    addBotMessage(
      `¡Con gusto, ${mercadoData.usuario.nombre}! Te abro el formulario de pedido anticipado para que reserves tus productos sin hacer cola.`,
      `<button class="btn btn-accent" style="margin-top:0.5rem" onclick="openModal('order-modal')">Abrir Formulario de Compra</button>`
    );
    setTimeout(() => openModal("order-modal"), 700);
  } else if (intent === "abiertos") {
    const abiertos = mercadoData.locales.filter(l => l.abierto);
    addBotMessage(
      `Ahora mismo están abiertos: ${abiertos.map(l => `<strong>${l.nombre}</strong> (hasta ${l.horario.split("-")[1]})`).join(", ")}. Puedes tocarlos en el mapa.`
    );
  } else if (intent === "ferias") {
    addBotMessage(
      `Según tu perfil, te recomiendo la <strong>Feria de Productores Orgánicos</strong> este sábado. ¿Quieres ver su folleto?`,
      `<button class="btn btn-accent" style="margin-top:0.5rem" onclick="openFlyer('F-01')">Ver Folleto de Feria</button>`
    );
  } else if (intent === "ayuda") {
    addBotMessage(
      `Es muy fácil: 1) Presiona el botón amarillo "Hacer Pedido Anticipado". 2) Elige el puesto y escribe lo que necesitas. 3) Elige a qué hora pasas a recogerlo.`
    );
  }
}

function processBotResponse(text) {
  const lower = text.toLowerCase();
  if (lower.includes("comprar") || lower.includes("pedido") || lower.includes("quiero") || lower.includes("pollo") || lower.includes("verdura")) {
    handleBotIntent("comprar");
  } else if (lower.includes("abierto") || lower.includes("horario")) {
    handleBotIntent("abiertos");
  } else if (lower.includes("feria") || lower.includes("taller") || lower.includes("evento")) {
    handleBotIntent("ferias");
  } else {
    addBotMessage(
      `Entendido, ${mercadoData.usuario.nombre}. Si deseas reservar "${text}", puedo abrir tu hoja de pedido ahora mismo.`,
      `<button class="btn btn-accent" style="margin-top:0.5rem" onclick="openOrderWithItem('Huerta Doña Rosa', '${text}')">Reservar "${text}"</button>`
    );
  }
}

/* --- 6. FORMULARIO DE PEDIDOS, FOLLETOS Y SOPORTE --- */
function populateOrderStores() {
  const select = document.getElementById("order-store");
  select.innerHTML = mercadoData.locales
    .map(l => `<option value="${l.nombre}">${l.nombre} (${l.abierto ? "Abierto" : "Para mañana"})</option>`)
    .join("");
}

function openModal(id) {
  document.getElementById(id).classList.add("active");
}

function closeModal(id) {
  document.getElementById(id).classList.remove("active");
}

function openOrderWithStore(storeName) {
  document.getElementById("order-store").value = storeName;
  openModal("order-modal");
}

function openOrderWithItem(storeName, itemText) {
  document.getElementById("order-store").value = storeName;
  document.getElementById("order-items").value = itemText;
  openModal("order-modal");
}

function openFlyer(feriaId) {
  const feria = mercadoData.ferias.find(f => f.id === feriaId);
  if (!feria) return;

  document.getElementById("flyer-title").textContent = `📄 ${feria.titulo}`;
  document.getElementById("flyer-body").innerHTML = `
    <div class="flyer-banner">
      <p><strong>📅 Fecha y Hora:</strong> ${feria.fecha}</p>
      <p><strong>📍 Ubicación:</strong> ${feria.lugar}</p>
      <p><strong>💰 Presupuesto:</strong> ${feria.presupuesto}</p>
    </div>
    <p style="margin-bottom:0.6rem"><strong>🎨 ¿Qué encontrarás?</strong><br/>${feria.actividades}</p>
    <p><strong>♿ Facilidades y Normas:</strong><br/>${feria.normas}</p>
  `;

  const remindBtn = document.getElementById("btn-remind-event");
  remindBtn.onclick = () => {
    document.getElementById("notif-text").textContent = `Recordatorio activo: ${feria.titulo}`;
    closeModal("flyer-modal");
    addBotMessage(`🔔 Listo ${mercadoData.usuario.nombre}, te recordaré asistir a: <strong>${feria.titulo}</strong>.`);
  };

  openModal("flyer-modal");
}

function initModals() {
  // Cerrar botones con data-close
  document.querySelectorAll("[data-close]").forEach((btn) => {
    btn.addEventListener("click", () => closeModal(btn.dataset.close));
  });

  // Botón principal de pedido
  document.getElementById("btn-open-order").addEventListener("click", () => openModal("order-modal"));

  // Botón de soporte técnico
  document.getElementById("btn-support").addEventListener("click", () => openModal("support-modal"));

  // Reiniciar tutorial desde soporte
  document.getElementById("btn-restart-tutorial").addEventListener("click", () => {
    closeModal("support-modal");
    currentTutStep = 0;
    renderTutorialStep();
    openModal("tutorial-overlay");
  });

  // Botón de perfil (volver a abrir login para cambiar usuario)
  document.getElementById("btn-session-info").addEventListener("click", () => {
    openModal("login-overlay");
  });

  // Envío del formulario de pedido anticipado
  document.getElementById("order-form").addEventListener("submit", (e) => {
    e.preventDefault();
    const store = document.getElementById("order-store").value;
    const items = document.getElementById("order-items").value;
    const time = document.getElementById("order-time").value;
    const payment = document.getElementById("order-payment").value;

    closeModal("order-modal");
    document.getElementById("notif-text").textContent = `Pedido confirmado en ${store} para las ${time}`;
    addBotMessage(
      `✅ <strong>¡Pedido enviado con éxito!</strong><br/>Puesto: ${store}<br/>Detalle: ${items}<br/>Recojo: ${time} (${payment}). Te avisaremos cuando esté listo.`
    );
    document.getElementById("order-items").value = "";
  });
}
