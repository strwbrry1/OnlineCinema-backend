import { useParams } from "react-router-dom";
import { useEpisodes } from "../hooks/useEpisodes";
import EpisodeModal from "../components/episodeModal";

export default function SeasonDetailsPage() {
  const { id } = useParams();
  const { episodes, remove, save } = useEpisodes(id);

  return (
    <main className="container py-4">
      <h2>Серии</h2>

      <button
        className="btn btn-success mb-3"
        data-bs-toggle="modal"
        data-bs-target="#episodeModal"
      >
        Добавить серию
      </button>

      <EpisodeModal seasonId={id} onSave={save} />

      <ul className="list-group">
        {episodes.map(e => (
          <li key={e.id} className="list-group-item d-flex justify-content-between">
            <span>{e.number}. {e.title} <i>{e.durationMin} мин.</i></span>
            <button className="btn btn-sm btn-danger" onClick={() => remove(e.id)}>
              Удалить
            </button>
          </li>
        ))}
      </ul>
    </main>
  );
}
