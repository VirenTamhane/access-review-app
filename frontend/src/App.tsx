import { useEffect, useState } from "react";
import { useAuth0 } from "@auth0/auth0-react";

interface AccessRecord {
  id: number;
  userName: string;
  systemName: string;
  accessLevel: string;
  status: string;
}

function App() {
  const {
    isAuthenticated,
    isLoading,
    loginWithRedirect,
    logout,
    user,
    getAccessTokenSilently,
  } = useAuth0();

  const [records, setRecords] = useState<AccessRecord[]>([]);

  const loadRecords = async () => {
    const token = await getAccessTokenSilently();
    const res = await fetch("http://localhost:8080/api/access-records", {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    });
    const data = await res.json();
    setRecords(data);
  };

  useEffect(() => {
    if (isAuthenticated) {
      loadRecords();
    }
  }, [isAuthenticated]);

  const updateStatus = async (id: number, action: string) => {
    const token = await getAccessTokenSilently();
    await fetch(`http://localhost:8080/api/access-records/${id}/${action}`, {
      method: "POST",
      headers: {
        Authorization: `Bearer ${token}`,
      },
    });
    loadRecords();
  };

  if (isLoading) {
    return <div style={{ padding: 40 }}>Loading...</div>;
  }

  if (!isAuthenticated) {
    return (
      <div
        style={{
          maxWidth: 900,
          margin: "80px auto",
          fontFamily: "sans-serif",
          textAlign: "center",
        }}
      >
        <h1>Access Review</h1>
        <p>Please log in to review access.</p>
        <button
          onClick={() => loginWithRedirect()}
          style={{ padding: "10px 24px", fontSize: 16 }}
        >
          Log In
        </button>
      </div>
    );
  }

  return (
    <div
      style={{ maxWidth: 900, margin: "40px auto", fontFamily: "sans-serif" }}
    >
      <div
        style={{
          display: "flex",
          justifyContent: "space-between",
          alignItems: "center",
        }}
      >
        <h1>Access Review</h1>
        <div>
          <span style={{ marginRight: 12 }}>{user?.name || user?.email}</span>
          <button
            onClick={() =>
              logout({ logoutParams: { returnTo: window.location.origin } })
            }
          >
            Log Out
          </button>
        </div>
      </div>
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
