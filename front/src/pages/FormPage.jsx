import { useParams, useNavigate } from 'react-router-dom';
import SeriesForm from '../components/seriesForm'; // отдельный компонент

export default function FormPage() {
  const { id } = useParams();
  const navigate = useNavigate();

  return <SeriesForm id={id} onSuccess={() => navigate('/library')} />;
}
