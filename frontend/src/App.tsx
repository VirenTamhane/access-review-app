import { useEffect, useState } from "react";

interface AccessRecord {
  id: number;
  userName: string;
  systemName: string;
  accessLevel: string;
  status: string;
}

function App() {
  const [records, setRecords] = useState<AccessRecord[]>([]);

  const loadRecords = () => {
    fetch("http://localhost:8080/api/access-records")
      .then((res) => res.json())
      .then((data) => setRecords(data));
  };

  useEffect(() => {
    loadRecords();
  }, []);

  const updateStatus = (id: number, action: string) => {
    fetch(`http://localhost:8080/api/access-records/${id}/${action}`, {
      method: "POST",
    }).then(() => loadRecords());
  };

  return (
    <div
      style={{ maxWidth: 900, margin: "40px auto", fontFamily: "sans-serif" }}
    >
      <h1>Access Review</h1>
      <table style={{ width: "100%", borderCollapse: "collapse" }}>
        <thead>
          <tr style={{ textAlign: "left", borderBottom: "2px solid #ccc" }}>
            <th style={{ padding: 8 }}>User</th>
            <th style={{ padding: 8 }}>System</th>
            <th style={{ padding: 8 }}>Access Level</th>
            <th style={{ padding: 8 }}>Status</th>
            <th style={{ padding: 8 }}>Actions</th>
          </tr>
        </thead>
        <tbody>
          {records.map((record) => (
            <tr key={record.id} style={{ borderBottom: "1px solid #eee" }}>
              <td style={{ padding: 8 }}>{record.userName}</td>
              <td style={{ padding: 8 }}>{record.systemName}</td>
              <td style={{ padding: 8 }}>{record.accessLevel}</td>
              <td style={{ padding: 8 }}>{record.status}</td>
              <td style={{ padding: 8 }}>
                <button onClick={() => updateStatus(record.id, "certify")}>
                  Certify
                </button>{" "}
                <button onClick={() => updateStatus(record.id, "revoke")}>
                  Revoke
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default App;
