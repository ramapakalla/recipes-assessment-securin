import React, { useMemo, useState } from "react";
import type { Recipe } from "../types";

type Props = {
  recipe: Recipe | null;
  onClose: () => void;
};

export default function RecipeDrawer({ recipe, onClose }: Props) {
  const [expandTime, setExpandTime] = useState(false);
  const nutrients = useMemo(() => {
    if (!recipe?.nutrients) return null;
    try { return JSON.parse(recipe.nutrients); } catch { return null; }
  }, [recipe]);

  return (
    <div className={`drawer ${recipe ? "open" : ""}`}>
      <div className="drawer-head">
        <div>
          <div className="drawer-title">{recipe?.title ?? "—"}</div>
          <div className="muted">{recipe?.cuisine ?? ""}</div>
        </div>
        <button className="btn icon" onClick={onClose} aria-label="Close">✕</button>
      </div>

      <div className="drawer-body">
        <div className="kv">
          <div className="k">Description</div>
          <div className="v">{recipe?.description ?? "—"}</div>
        </div>

        <div className="kv">
          <div className="k">Total Time</div>
          <div className="v">
            {recipe?.total_time != null ? `${recipe.total_time} min` : "—"}
            <button className="link" onClick={() => setExpandTime((x) => !x)}>
              {expandTime ? "Hide details" : "Show details"}
            </button>
            {expandTime && (
              <div className="subkv">
                <div>Prep Time: {recipe?.prep_time != null ? `${recipe.prep_time} min` : "—"}</div>
                <div>Cook Time: {recipe?.cook_time != null ? `${recipe.cook_time} min` : "—"}</div>
              </div>
            )}
          </div>
        </div>

        <div className="section-title">Nutrition</div>
        <div className="table-wrap small">
          <table>
            <thead>
              <tr>
                <th>Key</th>
                <th>Value</th>
              </tr>
            </thead>
            <tbody>
              {nutrients ? (
                [
                  "calories",
                  "carbohydrateContent",
                  "cholesterolContent",
                  "fiberContent",
                  "proteinContent",
                  "saturatedFatContent",
                  "sodiumContent",
                  "sugarContent",
                  "fatContent",
                ].map((k) => (
                  <tr key={k}>
                    <td className="nowrap">{k}</td>
                    <td className="nowrap">{nutrients[k] ?? "—"}</td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan={2} className="muted">No nutrition data</td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}
