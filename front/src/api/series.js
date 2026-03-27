const BASE = "/api/1.0/series";

export const fetchAllSeries = () =>
  fetch(`${BASE}`).then((r) => r.json());

export const fetchSeries = (id) => fetch(`${BASE}/${id}`).then((r) => r.json());

export async function fetchSeriesPaged({
  page = 0,
  size = 9,
  genreId = null,
  directorId = null,
  sort = null,
}) {
  const params = new URLSearchParams({
    page,
    size,
  });

  if (genreId) params.append("genreId", genreId);
  if (directorId) params.append("directorId", directorId);
  if (sort) params.append("sort", sort);

  const response = await fetch(`${BASE}/paged?${params.toString()}`);
  if (!response.ok) throw new Error("Ошибка загрузки сериалов");

  return response.json();
}


export const createSeries = (m) =>
  fetch(`${BASE}`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(m),
  }).then((r) => r.json());

export const updateSeries = (id, m) =>
  fetch(`${BASE}/${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(m),
  }).then((r) => r.json());

export const deleteSeries = (id) => fetch(`${BASE}/${id}`, { method: "DELETE" });
