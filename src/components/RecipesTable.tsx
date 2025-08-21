import React from "react";
import type { Recipe } from "../types";

type Props = {
  data: Recipe[];
};

export default function RecipesTable({ data }: Props) {
  return (
    <div className="table-wrap">
      <table>
        <thead>
          <tr>
            <th>Title</th>
            <th>Cuisine</th>
            <th>Rating</th>
            <th>Total Time</th>
            <th>Calories</th>
          </tr>
        </thead>
        <tbody>
          {data.map((r) => (
            <tr key={r.id}>
              <td>{r.title}</td>
              <td>{r.cuisine}</td>
              <td>{r.rating ?? "-"}</td>
              <td>{r.total_time ?? "-"} mins</td>
              <td>
                {r.nutrients
                  ? JSON.parse(r.nutrients).calories || "-"
                  : "-"}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
