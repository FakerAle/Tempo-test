import { useEffect, useState } from "react";
import {
  getTransactions,
  createTransaction,
} from "../services/TransactionService.js";

export const useTransactionStore = () => {
  const [transactionList, setTransactionList] = useState([]);
  const [isLoading, setIsLoading] = useState(false);

  const fetchTransactions = async () => {
    setIsLoading(true);
    const response = await getTransactions();
    setTransactionList(response.data.data);
    setIsLoading(false);
  };

  const saveTransaction = async (transactionPayload) => {
    await createTransaction(transactionPayload);
    await fetchTransactions();
  };

  useEffect(() => {
    fetchTransactions();
  }, []);

  return {
    transactionList,
    isLoading,
    saveTransaction,
  };
};