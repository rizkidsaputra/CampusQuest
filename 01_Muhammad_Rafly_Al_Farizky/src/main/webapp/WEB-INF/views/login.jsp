<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="id" data-theme="${theme == 'dark' ? 'dark' : 'light'}">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Masuk - CampusQuest</title>
  <link rel="stylesheet" href="${ctx}/assets/css/app.css?v=poe2-3">
</head>
<body>
<div class="dnd-login-page">
  <div class="dnd-login-tools">
    <form method="post" action="${ctx}/theme" class="dnd-theme-form">
      <input type="hidden" name="_csrf" value="${sessionScope.csrf}">
      <input type="hidden" name="mode" value="${theme == 'dark' ? 'light' : 'dark'}">
      <input type="hidden" name="next" value="/login">
      <button type="submit" class="dnd-topbar-btn dnd-theme-btn dnd-login-theme-btn"
              title="${theme == 'dark' ? 'Beralih ke mode terang' : 'Beralih ke mode gelap'}"
              aria-label="${theme == 'dark' ? 'Mode Terang' : 'Mode Gelap'}">
        <c:choose>
          <c:when test="${theme == 'dark'}">
            <svg class="dnd-theme-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
              <circle cx="12" cy="12" r="4"/>
              <path d="M12 2v2M12 20v2M4.93 4.93l1.41 1.41M17.66 17.66l1.41 1.41M2 12h2M20 12h2M4.93 19.07l1.41-1.41M17.66 6.34l1.41-1.41"/>
            </svg>
          </c:when>
          <c:otherwise>
            <svg class="dnd-theme-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
              <path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/>
            </svg>
          </c:otherwise>
        </c:choose>
        <span>${theme == 'dark' ? 'Terang' : 'Gelap'}</span>
      </button>
    </form>
  </div>
<main class="dnd-login-wrap">
  <section class="dnd-panel dnd-login-card">
    <div class="dnd-login-head">
      <svg class="dnd-login-emblem" viewBox="0 0 72 72" aria-hidden="true">
        <defs>
          <radialGradient id="poeCrestGlow" cx="50%" cy="50%" r="50%">
            <stop offset="0%" stop-color="#D1423B" stop-opacity="0.45"/>
            <stop offset="55%" stop-color="#8A1E1A" stop-opacity="0.16"/>
            <stop offset="100%" stop-color="#0C0907" stop-opacity="0"/>
          </radialGradient>
          <linearGradient id="poeGemCore" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stop-color="#E04F45"/>
            <stop offset="48%" stop-color="#9E1E1E"/>
            <stop offset="100%" stop-color="#4A0A0A"/>
          </linearGradient>
        </defs>
        <circle cx="36" cy="36" r="34" fill="url(#poeCrestGlow)"/>
        <polygon points="36,2 50,12 66,18 60,36 66,54 50,60 36,70 22,60 6,54 12,36 6,18 22,12" fill="#120E0B" stroke="#7A5F36" stroke-width="1.4"/>
        <polygon points="36,6 57,15 66,36 57,57 36,66 15,57 6,36 15,15" fill="none" stroke="#C8A25A" stroke-width="1.8"/>
        <circle cx="36" cy="36" r="22" fill="none" stroke="#5E4828" stroke-width="1.1" stroke-dasharray="3 3"/>
        <line x1="36" y1="2" x2="36" y2="14" stroke="#E6C782" stroke-width="1.5"/>
        <line x1="36" y1="58" x2="36" y2="70" stroke="#E6C782" stroke-width="1.5"/>
        <line x1="2" y1="36" x2="18" y2="36" stroke="#E6C782" stroke-width="1.5"/>
        <line x1="54" y1="36" x2="70" y2="36" stroke="#E6C782" stroke-width="1.5"/>
        <polygon points="36,13 51,36 36,59 21,36" fill="url(#poeGemCore)" stroke="#E6C782" stroke-width="1.8"/>
        <polygon points="36,19 45,36 36,53 27,36" fill="none" stroke="#F6D99B" stroke-width="1" stroke-opacity="0.72"/>
        <polygon points="36,24 31,34 36,31 41,34" fill="#FFD3B0" fill-opacity="0.45"/>
      </svg>
      <h1 class="dnd-login-title">CampusQuest</h1>
      <hr class="dnd-rule">
      <p class="dnd-login-meta">PBO · Enkapsulasi, Inheritance, Polymorphism</p>
    </div>

    <c:if test="${not empty flash}">
      <div class="dnd-alert"><c:out value="${flash}"/></div>
    </c:if>
    <c:if test="${not empty error}">
      <div class="dnd-alert dnd-alert-err"><c:out value="${error}"/></div>
    </c:if>

    <form method="post" action="${ctx}/login" class="dnd-form">
      <input type="hidden" name="_csrf" value="${sessionScope.csrf}">
      <div class="dnd-field">
        <label class="dnd-label" for="username">Username</label>
        <input class="dnd-input" id="username" name="username" type="text" autocomplete="username" required autofocus>
      </div>
      <div class="dnd-field">
        <label class="dnd-label" for="password">Password</label>
        <input class="dnd-input" id="password" name="password" type="password" autocomplete="current-password" required>
      </div>
      <div class="dnd-form-actions">
        <button type="submit" class="dnd-btn dnd-btn-primary dnd-login-btn">Masuk</button>
      </div>
    </form>
  </section>
<%@ include file="footer.jspf" %>
