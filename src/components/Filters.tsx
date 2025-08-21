import React from "react";

type Props = {
  filters: Record<string, string>;
  setFilters: React.Dispatch<React.SetStateAction<Record<string, string>>>;
  onSearch: () => void;
  onClear: () => void;
};

export default function Filters({ filters, setFilters, onSearch, onClear }: Props) {
  return (
    <div className="card">
      <h2 className="card-title">🔎 Search Recipes</h2>

      <div className="grid">
        <div className="field">
          <label>Title</label>
          <input
            type="text"
            placeholder="e.g. Pasta, Curry..."
            value={filters.title}
            onChange={(e) => setFilters((f) => ({ ...f, title: e.target.value }))}
          />
        </div>

        <div className="field">
          <label>Cuisine</label>
          <input
            type="text"
            placeholder="e.g. Italian, Indian..."
            value={filters.cuisine}
            onChange={(e) => setFilters((f) => ({ ...f, cuisine: e.target.value }))}
          />
        </div>

        <div className="field">
          <label>Rating (min)</label>
          <input
            type="number"
            placeholder="e.g. 4.5"
            value={filters.rating}
            onChange={(e) => setFilters((f) => ({ ...f, rating: e.target.value }))}
          />
        </div>

        <div className="field">
          <label>Total Time (mins)</label>
          <input
            type="number"
            placeholder="e.g. 30"
            value={filters.total_time}
            onChange={(e) => setFilters((f) => ({ ...f, total_time: e.target.value }))}
          />
        </div>

        <div className="field">
          <label>Calories (max)</label>
          <input
            type="number"
            placeholder="e.g. 500"
            value={filters.calories}
            onChange={(e) => setFilters((f) => ({ ...f, calories: e.target.value }))}
          />
        </div>
      </div>

      <div className="row">
        <button className="btn primary" onClick={onSearch}>
           Search
        </button>
        <button className="btn" onClick={onClear}>
          Clear
        </button>
      </div>
    </div>
  );
}
