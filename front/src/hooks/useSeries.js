import { useState, useEffect } from "react";
import * as API from "../api/series";
import * as GenreAPI from "../api/genres";
import * as DirectorAPI from "../api/directors";

export function useSeries() {
  const [series, setSeries] = useState([]);

  useEffect(() => {
    load();
  }, []);

  async function load() {
    const [series, genres, directors] = await Promise.all([
      API.fetchAllSeries(),
      GenreAPI.fetchGenres(),
      DirectorAPI.fetchDirectors(),
    ]);

    setSeries(series);
  }

  async function remove(id) {
    await API.deleteSeries(id);
    await load();
  }

  async function save(series) {
    if (series.id) await API.updateSeries(series.id, series);
    else await API.createSeries(series);
    await load();
  }

  return { series, remove, save };
}
