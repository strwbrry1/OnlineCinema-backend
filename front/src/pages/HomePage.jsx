import { useSeries } from "../hooks/useSeries";
import { useNavigate } from "react-router-dom";

export default function HomePage() {
  const { series } = useSeries();
  const navigate = useNavigate();

  return (
    <main className="flex-grow-1 pt-4">
      <div className="container my-5">
        <h2>Каталог сериалов</h2>

        <div className="row g-4">
          {series.map(s => (
            <div key={s.id} className="col-sm-6 col-lg-4">
              <div
                className="card h-100 cursor-pointer"
                onClick={() => navigate(`/series/${s.id}`)}
              >
                <img
                  src={s.img || "/img/default-poster.jpg"}
                  className="card-img-top"
                  alt={s.title}
                />
                <div className="card-body">
                  <h5>{s.title}</h5>
                  <p>{s.genre?.name}</p>
                </div>
              </div>
            </div>
          ))}
        </div>

      </div>
    </main>
  );
}
