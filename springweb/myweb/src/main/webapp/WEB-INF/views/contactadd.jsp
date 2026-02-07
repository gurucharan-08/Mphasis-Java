<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<style>
  :root{
    --bg: #f6f7fb;
    --card: #ffffff;
    --text: #0f172a;
    --muted:#64748b;
    --line:#e5e7eb;
    --brand1:#6366f1; /* indigo */
    --brand2:#22d3ee; /* cyan */
    --focus:#60a5fa;  /* blue focus */
  }
  @media (prefers-color-scheme: dark){
    :root{
      --bg:#0b1223; --card:#101a33; --text:#e5e7eb; --muted:#94a3b8; --line:#1f2a44;
    }
  }

  html,body{height:100%}
  body{
    margin:0; font:15px/1.5 system-ui, -apple-system, "Segoe UI", Roboto, Arial, sans-serif;
    color:var(--text); background: var(--bg);
    display:grid; place-items:center; padding: 24px;
  }

  .card{
    width:min(560px, 92vw);
    background: var(--card);
    border:1px solid var(--line);
    border-radius: 14px;
    box-shadow: 0 12px 30px rgba(0,0,0,.08);
    padding: 22px 24px;
  }

  .title{
    font-size: 20px; font-weight: 800; margin:0 0 4px 0;
    background: linear-gradient(90deg, var(--brand1), var(--brand2));
    -webkit-background-clip: text; background-clip: text; color: transparent;
  }
  .subtitle{ margin:0 0 16px 0; color: var(--muted); font-size: .95rem; }

  .form-grid{
    display:grid; gap:14px;
    grid-template-columns: 1fr;
  }

  label{
    display:block; font-weight: 700; margin-bottom: 6px;
  }

  input[type="text"],
  input[type="email"]{
    width:100%; padding: 10px 12px;
    border-radius: 8px; border:1px solid var(--line);
    background: #fff; color: var(--text); outline: none;
    box-shadow: inset 0 1px 0 rgba(0,0,0,.02);
  }
  @media (prefers-color-scheme: dark){
    input[type="text"], input[type="email"]{ background:#0f172a; }
  }

  input[type="text"]:focus,
  input[type="email"]:focus{
    border-color: var(--focus);
    box-shadow: 0 0 0 3px rgba(96,165,250,.25);
  }

  .actions{
    display:flex; gap:10px; align-items:center; margin-top: 8px;
  }

  .btn{
    appearance:none; border:none; cursor:pointer; font-weight:700;
    padding:10px 16px; border-radius: 10px; color:#fff;
    background: linear-gradient(90deg, var(--brand1), var(--brand2));
    box-shadow: 0 6px 20px rgba(0,0,0,.15);
    transition: transform .12s ease, filter .15s ease;
  }
  .btn:hover{ transform: translateY(-1px); filter: brightness(1.05); }
  .link{
    text-decoration:none; color: var(--muted); font-weight:700;
  }
  .link:hover{ text-decoration: underline; }

  /* Compact spacing for smaller screens */
  @media (max-width: 420px){
    .card{ padding:18px }
  }
</style>

</head>
<body>
<form action="doadd" method="post">
<div>
    <label>ID:</label><br>
    <input type="text" name="id" required><br><br>

    <label>Name:</label><br>
    <input type="text" name="name" required><br><br>

    <label>Email:</label><br>
    <input type="email" name="email" required><br><br>

    <input type="submit">
    </div>
</form>
</form>
</body>
</html>