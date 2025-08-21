import React, { useEffect, useState } from "react";
import "./styles.css";

// API functions
import { getRecipes, searchRecipes } from "./api/recipes";

// Types
import type { Recipe } from "./types";

// Components
import Filters from "./components/Filters";
import RecipesTable from "./components/RecipesTable";

export default function App() {
 const [page, setPage] = useState(0);
const [size, setSize] = useState(15);
const [total, setTotal] = useState(0);

  const [data, setData] = useState<Recipe[]>([]);
  const [filters, setFilters] = useState<Record<string, string>>({
    title: "",
    cuisine: "",
    rating: "",
    total_time: "",
    calories: "",
  });
  const [loading, setLoading] = useState(false);

  async function load() {
    setLoading(true);
    try {
      if (Object.values(filters).every((v) => !v)) {
        // No filters -> fetch all recipes
        const res = await getRecipes(page, size);
        setData(res.data);
        setTotal(res.total);
      } else {
        // With filters -> search
        const res = await searchRecipes(filters);
        setData(res.data);
        setTotal(res.data.length);
      }
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    load();
  }, [page, size]);

  return (
    <div className="container">
      <h1>🍳 Recipes</h1>

      <Filters
        filters={filters}
        setFilters={setFilters}
        onSearch={() => {
          setPage(0);
          load();
        }}
        onClear={() => {
          setFilters({
            title: "",
            cuisine: "",
            rating: "",
            total_time: "",
            calories: "",
          });
          setPage(0);
          load();
        }}
      />

      {loading ? (
        <p>Loading…</p>
      ) : data.length === 0 ? (
        <p className="empty">No results found 😕<br/>Try removing filters.</p>
      ) : (
        <>
          <RecipesTable data={data.slice(page * size, (page + 1) * size)} />

          <div className="pagination">
            <span>
              Page {page + 1} / {Math.ceil(total / size)}
            </span>
            <button disabled={page === 0} onClick={() => setPage((p) => p - 1)}>
              Prev
            </button>
            <button
              disabled={(page + 1) * size >= total}
              onClick={() => setPage((p) => p + 1)}
            >
              Next
            </button>
            <select
              value={size}
              onChange={(e) => {
                setSize(Number(e.target.value));
                setPage(0);
              }}
            >
              {[15, 20, 25, 30, 40, 50].map((n) => (
                <option key={n} value={n}>
                  {n}/page
                </option>
              ))}
            </select>
          </div>
        </>
      )}
    </div>
  );
}
