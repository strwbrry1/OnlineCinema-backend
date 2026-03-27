import { usePagedSeries } from "../hooks/usePagedSeries";
import { useGenres } from "../hooks/useGenres";
import { useDirectors } from "../hooks/useDirectors";

export default function SeriesPage() {
  const { genres } = useGenres();
  const { directors } = useDirectors();
  const {
  data,
  loading,
  page,
  pageSize,
  setPageSize,
  next,
  prev,
  setGenreId,
  setDirectorId,
} = usePagedSeries(6);

  if (loading) return <p className="container">Загрузка...</p>;
  if (!data) return <p className="container">Нет данных</p>;

  return (
    <main className="flex-grow-1 pt-4">
      <div className="container my-5">

        <h2>Сериалы</h2>

        <div className="row mb-4 align-items-end">
          <div className="col-md-4">
            <label className="form-label">Жанр</label>
            <select
              className="form-select"
              onChange={(e) =>
                setGenreId(e.target.value ? Number(e.target.value) : null)
              }
            >
              <option value="">Все жанры</option>
              {genres.map((g) => (
                <option key={g.id} value={g.id}>
                  {g.name}
                </option>
              ))}
            </select>
          </div>

          <div className="col-md-4">
            <label className="form-label">Режиссёр</label>
            <select
              className="form-select"
              onChange={(e) =>
                setDirectorId(e.target.value ? Number(e.target.value) : null)
              }
            >
              <option value="">Все режиссёры</option>
              {directors.map((d) => (
                <option key={d.id} value={d.id}>
                  {d.name}
                </option>
              ))}
            </select>
          </div>

          <div className="col-md-4">
            <label className="form-label">На странице</label>
            <select
              className="form-select"
              value={pageSize}
              onChange={(e) => setPageSize(Number(e.target.value))}
            >
              <option value={3}>3</option>
              <option value={6}>6</option>
              <option value={9}>9</option>
              <option value={12}>12</option>
            </select>
          </div>
        </div>

        <div className="row g-4">
          {data.content.map(s => (
            <div key={s.id} className="col-sm-6 col-lg-4">
              <div className="card h-100">
                <img src={s.img} className="card-img-top" />
                <div className="card-body">
                  <h5>{s.title}</h5>
                  <p>{s.description}</p>
                </div>
              </div>
            </div>
          ))}
        </div>

        {/* Пагинация */}
        <div className="d-flex justify-content-between mt-4">
          <button onClick={prev} disabled={page === 0} className="btn btn-outline-primary">
            ← Назад
          </button>
          <span>Страница {page + 1}</span>
          <button onClick={next} disabled={data.last} className="btn btn-outline-primary">
            Вперёд →
          </button>
        </div>

      </div>
    </main>
  );
}
