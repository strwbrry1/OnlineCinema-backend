import { useState } from "react";

export default function SeasonModal({ seriesId, onSave }) {
  const [number, setNumber] = useState("");
  const [title, setTitle] = useState("");

  function submit(e) {
    e.preventDefault();
    onSave({
      number: Number(number),
      title,
      seriesId
    });
    setNumber("");
    setTitle("");
  }

  return (
    <div className="modal fade" id="seasonModal" tabIndex="-1">
      <div className="modal-dialog">
        <form className="modal-content" onSubmit={submit}>
          <div className="modal-header">
            <h5 className="modal-title">Добавить сезон</h5>
            <button type="button" className="btn-close" data-bs-dismiss="modal"/>
          </div>

          <div className="modal-body">
            <input
              className="form-control mb-2"
              placeholder="Номер сезона"
              type="number"
              value={number}
              onChange={e => setNumber(e.target.value)}
              required
            />
            <input
              className="form-control"
              placeholder="Название"
              value={title}
              onChange={e => setTitle(e.target.value)}
              required
            />
          </div>

          <div className="modal-footer">
            <button className="btn btn-primary" type="submit" data-bs-dismiss="modal">
              Сохранить
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
