import { useState, useEffect } from "react";
import { fetchSeriesPaged } from "../api/series";

export function usePagedSeries(initialPageSize = 9) {
  const [page, setPage] = useState(0);
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [pageSize, setPageSize] = useState(initialPageSize);

  const [genreId, setGenreId] = useState(null);
  const [directorId, setDirectorId] = useState(null);

  async function load(p = page) {
    setLoading(true);

    const result = await fetchSeriesPaged({
      page: p,
      size: pageSize,
      genreId,
      directorId,
    });

    setData(result);
    setLoading(false);
  }

  useEffect(() => {
    load(page);
  }, [page, pageSize, genreId, directorId]);

  return {
    data,
    page,
    pageSize,
    loading,

    genreId,
    directorId,

    setGenreId: (id) => {
      setPage(0);
      setGenreId(id);
    },

    setDirectorId: (id) => {
      setPage(0);
      setDirectorId(id);
    },

    next: () => setPage((p) => p + 1),
    prev: () => setPage((p) => Math.max(0, p - 1)),

    setPageSize: (size) => {
      setPage(0);
      setPageSize(size);
    },
  };
}
