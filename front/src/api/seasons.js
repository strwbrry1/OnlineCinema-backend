const BASE = "/api/1.0/seasons";

export const fetchAllSeasons = () => fetch(`${BASE}`).then((r) => r.json());

export const fetchSeasonsBySeries = (seriesId) =>
  fetch(`${BASE}/bySeries/${seriesId}`).then((r) => r.json());

export const fetchSeason = (id) => fetch(`${BASE}/${id}`).then((r) => r.json());

// export async function fetchSeasonsPaged(page = 0, size = 10) {
//   const response = await fetch(`${BASE}/paged?page=${page}&size=${size}`);
//   if (!response.ok) throw new Error("Ошибка загрузки сезонов");
//   return response.json();
// }

export const createSeason = (s) =>
  fetch(`${BASE}`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(s),
  }).then((r) => r.json());

export const updateSeason = (id, s) =>
  fetch(`${BASE}/${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(s),
  }).then((r) => r.json());

export const deleteSeason = (id) =>
  fetch(`${BASE}/${id}`, { method: "DELETE" });
