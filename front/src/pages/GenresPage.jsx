import React, { useState } from "react";
import { useGenres } from "../hooks/useGenres";
import * as GenreAPI from "../api/genres";

export default function GenresPage() {
  const { genres, loading, setGenres } = useGenres();
  const [modalOpen, setModalOpen] = useState(false);
  const [current, setCurrent] = useState({ id: null, name: "" });

  if (loading) return <p>Загрузка...</p>;

  const openModal = (genre = { id: null, name: "" }) => {
    setCurrent(genre);
    setModalOpen(true);
  };

  const closeModal = () => {
    setCurrent({ id: null, name: "" });
    setModalOpen(false);
  };

  const saveGenre = async () => {
    try {
      let result;
      if (current.id) {
        result = await GenreAPI.updateGenre(current.id, current);
        setGenres(genres.map(g => (g.id === result.id ? result : g)));
      } else {
        result = await GenreAPI.createGenre(current);
        setGenres([...genres, result]);
      }
      closeModal();
    } catch (err) {
      alert("Ошибка сохранения: " + err.message);
    }
  };

  const deleteGenre = async (id) => {
    if (!window.confirm("Удалить жанр?")) return;
    try {
      await GenreAPI.deleteGenre(id);
      setGenres(genres.filter(g => g.id !== id));
    } catch (err) {
      alert("Ошибка удаления: " + err.message);
    }
  };

  return (
    <div className="container my-5">
      <h2>Жанры</h2>
      <button className="btn btn-success mb-3" onClick={() => openModal()}>
        Добавить жанр
      </button>

      <ul className="list-group">
        {genres.map((g) => (
          <li
            key={g.id}
            className="list-group-item d-flex justify-content-between align-items-center"
          >
            {g.name}
            <div>
              <button
                className="btn btn-sm btn-primary me-2"
                onClick={() => openModal(g)}
              >
                Редактировать
              </button>
              <button
                className="btn btn-sm btn-danger"
                onClick={() => deleteGenre(g.id)}
              >
                Удалить
              </button>
            </div>
          </li>
        ))}
      </ul>

      {/* Модальная форма */}
      {modalOpen && (
        <div
          className="modal show d-block"
          tabIndex="-1"
          style={{ backgroundColor: "rgba(0,0,0,0.5)" }}
        >
          <div className="modal-dialog">
            <div className="modal-content">
              <div className="modal-header">
                <h5 className="modal-title">
                  {current.id ? "Редактировать" : "Добавить"} жанр
                </h5>
                <button className="btn-close" onClick={closeModal}></button>
              </div>
              <div className="modal-body">
                <input
                  type="text"
                  className="form-control"
                  placeholder="Название"
                  value={current.name}
                  onChange={(e) =>
                    setCurrent({ ...current, name: e.target.value })
                  }
                />
              </div>
              <div className="modal-footer">
                <button className="btn btn-secondary" onClick={closeModal}>
                  Отмена
                </button>
                <button className="btn btn-primary" onClick={saveGenre}>
                  Сохранить
                </button>
              </div>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
