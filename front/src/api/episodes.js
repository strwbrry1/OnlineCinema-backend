const BASE = "/api/1.0/episodes";

export const fetchAllEpisodes = () => fetch(`${BASE}`).then((r) => r.json());

export const fetchEpisodesBySeason = (seasonId) =>
  fetch(`${BASE}/bySeason/${seasonId}`).then((r) => r.json());

export const fetchEpisode = (id) =>
  fetch(`${BASE}/${id}`).then((r) => r.json());

export async function fetchEpisodesPaged(page = 0, size = 10) {
  const response = await fetch(`${BASE}/paged?page=${page}&size=${size}`);
  if (!response.ok) throw new Error("Ошибка загрузки серий");
  return response.json();
}

export const createEpisode = (e) =>
  fetch(`${BASE}`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(e),
  }).then((r) => r.json());

export const updateEpisode = (id, e) =>
  fetch(`${BASE}/${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(e),
  }).then((r) => r.json());

export const deleteEpisode = (id) =>
  fetch(`${BASE}/${id}`, { method: "DELETE" });
