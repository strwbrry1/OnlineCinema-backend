import { useParams } from "react-router-dom";
import { useSeries } from "../hooks/useSeries";
import { useSeasons } from "../hooks/useSeasons";
import SeasonModal from "../components/seasonModal";

export default function SeriesDetailsPage() {
  const { id } = useParams();
  const { series } = useSeries();
  const { seasons, save, remove } = useSeasons(id);

  const currentSeries = series.find(s => String(s.id) === id);

  return (
    <main className="container my-5">
      <h2>
        Сериал: {currentSeries ? currentSeries.title : "Загрузка..."}
      </h2>

      <button
        className="btn btn-success mb-3"
        data-bs-toggle="modal"
        data-bs-target="#seasonModal"
      >
        Добавить сезон
      </button>

      <div className="row g-4">
        {seasons.map((s) => (
          <div key={s.id} className="col-sm-6 col-lg-4">
            <div className="card h-100">
              <div className="card-body">
                <h5>Сезон {s.number}</h5>
                <p>{s.title}</p>

                <a href={`/seasons/${s.id}`} className="btn btn-outline-primary me-2">
                  Серии
                </a>

                <button
                  className="btn btn-danger"
                  onClick={() => remove(s.id)}
                >
                  Удалить
                </button>
              </div>
            </div>
          </div>
        ))}
      </div>

      <SeasonModal seriesId={id} onSave={save} />
    </main>
  );
}
