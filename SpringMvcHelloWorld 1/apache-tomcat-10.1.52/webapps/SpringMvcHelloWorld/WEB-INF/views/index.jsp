<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Men Perfume Store</title>
  <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1" />
</head>
<body>

  <header>
    <div class="container nav">
      <div class="brand">NOIR SCENT</div>

      <div class="search">
        <input type="text" placeholder="Search perfume..." />
        <button type="button">Search</button>
      </div>
      <div class="nav-right">
        <a class="btn btnPrimary" href="${pageContext.request.contextPath}/register">Employee Register</a>
        <a class="btn btnPrimary" href="${pageContext.request.contextPath}/signup">User Sign Up</a>
        <a class="btn btnPrimary" href="${pageContext.request.contextPath}/login">User Login</a>
      </div>
    </div>
  </header>

  <main class="container">

    <section class="hero">
      <div class="heroCard">
        <h1>Men’s Perfumes — Bold. Clean. Long-lasting.</h1>
        <p>Choose your vibe: fresh citrus, woody, spicy, or signature everyday scent.</p>
        <div class="heroBadges">
          <span class="badge">EDT / EDP</span>
          <span class="badge">Long lasting</span>
          <span class="badge">Gift-ready</span>
          <span class="badge">Best sellers</span>
        </div>
      </div>
    </section>

    <h2 class="sectionTitle">Featured Products</h2>

    <section class="grid">

      <!-- Product 1 -->
      <a class="card" href="${pageContext.request.contextPath}/hello?name=Noir%20Edge">
        <div class="cardMedia">NOIR EDGE</div>
        <div class="cardBody">
          <h3>Noir Edge (EDP) 100ml</h3>
          <div class="meta">
            <span>Woody • Spicy</span>
            <span class="price">NPR 2,999</span>
          </div>
          <p class="note">Strong projection, perfect for night.</p>
          <div class="btnRow">
            <div class="btn">View</div>
            <div class="btn btnPrimary">Buy</div>
          </div>
        </div>
      </a>

      <!-- Product 2 -->
      <a class="card" href="${pageContext.request.contextPath}/hello?name=Fresh%20Drift">
        <div class="cardMedia">FRESH DRIFT</div>
        <div class="cardBody">
          <h3>Fresh Drift (EDT) 100ml</h3>
          <div class="meta">
            <span>Citrus • Aquatic</span>
            <span class="price">NPR 2,499</span>
          </div>
          <p class="note">Clean daily scent for office & class.</p>
          <div class="btnRow">
            <div class="btn">View</div>
            <div class="btn btnPrimary">Buy</div>
          </div>
        </div>
      </a>

      <!-- Product 3 -->
      <a class="card" href="${pageContext.request.contextPath}/hello?name=Urban%20Oud">
        <div class="cardMedia">URBAN OUD</div>
        <div class="cardBody">
          <h3>Urban Oud (EDP) 80ml</h3>
          <div class="meta">
            <span>Oud • Amber</span>
            <span class="price">NPR 3,499</span>
          </div>
          <p class="note">Luxury vibe, warm & deep.</p>
          <div class="btnRow">
            <div class="btn">View</div>
            <div class="btn btnPrimary">Buy</div>
          </div>
        </div>
      </a>

      <!-- Product 4 -->
      <a class="card" href="${pageContext.request.contextPath}/hello?name=Vanilla%20Steel">
        <div class="cardMedia">VANILLA STEEL</div>
        <div class="cardBody">
          <h3>Vanilla Steel (EDP) 100ml</h3>
          <div class="meta">
            <span>Sweet • Smoky</span>
            <span class="price">NPR 3,199</span>
          </div>
          <p class="note">Compliment-getter for evenings.</p>
          <div class="btnRow">
            <div class="btn">View</div>
            <div class="btn btnPrimary">Buy</div>
          </div>
        </div>
      </a>

      <!-- Product 5 -->
      <a class="card" href="${pageContext.request.contextPath}/hello?name=Mint%20Charge">
        <div class="cardMedia">MINT CHARGE</div>
        <div class="cardBody">
          <h3>Mint Charge (EDT) 120ml</h3>
          <div class="meta">
            <span>Mint • Musk</span>
            <span class="price">NPR 2,699</span>
          </div>
          <p class="note">Fresh gym-to-street scent.</p>
          <div class="btnRow">
            <div class="btn">View</div>
            <div class="btn btnPrimary">Buy</div>
          </div>
        </div>
      </a>

    </section>

    <footer>
      <div class="container">
        © 2026 Noir Scent • Simple HTML + CSS Grid Responsive Layout
      </div>
    </footer>

  </main>
</body>
</html>
