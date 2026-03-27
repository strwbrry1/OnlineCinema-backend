export default function SeriesCard({series, onEdit, onDelete}) {
  return (
    <div className="card h-100">
      <img src={series.img} className="card-img-top" alt={series.title}/>
      <div className="card-body">
        <h5>{series.title}</h5>
        <h6>{series.description}</h6>
        <p>{series.genre?.name || "Не найден"}</p>
        <p><em>{series.director?.name || "Не найден"}</em></p>
        <button className="btn btn-warning me-2" onClick={onEdit}>Редактировать</button>
        <button className="btn btn-danger" onClick={onDelete}>Удалить</button>
      </div>
    </div>
  );
}
