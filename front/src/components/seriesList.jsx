import SeriesCard from './seriesCard';
export default function SeriesList({ series, onEdit, onDelete }) {
  return (
    <div className="row g-4">
      {series.map(m => (
        <div key={m.id} className="col-sm-6 col-lg-4">
          <SeriesCard series={m} onEdit={()=>onEdit(m)} onDelete={()=>onDelete(m.id)} />
        </div>
      ))}
    </div>
  );
}
