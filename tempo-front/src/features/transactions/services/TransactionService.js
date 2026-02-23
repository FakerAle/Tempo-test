import axiosClient from "../../../api/axiosClient";

export const getTransactions = () =>
  axiosClient.get("/transaction");

export const createTransaction = (data) =>
  axiosClient.post("/transaction", data);