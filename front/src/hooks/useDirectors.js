import { useEffect, useState } from "react";
import * as DirectorAPI from "../api/directors";

export function useDirectors() {
  const [directors, setDirectors] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    DirectorAPI.fetchDirectors()
      .then(setDirectors)
      .finally(() => setLoading(false));
  }, []);

  return { directors, loading, setDirectors };
}
