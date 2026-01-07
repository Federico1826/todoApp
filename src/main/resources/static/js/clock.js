// ================================
// ⏰ Orologio dinamico nel footer
// ================================

// Aspetta che la pagina del browser sia caricata
document.addEventListener("DOMContentLoaded", () => {

  const clockElement = document.getElementById("clock"); // trova nella pagina lo span o div con id="clock"
  if (!clockElement) return; // se non c'è, esce per non generare erori

// Definisce la funzione updateClock() che calcola l'ora e la data attuali e le scrive nell'Html
  function updateClock() {
    const now = new Date(); // Ottiene l'ora e la data attuali dal sistema


/* Estrae ore, minuti e secondi dall'oggetto Date
   toString() converte in testo
   padStart(2, "0") aggunge uno 0 davanti se serve (es: "8" → "08")*/
    const hours = now.getHours().toString().padStart(2, "0");
    const minutes = now.getMinutes().toString().padStart(2, "0");
    const seconds = now.getSeconds().toString().padStart(2, "0");

// Estrae giorno, mese e anno
    const day = now.getDate().toString().padStart(2, "0");
    const month = (now.getMonth() + 1).toString().padStart(2, "0"); // +1 perché i mesi partono da 0
    const year = now.getFullYear();

// Combina il tutto in na stringa leggibile tipo "21/10/2025 14:33:10"
    const dateTimeString = `${day}/${month}/${year} ${hours}:${minutes}:${seconds}`;

// Inserisce il testo nell'elemento HTML con id="clock"
     clockElement.textContent = dateTimeString;
  }

// Esegue una prima volta la funzione cs' l'orologio appare subito
  updateClock();

/* Imposta un timer che richiaa l'orologio ogni 1000 millisecondi (= 1 secondo)
   così l'orologi osi aggiorna in tempo reale */
  setInterval(updateClock, 1000);
});
