import React from "react";

export default function Stars({ value }: { value: number | null }) {
  const v = value ?? 0;
  return (
    <span className="stars">
      {Array.from({ length: 5 }).map((_, i) => (
        <span key={i} className="star" style={{opacity: i < v ? 1 : 0.25}}>★</span>
      ))}
      <span style={{ marginLeft: 6, color: "#8a8f98" }}>{v ? v.toFixed(1) : "—"}</span>
    </span>
  );
}