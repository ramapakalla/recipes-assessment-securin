export type Recipe = {
  id: number;
  title: string | null;
  cuisine: string | null;
  rating: number | null;
  prep_time: number | null;
  cook_time: number | null;
  total_time: number | null;
  description: string | null;
  nutrients: string | null; // JSON string from backend
  serves: string | null;
};

export type PagedResponse = {
  page: number;
  size: number;
  total: number;
  data: Recipe[];
};

export type SearchResponse = { data: Recipe[] };
