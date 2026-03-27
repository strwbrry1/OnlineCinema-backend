import { useEffect, useState } from "react";
import * as GenreAPI from "../api/genres";

export function useGenres() {
  const [genres, setGenres] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    GenreAPI.fetchGenres()
      .then(setGenres)
      .finally(() => setLoading(false));
  }, []);

  return { genres, loading, setGenres };
}
