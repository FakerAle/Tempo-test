export default function TransactionList({ transactionItems }) {
  if (!transactionItems || transactionItems.length === 0) {
    return <p>No hay transacciones registradas</p>;
  }

  return (
    <table border="1" cellPadding="8">
      <thead>
        <tr>
          <th>ID</th>
          <th>Tempista</th>
          <th>Tipo</th>
          <th>Monto</th>
          <th>Fecha</th>
        </tr>
      </thead>
      <tbody>
        {transactionItems.map((record) => (
          <tr key={record.id}>
            <td>{record.id}</td>
            <td>{record.nameTempista}</td>
            <td>{record.transactionTrade ?? "—"}</td>
            <td>${record.amount}</td>
            <td>{formatTimestamp(record.transactionDate)}</td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}

function formatTimestamp(value) {
  return new Date(value).toLocaleString();
}