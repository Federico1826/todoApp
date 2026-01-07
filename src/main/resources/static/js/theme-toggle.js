// ================================
// 🎨 Gestione Dark / Light Mode
// ================================

// Attendi che il DOM sia pronto (la pagina web)
document.addEventListener("DOMContentLoaded", () => {
 console.log("✅ theme-toggle.js caricato!");

// Cerca nel documento html un elemento con id="themeToggle".
  const themeToggle = document.getElementById("themeToggle");

  if (!themeToggle){
  console.warn("⚠️ Bottone themeToggle non trovato!");
  return; // se il pulsante non è presente, esci
}
// Controlla se esiste un tema salvato
  const savedTheme = localStorage.getItem("theme"); // Cerca se esiste una chiave chiamata "theme"
// localStorage è una memoria del browser che può salvare piccoli dati come impostazioni utente

// Se esiste, viene impostato nel tag html
  if (savedTheme) {
    document.documentElement.setAttribute("data-theme", savedTheme);
    updateButton(savedTheme); // Aggiorna l'aspetto del bottone
  }

// Funzione per aggiornare il testo e lo stile del bottone
  function updateButton(theme) {
    if (theme === "dark") { // Se il tema è dark
      themeToggle.textContent = "☀️ Light"; // Il bottone mostra ☀️ Light
      themeToggle.classList.remove("btn-outline-dark");
      themeToggle.classList.add("btn-outline-light");
    } else {  // Se il tema è light
      themeToggle.textContent = "🌙 Dark";  // Il bottone mostra ☀️ Light
      themeToggle.classList.remove("btn-outline-light");
      themeToggle.classList.add("btn-outline-dark");
    }
  }

// Quando clicchi sul bottone, alterna tema
  themeToggle.addEventListener("click", () => {
  console.log("🟢 Bottone cliccato");
// Recupera il tema attuale e se dark passa a light e viceversa
    let currentTheme = document.documentElement.getAttribute("data-theme");
    let newTheme = currentTheme === "dark" ? "light" : "dark";


/* Cambiano il valore di data-theme su <html> (il sito cambia aspetto).
   Salvano la nuova scelta nel localStorage, così il tema resta anche ricaricando la pagina.
   Aggiornano il bottone per mostrare l’icona e il testo corretti.
*/
    document.documentElement.setAttribute("data-theme", newTheme);
    localStorage.setItem("theme", newTheme);
    updateButton(newTheme);
  });
});
