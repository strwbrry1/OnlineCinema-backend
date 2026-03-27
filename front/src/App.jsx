import { BrowserRouter, Routes, Route } from 'react-router-dom';
import Navbar from './components/navbar.jsx';
import Footer from './components/footer.jsx';

import HomePage from './pages/HomePage.jsx';
import SeriesPage from './pages/SeriesPage.jsx';
import SeriesDetailsPage from './pages/SeriesDetailsPage.jsx';
import SeasonDetailsPage from './pages/SeasonDetailsPage.jsx';

import LibraryPage from './pages/LibraryPage.jsx';
import FormPage from './pages/FormPage.jsx';
import AboutPage from './pages/AboutPage.jsx';
import GenresPage from './pages/GenresPage.jsx';
import DirectorsPage from './pages/DirectorsPage.jsx';

export default function App() {
  return (
    <BrowserRouter>
      <Navbar />

      <Routes>
        <Route path="/" element={<HomePage />} />

        <Route path="/series" element={<SeriesPage />} />
        <Route path="/series/:id" element={<SeriesDetailsPage />} />
        <Route path="/seasons/:id" element={<SeasonDetailsPage />} />

        <Route path="/library" element={<LibraryPage />} />
        <Route path="/form" element={<FormPage />} />
        <Route path="/form/:id" element={<FormPage />} />

        <Route path="/genres" element={<GenresPage />} />
        <Route path="/directors" element={<DirectorsPage />} />

        <Route path="/about" element={<AboutPage />} />
      </Routes>

      <Footer />
    </BrowserRouter>
  );
}
