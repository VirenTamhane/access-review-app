import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import { Auth0Provider } from "@auth0/auth0-react";
import "./index.css";
import App from "./App.tsx";

createRoot(document.getElementById("root")!).render(
  <StrictMode>
    <Auth0Provider
      domain="dev-x1fl0q2kn8evspyy.us.auth0.com"
      clientId="ZVJRkNuujn3UGbRjFiU4PB4tY2o9ezCj"
      authorizationParams={{
        redirect_uri: window.location.origin,
        audience: "https://access-review-api",
        scope: "openid profile email review:access",
      }}
    >
      <App />
    </Auth0Provider>
  </StrictMode>,
);
