import { useState, useEffect } from "react";
import * as API from "../api/seasons";

export function useSeasons(seriesId) {
  const [seasons, setSeasons] = useState([]);

  useEffect(() => {
    if (seriesId) load();
  }, [seriesId]);

  async function load() {
    const data = await API.fetchSeasonsBySeries(seriesId);
    setSeasons(data);
  }

  async function remove(id) {
    await API.deleteSeason(id);
    await load();
  }

  async function save(season) {
    if (season.id) await API.updateSeason(season.id, season);
    else await API.createSeason(season);
    await load();
  }

  return { seasons, remove, save };
}
