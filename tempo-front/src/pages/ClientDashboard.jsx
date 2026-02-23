import { useState } from "react";
import TransactionForm from "../features/transactions/components/TransactionForm";
import TransactionList from "../features/transactions/components/TransactionList";
import { useTransactionStore } from "../features/transactions/hooks/UseTransaction.js";

export default function ClientDashboard() {
  const {
    transactionList: transactionRecords,
    isLoading: isFetching,
    saveTransaction: createTransaction,
  } = useTransactionStore();

  const [isFormVisible, setFormVisibility] = useState(false);
  const [formError, setFormError] = useState(null);

  const handleCreateTransaction = async (payload) => {
    try {
      await createTransaction(payload);
      setFormVisibility(false);
      setFormError(null);
    } catch (err) {
      const errorMessage = err.response?.data?.data;
      setFormError(errorMessage);
    }
  };

  return (
    <div className="container">
      <h1>Lista de transacciones</h1>

      <div className="new-transaction-container">
        <button
          className="btn-primary"
          onClick={() => setFormVisibility(true)}
        >
          + Nueva Transacción
        </button>
      </div>

      {isFetching ? (
        <p>Cargando...</p>
      ) : (
        <TransactionList transactionItems={transactionRecords} />
      )}

      {isFormVisible && (
        <TransactionForm
          onSubmit={handleCreateTransaction}
          onClose={() => setFormVisibility(false)}
          error={formError}
        />
      )}
    </div>
  );
}