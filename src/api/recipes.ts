import type { PagedResponse, SearchResponse } from "../types";


export async function getRecipes(page: number, size: number): Promise<PagedResponse> {
  const res = await fetch(`/api/recipes?page=${page}&size=${size}`);
  if (!res.ok) throw new Error(`HTTP ${res.status}`);
  return res.json();
}

export async function searchRecipes(params: Record<string, string>): Promise<SearchResponse> {
  const q = new URLSearchParams();

  Object.entries(params).forEach(([key, value]) => {
    if (value && value.trim() !== "") {
      q.append(key, value);
    }
  });

  const res = await fetch(`/api/recipes/search?${q.toString()}`);
  if (!res.ok) throw new Error(`HTTP ${res.status}`);
  return res.json();
}
