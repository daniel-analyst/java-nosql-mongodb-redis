export type FormControlNameType<T> = {
  [K in keyof T]: keyof T
};
