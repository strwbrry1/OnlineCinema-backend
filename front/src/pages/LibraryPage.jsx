import React from 'react';
import { useNavigate } from 'react-router-dom';
import SeriesList from '../components/seriesList';
import { useSeries } from '../hooks/useSeries';

export default function LibraryPage() {
  const { series, remove } = useSeries();
  const navigate = useNavigate();

  return (
    <main className="flex-grow-1 pt-4">
      <div className="container my-5">
        <h2>Добавить сериал в библиотеку</h2>
          <button
            className="btn btn-success my-3"
            onClick={() => navigate('/form')}>Добавить</button>
        {/* Кнопки управления жанрами и режиссерами */}
        <div className="mb-4">
          <button
            className="btn btn-primary me-2"
            onClick={() => navigate('/directors')}
          >
            Управление режиссерами
          </button>
          <button
            className="btn btn-secondary"
            onClick={() => navigate('/genres')}
          >
            Управление жанрами
          </button>
        </div>
        <div id="seriesList" className="row g-4 mb-5 mt-1">
          <h3>Моя библиотека</h3>
          <SeriesList
            series={series}
            onEdit={(m) => navigate(`/form/${m.id}`)}
            onDelete={remove}
          />
        </div>
      </div>
    </main>
  );
}
