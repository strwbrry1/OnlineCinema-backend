import React, { useState } from "react";
import { useDirectors } from "../hooks/useDirectors";
import * as DirectorAPI from "../api/directors";

export default function DirectorsPage() {
  const { directors, loading, setDirectors } = useDirectors();
  const [modalOpen, setModalOpen] = useState(false);
  const [current, setCurrent] = useState({ id: null, name: "" });

  if (loading) return <p>Загрузка...</p>;

  const openModal = (director = { id: null, name: "" }) => {
    setCurrent(director);
    setModalOpen(true);
  };

  const closeModal = () => {
    setCurrent({ id: null, name: "" });
    setModalOpen(false);
  };

  const saveDirector = async () => {
    try {
      let result;
      if (current.id) {
        result = await DirectorAPI.updateDirector(current.id, current);
        setDirectors(directors.map(d => (d.id === result.id ? result : d)));
      } else {
        result = await DirectorAPI.createDirector(current);
        setDirectors([...directors, result]);
      }
      closeModal();
    } catch (err) {
      alert("Ошибка сохранения: " + err.message);
    }
  };

  const deleteDirector = async (id) => {
    if (!window.confirm("Удалить режиссера?")) return;
    try {
      await DirectorAPI.deleteDirector(id);
      setDirectors(directors.filter(d => d.id !== id));
    } catch (err) {
      alert("Ошибка удаления: " + err.message);
    }
  };

  return (
    <div className="container my-5">
      <h2>Режиссеры</h2>
      <button className="btn btn-success mb-3" onClick={() => openModal()}>
        Добавить режиссера
      </button>

      <ul className="list-group">
        {directors.map((d) => (
          <li
            key={d.id}
            className="list-group-item d-flex justify-content-between align-items-center"
          >
            {d.name}
            <div>
              <button
                className="btn btn-sm btn-primary me-2"
                onClick={() => openModal(d)}
              >
                Редактировать
              </button>
              <button
                className="btn btn-sm btn-danger"
                onClick={() => deleteDirector(d.id)}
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
                  {current.id ? "Редактировать" : "Добавить"} режиссера
                </h5>
                <button className="btn-close" onClick={closeModal}></button>
              </div>
              <div className="modal-body">
                <input
                  type="text"
                  className="form-control"
                  placeholder="Имя"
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
                <button className="btn btn-primary" onClick={saveDirector}>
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
