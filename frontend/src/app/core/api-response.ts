export interface ApiResponse<T> {
  status: 'success' | 'error';
  data: T;
  message: string;
  errorCode: string | null;
  details: string | null;
}
