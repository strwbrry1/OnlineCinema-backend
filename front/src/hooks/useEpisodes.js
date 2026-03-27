import { useState, useEffect } from "react";
import * as API from "../api/episodes";

export function useEpisodes(seasonId) {
  const [episodes, setEpisodes] = useState([]);

  useEffect(() => {
    if (seasonId) load();
  }, [seasonId]);

  async function load() {
    const data = await API.fetchEpisodesBySeason(seasonId);
    setEpisodes(data);
  }

  async function remove(id) {
    await API.deleteEpisode(id);
    await load();
  }

  async function save(episode) {
    if (episode.id) await API.updateEpisode(episode.id, episode);
    else await API.createEpisode(episode);
    await load();
  }

  return { episodes, remove, save };
}
