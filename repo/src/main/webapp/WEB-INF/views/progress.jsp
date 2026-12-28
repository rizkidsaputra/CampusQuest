<%@ include file="header.jspf" %>

<c:forEach items="${skillRows}" var="s">
  <c:choose>
    <c:when test="${s.label == 'Encapsulation'}"><c:set var="skEncap" value="${s}"/></c:when>
    <c:when test="${s.label == 'Inheritance'}"><c:set var="skInher" value="${s}"/></c:when>
    <c:when test="${s.label == 'Abstraction'}"><c:set var="skAbstr" value="${s}"/></c:when>
    <c:when test="${s.label == 'Polymorphism'}"><c:set var="skPoly" value="${s}"/></c:when>
    <c:when test="${s.label == 'Discipline'}"><c:set var="skDisc" value="${s}"/></c:when>
    <c:when test="${s.label == 'Problem Solving'}"><c:set var="skProb" value="${s}"/></c:when>
    <c:when test="${s.label == 'Collaboration'}"><c:set var="skCollab" value="${s}"/></c:when>
  </c:choose>
</c:forEach>

<div class="dnd-page-head">
  <div class="dnd-page-title-wrap">
    <h1 class="dnd-page-title">Skill Tree</h1>
    <hr class="dnd-rule">
  </div>
  <div class="dnd-page-actions">
    <a class="dnd-btn" href="${ctx}/quests">Semua Quest</a>
  </div>
</div>

<div class="dnd-stack">
  <section class="dnd-panel">
    <div class="dnd-panel-head">
      <h2 class="dnd-panel-title">Status</h2>
      <span class="dnd-panel-meta"><c:out value="${progress.student.username}"/> (<c:out value="${progress.student.nim}"/>)</span>
    </div>
    <hr class="dnd-rule dnd-rule-sm">

    <div class="dnd-level-hud">
      <div class="dnd-lv-hex">
        <svg viewBox="0 0 64 64" aria-hidden="true">
          <defs>
            <radialGradient id="poeLifeOrbProg" cx="38%" cy="32%" r="65%">
              <stop offset="0%" stop-color="#D9453B"/>
              <stop offset="42%" stop-color="#9A1B1B"/>
              <stop offset="82%" stop-color="#4A0B0B"/>
              <stop offset="100%" stop-color="#220505"/>
            </radialGradient>
          </defs>
          <circle cx="32" cy="32" r="30" fill="#120E0B" stroke="#7A5F36" stroke-width="2"/>
          <circle cx="32" cy="32" r="25.5" fill="url(#poeLifeOrbProg)" stroke="#C8A25A" stroke-width="1.6"/>
          <path d="M14 26a20 20 0 0 1 16-14" fill="none" stroke="#FFD6BA" stroke-width="2.2" stroke-linecap="round" stroke-opacity="0.32"/>
          <polygon points="32,1 35,6 29,6" fill="#E6C782"/>
          <polygon points="32,63 35,58 29,58" fill="#E6C782"/>
          <polygon points="1,32 6,29 6,35" fill="#E6C782"/>
          <polygon points="63,32 58,29 58,35" fill="#E6C782"/>
        </svg>
        <span class="dnd-lv-label">LV</span>
        <span class="dnd-lv-num">${progress.level < 10 ? '0' : ''}<c:out value="${progress.level}"/></span>
      </div>
      <div class="dnd-exp-wrap">
        <div class="dnd-exp-head">
          <span>EXP Level</span>
          <span class="dnd-exp-num"><c:out value="${progress.totalExp}"/> (<c:out value="${progress.totalExp % 100}"/> / 100)</span>
        </div>
        <div class="dnd-exp-bar" role="progressbar" aria-label="EXP Level" aria-valuemin="0" aria-valuemax="100" aria-valuenow="${progress.totalExp % 100}">
          <div class="dnd-exp-fill exp-${progress.totalExp % 100}"></div>
          <div class="dnd-exp-ticks" aria-hidden="true"><span></span><span></span><span></span><span></span><span></span><span></span><span></span><span></span><span></span><span></span></div>
        </div>
      </div>
    </div>

    <div class="dnd-ability-grid dnd-ability-4-wide">
      <div class="dnd-ability">
        <span class="dnd-ability-label">Total EXP</span>
        <span class="dnd-ability-val"><c:out value="${progress.totalExp}"/></span>
      </div>
      <div class="dnd-ability">
        <span class="dnd-ability-label">Dinilai</span>
        <span class="dnd-ability-val"><c:out value="${progress.gradedCount}"/></span>
      </div>
      <div class="dnd-ability">
        <span class="dnd-ability-label">Tepat Waktu</span>
        <span class="dnd-ability-val"><c:out value="${progress.onTimeGradedCount}"/></span>
      </div>
      <div class="dnd-ability">
        <span class="dnd-ability-label">Achievement</span>
        <span class="dnd-ability-val"><c:out value="${earned.size()}"/>/4</span>
      </div>
    </div>
  </section>

  <section class="dnd-panel">
    <div class="dnd-panel-head">
      <h2 class="dnd-panel-title">Skill Graph</h2>
      <span class="dnd-panel-meta">7 simpul</span>
    </div>
    <hr class="dnd-rule dnd-rule-sm">

    <div class="sg-wrap">
      <input class="sg-radio" type="radio" name="sg-pick" id="sg-encap" checked>
      <input class="sg-radio" type="radio" name="sg-pick" id="sg-inher">
      <input class="sg-radio" type="radio" name="sg-pick" id="sg-abstr">
      <input class="sg-radio" type="radio" name="sg-pick" id="sg-poly">
      <input class="sg-radio" type="radio" name="sg-pick" id="sg-disc">
      <input class="sg-radio" type="radio" name="sg-pick" id="sg-prob">
      <input class="sg-radio" type="radio" name="sg-pick" id="sg-collab">

      <div class="sg-canvas">
        <svg class="sg-svg sg-svg-desktop" viewBox="0 0 960 440" preserveAspectRatio="xMidYMid meet" aria-hidden="true">
          <defs>
            <pattern id="dndMapGridDesk" width="120" height="120" patternUnits="userSpaceOnUse">
              <circle cx="18" cy="24" r="1.1" fill="#6A5A42" fill-opacity="0.65"/>
              <circle cx="76" cy="14" r="0.8" fill="#3E3529" fill-opacity="0.8"/>
              <circle cx="104" cy="48" r="1.2" fill="#8C7654" fill-opacity="0.5"/>
              <circle cx="38" cy="82" r="0.9" fill="#5A4B37" fill-opacity="0.7"/>
              <circle cx="88" cy="96" r="1.3" fill="#6A5A42" fill-opacity="0.6"/>
              <circle cx="12" cy="108" r="0.8" fill="#3E3529" fill-opacity="0.75"/>
            </pattern>
          </defs>
          <rect width="960" height="440" fill="url(#dndMapGridDesk)"/>
          <line class="sg-compass-ray" x1="250" y1="20" x2="710" y2="420"/>
          <line class="sg-compass-ray" x1="250" y1="420" x2="710" y2="20"/>
          <line class="sg-compass-ray" x1="60" y1="220" x2="900" y2="220"/>
          <circle class="sg-compass-ring" cx="480" cy="220" r="88"/>
          <circle class="sg-compass-dash" cx="480" cy="220" r="140"/>
          <circle class="sg-compass-ring" cx="480" cy="220" r="200"/>
          <line class="sg-divider" x1="480" y1="16" x2="480" y2="424"/>
          <text class="sg-branch-text" x="24" y="30">CABANG I: PBO</text>
          <text class="sg-branch-text" x="504" y="30">CABANG II: ADVENTURER</text>

          <line class="sg-edge ${skEncap.rank.name() == 'ADEPT' ? 'edge-adept' : (skEncap.points > 0 ? 'edge-active' : '')}" x1="480" y1="220" x2="330" y2="220"/>
          <line class="sg-edge ${skInher.rank.name() == 'ADEPT' ? 'edge-adept' : (skInher.points > 0 ? 'edge-active' : '')}" x1="330" y1="220" x2="210" y2="110"/>
          <line class="sg-edge ${skAbstr.rank.name() == 'ADEPT' ? 'edge-adept' : (skAbstr.points > 0 ? 'edge-active' : '')}" x1="330" y1="220" x2="210" y2="330"/>
          <line class="sg-edge ${skPoly.rank.name() == 'ADEPT' ? 'edge-adept' : (skPoly.points > 0 ? 'edge-active' : '')}" x1="210" y1="110" x2="90" y2="220"/>
          <line class="sg-edge ${skPoly.rank.name() == 'ADEPT' ? 'edge-adept' : (skPoly.points > 0 ? 'edge-active' : '')}" x1="210" y1="330" x2="90" y2="220"/>
          <line class="sg-edge-link" x1="210" y1="110" x2="210" y2="330"/>

          <line class="sg-edge ${skDisc.rank.name() == 'ADEPT' ? 'edge-adept' : (skDisc.points > 0 ? 'edge-active' : '')}" x1="480" y1="220" x2="630" y2="220"/>
          <line class="sg-edge ${skProb.rank.name() == 'ADEPT' ? 'edge-adept' : (skProb.points > 0 ? 'edge-active' : '')}" x1="630" y1="220" x2="770" y2="110"/>
          <line class="sg-edge ${skCollab.rank.name() == 'ADEPT' ? 'edge-adept' : (skCollab.points > 0 ? 'edge-active' : '')}" x1="630" y1="220" x2="770" y2="330"/>
          <line class="sg-edge-link" x1="770" y1="110" x2="770" y2="330"/>
        </svg>

        <svg class="sg-svg sg-svg-mobile" viewBox="0 0 360 650" preserveAspectRatio="xMidYMid meet" aria-hidden="true">
          <defs>
            <pattern id="dndMapGridMob" width="90" height="90" patternUnits="userSpaceOnUse">
              <circle cx="14" cy="18" r="1.0" fill="#6A5A42" fill-opacity="0.65"/>
              <circle cx="64" cy="12" r="0.8" fill="#3E3529" fill-opacity="0.8"/>
              <circle cx="78" cy="56" r="1.1" fill="#8C7654" fill-opacity="0.5"/>
              <circle cx="28" cy="72" r="0.9" fill="#5A4B37" fill-opacity="0.7"/>
            </pattern>
          </defs>
          <rect width="360" height="650" fill="url(#dndMapGridMob)"/>
          <line class="sg-compass-ray" x1="180" y1="16" x2="180" y2="634"/>
          <line class="sg-compass-ray" x1="20" y1="118" x2="340" y2="398"/>
          <line class="sg-compass-ray" x1="340" y1="118" x2="20" y2="398"/>
          <circle class="sg-compass-ring" cx="180" cy="62" r="52"/>
          <circle class="sg-compass-dash" cx="180" cy="258" r="102"/>
          <line class="sg-divider" x1="16" y1="404" x2="344" y2="404"/>
          <text class="sg-branch-text" x="16" y="24">CABANG I: PBO</text>
          <text class="sg-branch-text" x="16" y="426">CABANG II: ADVENTURER</text>

          <line class="sg-edge ${skEncap.rank.name() == 'ADEPT' ? 'edge-adept' : (skEncap.points > 0 ? 'edge-active' : '')}" x1="180" y1="62" x2="180" y2="168"/>
          <line class="sg-edge ${skInher.rank.name() == 'ADEPT' ? 'edge-adept' : (skInher.points > 0 ? 'edge-active' : '')}" x1="180" y1="168" x2="88" y2="258"/>
          <line class="sg-edge ${skAbstr.rank.name() == 'ADEPT' ? 'edge-adept' : (skAbstr.points > 0 ? 'edge-active' : '')}" x1="180" y1="168" x2="272" y2="258"/>
          <line class="sg-edge ${skPoly.rank.name() == 'ADEPT' ? 'edge-adept' : (skPoly.points > 0 ? 'edge-active' : '')}" x1="88" y1="258" x2="180" y2="348"/>
          <line class="sg-edge ${skPoly.rank.name() == 'ADEPT' ? 'edge-adept' : (skPoly.points > 0 ? 'edge-active' : '')}" x1="272" y1="258" x2="180" y2="348"/>
          <line class="sg-edge-link" x1="88" y1="258" x2="272" y2="258"/>

          <path class="sg-edge ${skDisc.rank.name() == 'ADEPT' ? 'edge-adept' : (skDisc.points > 0 ? 'edge-active' : '')}" d="M 180 62 L 336 62 L 336 474 L 180 474"/>
          <line class="sg-edge ${skProb.rank.name() == 'ADEPT' ? 'edge-adept' : (skProb.points > 0 ? 'edge-active' : '')}" x1="180" y1="474" x2="88" y2="562"/>
          <line class="sg-edge ${skCollab.rank.name() == 'ADEPT' ? 'edge-adept' : (skCollab.points > 0 ? 'edge-active' : '')}" x1="180" y1="474" x2="272" y2="562"/>
          <line class="sg-edge-link" x1="88" y1="562" x2="272" y2="562"/>
        </svg>

        <div class="sg-core">
          <svg class="sg-core-svg" viewBox="0 0 80 80" aria-hidden="true">
            <polygon points="40,2 53,11 69,11 69,27 78,40 69,53 69,69 53,69 40,78 27,69 11,69 11,53 2,40 11,27 11,11 27,11" fill="#140F0C" stroke="#7A5F36" stroke-width="1.6"/>
            <polygon points="40,7 63,17 73,40 63,63 40,73 17,63 7,40 17,17" fill="#1C130F" stroke="#E6C782" stroke-width="2"/>
            <circle cx="40" cy="40" r="22" fill="none" stroke="#9E2222" stroke-width="1.8"/>
            <polygon points="40,2 43,9 37,9" fill="#E6C782"/>
            <polygon points="40,78 43,71 37,71" fill="#E6C782"/>
            <polygon points="2,40 9,37 9,43" fill="#E6C782"/>
            <polygon points="78,40 71,37 71,43" fill="#E6C782"/>
          </svg>
          <span class="sg-core-tag">LV</span>
          <span class="sg-core-lv">${progress.level < 10 ? '0' : ''}<c:out value="${progress.level}"/></span>
        </div>

        <label class="sg-node sg-n-encap ${skEncap.rank.name() == 'ADEPT' ? 'node-adept' : (skEncap.points > 0 ? 'node-active' : '')}" for="sg-encap">
          <span class="sg-orb">
            <svg class="sg-node-icon" viewBox="0 0 24 24" aria-hidden="true"><path d="M12 3l8 3v6c0 5-3.4 8.2-8 10c-4.6-1.8-8-5-8-10V6l8-3z" fill="none" stroke="currentColor" stroke-width="1.8"/><rect x="9.5" y="10" width="5" height="4" fill="none" stroke="currentColor" stroke-width="1.5"/></svg>
            <span class="sg-pts"><c:out value="${skEncap.points}"/>/6</span>
          </span>
          <span class="sg-label"><c:out value="${skEncap.label}"/></span>
        </label>

        <label class="sg-node sg-n-inher ${skInher.rank.name() == 'ADEPT' ? 'node-adept' : (skInher.points > 0 ? 'node-active' : '')}" for="sg-inher">
          <span class="sg-orb">
            <svg class="sg-node-icon" viewBox="0 0 24 24" aria-hidden="true"><circle cx="12" cy="6" r="2.5" fill="none" stroke="currentColor" stroke-width="1.8"/><circle cx="6.5" cy="18" r="2.5" fill="none" stroke="currentColor" stroke-width="1.8"/><circle cx="17.5" cy="18" r="2.5" fill="none" stroke="currentColor" stroke-width="1.8"/><path d="M12 8.5v4m0 0l-5.5 3m5.5-3l5.5 3" fill="none" stroke="currentColor" stroke-width="1.6"/></svg>
            <span class="sg-pts"><c:out value="${skInher.points}"/>/6</span>
          </span>
          <span class="sg-label"><c:out value="${skInher.label}"/></span>
        </label>

        <label class="sg-node sg-n-abstr ${skAbstr.rank.name() == 'ADEPT' ? 'node-adept' : (skAbstr.points > 0 ? 'node-active' : '')}" for="sg-abstr">
          <span class="sg-orb">
            <svg class="sg-node-icon" viewBox="0 0 24 24" aria-hidden="true"><polygon points="12,3 20,7.5 20,16.5 12,21 4,16.5 4,7.5" fill="none" stroke="currentColor" stroke-width="1.7"/><polygon points="12,7.5 16,12 12,16.5 8,12" fill="none" stroke="currentColor" stroke-width="1.5"/></svg>
            <span class="sg-pts"><c:out value="${skAbstr.points}"/>/6</span>
          </span>
          <span class="sg-label"><c:out value="${skAbstr.label}"/></span>
        </label>

        <label class="sg-node sg-n-poly ${skPoly.rank.name() == 'ADEPT' ? 'node-adept' : (skPoly.points > 0 ? 'node-active' : '')}" for="sg-poly">
          <span class="sg-orb">
            <svg class="sg-node-icon" viewBox="0 0 24 24" aria-hidden="true"><circle cx="12" cy="8.5" r="4" fill="none" stroke="currentColor" stroke-width="1.7"/><circle cx="8.5" cy="15" r="4" fill="none" stroke="currentColor" stroke-width="1.7"/><circle cx="15.5" cy="15" r="4" fill="none" stroke="currentColor" stroke-width="1.7"/></svg>
            <span class="sg-pts"><c:out value="${skPoly.points}"/>/6</span>
          </span>
          <span class="sg-label"><c:out value="${skPoly.label}"/></span>
        </label>

        <label class="sg-node sg-n-disc ${skDisc.rank.name() == 'ADEPT' ? 'node-adept' : (skDisc.points > 0 ? 'node-active' : '')}" for="sg-disc">
          <span class="sg-orb">
            <svg class="sg-node-icon" viewBox="0 0 24 24" aria-hidden="true"><circle cx="12" cy="12" r="8.5" fill="none" stroke="currentColor" stroke-width="1.8"/><polyline points="12,7 12,12 15.5,14" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round"/></svg>
            <span class="sg-pts"><c:out value="${skDisc.points}"/>/6</span>
          </span>
          <span class="sg-label"><c:out value="${skDisc.label}"/></span>
        </label>

        <label class="sg-node sg-n-prob ${skProb.rank.name() == 'ADEPT' ? 'node-adept' : (skProb.points > 0 ? 'node-active' : '')}" for="sg-prob">
          <span class="sg-orb">
            <svg class="sg-node-icon" viewBox="0 0 24 24" aria-hidden="true"><circle cx="12" cy="12" r="8.5" fill="none" stroke="currentColor" stroke-width="1.7"/><polygon points="15.5,8.5 13,13 8.5,15.5 11,11" fill="currentColor"/></svg>
            <span class="sg-pts"><c:out value="${skProb.points}"/>/6</span>
          </span>
          <span class="sg-label"><c:out value="${skProb.label}"/></span>
        </label>

        <label class="sg-node sg-n-collab ${skCollab.rank.name() == 'ADEPT' ? 'node-adept' : (skCollab.points > 0 ? 'node-active' : '')}" for="sg-collab">
          <span class="sg-orb">
            <svg class="sg-node-icon" viewBox="0 0 24 24" aria-hidden="true"><circle cx="9" cy="9" r="3" fill="none" stroke="currentColor" stroke-width="1.7"/><circle cx="16" cy="10" r="2.5" fill="none" stroke="currentColor" stroke-width="1.7"/><path d="M4 19c0-2.8 2.2-4.5 5-4.5s5 1.7 5 4.5M14 19c.4-2 1.8-3.3 4-3.3c1.6 0 2.7.9 3 2.5" fill="none" stroke="currentColor" stroke-width="1.7"/></svg>
            <span class="sg-pts"><c:out value="${skCollab.points}"/>/6</span>
          </span>
          <span class="sg-label"><c:out value="${skCollab.label}"/></span>
        </label>
      </div>

      <div class="sg-inspector" aria-live="polite">
        <div class="sg-detail sg-d-encap">
          <div class="sg-detail-head">
            <div class="sg-detail-title-wrap">
              <span class="sg-detail-title"><c:out value="${skEncap.label}"/></span>
              <span class="sg-detail-branch">PBO</span>
            </div>
            <div class="sg-detail-stats">
              <span class="sg-detail-rank"><c:out value="${skEncap.points}"/>/6 (<c:out value="${skEncap.rank}"/>)</span>
              <div class="dnd-pips" role="progressbar" aria-label="<c:out value='${skEncap.label}'/>" aria-valuemin="0" aria-valuemax="6" aria-valuenow="${skEncap.points > 6 ? 6 : skEncap.points}">
                <c:forEach begin="1" end="6" var="step"><span class="dnd-pip ${skEncap.points >= step ? 'on' : ''}"></span></c:forEach>
              </div>
            </div>
          </div>
          <p class="sg-detail-hint">Novice 1-2, Apprentice 3-5, Adept 6+.</p>
        </div>

        <div class="sg-detail sg-d-inher">
          <div class="sg-detail-head">
            <div class="sg-detail-title-wrap">
              <span class="sg-detail-title"><c:out value="${skInher.label}"/></span>
              <span class="sg-detail-branch">PBO</span>
            </div>
            <div class="sg-detail-stats">
              <span class="sg-detail-rank"><c:out value="${skInher.points}"/>/6 (<c:out value="${skInher.rank}"/>)</span>
              <div class="dnd-pips" role="progressbar" aria-label="<c:out value='${skInher.label}'/>" aria-valuemin="0" aria-valuemax="6" aria-valuenow="${skInher.points > 6 ? 6 : skInher.points}">
                <c:forEach begin="1" end="6" var="step"><span class="dnd-pip ${skInher.points >= step ? 'on' : ''}"></span></c:forEach>
              </div>
            </div>
          </div>
          <p class="sg-detail-hint">Novice 1-2, Apprentice 3-5, Adept 6+.</p>
        </div>

        <div class="sg-detail sg-d-abstr">
          <div class="sg-detail-head">
            <div class="sg-detail-title-wrap">
              <span class="sg-detail-title"><c:out value="${skAbstr.label}"/></span>
              <span class="sg-detail-branch">PBO</span>
            </div>
            <div class="sg-detail-stats">
              <span class="sg-detail-rank"><c:out value="${skAbstr.points}"/>/6 (<c:out value="${skAbstr.rank}"/>)</span>
              <div class="dnd-pips" role="progressbar" aria-label="<c:out value='${skAbstr.label}'/>" aria-valuemin="0" aria-valuemax="6" aria-valuenow="${skAbstr.points > 6 ? 6 : skAbstr.points}">
                <c:forEach begin="1" end="6" var="step"><span class="dnd-pip ${skAbstr.points >= step ? 'on' : ''}"></span></c:forEach>
              </div>
            </div>
          </div>
          <p class="sg-detail-hint">Novice 1-2, Apprentice 3-5, Adept 6+.</p>
        </div>

        <div class="sg-detail sg-d-poly">
          <div class="sg-detail-head">
            <div class="sg-detail-title-wrap">
              <span class="sg-detail-title"><c:out value="${skPoly.label}"/></span>
              <span class="sg-detail-branch">PBO</span>
            </div>
            <div class="sg-detail-stats">
              <span class="sg-detail-rank"><c:out value="${skPoly.points}"/>/6 (<c:out value="${skPoly.rank}"/>)</span>
              <div class="dnd-pips" role="progressbar" aria-label="<c:out value='${skPoly.label}'/>" aria-valuemin="0" aria-valuemax="6" aria-valuenow="${skPoly.points > 6 ? 6 : skPoly.points}">
                <c:forEach begin="1" end="6" var="step"><span class="dnd-pip ${skPoly.points >= step ? 'on' : ''}"></span></c:forEach>
              </div>
            </div>
          </div>
          <p class="sg-detail-hint">Novice 1-2, Apprentice 3-5, Adept 6+.</p>
        </div>

        <div class="sg-detail sg-d-disc">
          <div class="sg-detail-head">
            <div class="sg-detail-title-wrap">
              <span class="sg-detail-title"><c:out value="${skDisc.label}"/></span>
              <span class="sg-detail-branch">Adventurer</span>
            </div>
            <div class="sg-detail-stats">
              <span class="sg-detail-rank"><c:out value="${skDisc.points}"/>/6 (<c:out value="${skDisc.rank}"/>)</span>
              <div class="dnd-pips" role="progressbar" aria-label="<c:out value='${skDisc.label}'/>" aria-valuemin="0" aria-valuemax="6" aria-valuenow="${skDisc.points > 6 ? 6 : skDisc.points}">
                <c:forEach begin="1" end="6" var="step"><span class="dnd-pip ${skDisc.points >= step ? 'on' : ''}"></span></c:forEach>
              </div>
            </div>
          </div>
          <p class="sg-detail-hint">Novice 1-2, Apprentice 3-5, Adept 6+.</p>
        </div>

        <div class="sg-detail sg-d-prob">
          <div class="sg-detail-head">
            <div class="sg-detail-title-wrap">
              <span class="sg-detail-title"><c:out value="${skProb.label}"/></span>
              <span class="sg-detail-branch">Adventurer</span>
            </div>
            <div class="sg-detail-stats">
              <span class="sg-detail-rank"><c:out value="${skProb.points}"/>/6 (<c:out value="${skProb.rank}"/>)</span>
              <div class="dnd-pips" role="progressbar" aria-label="<c:out value='${skProb.label}'/>" aria-valuemin="0" aria-valuemax="6" aria-valuenow="${skProb.points > 6 ? 6 : skProb.points}">
                <c:forEach begin="1" end="6" var="step"><span class="dnd-pip ${skProb.points >= step ? 'on' : ''}"></span></c:forEach>
              </div>
            </div>
          </div>
          <p class="sg-detail-hint">Novice 1-2, Apprentice 3-5, Adept 6+.</p>
        </div>

        <div class="sg-detail sg-d-collab">
          <div class="sg-detail-head">
            <div class="sg-detail-title-wrap">
              <span class="sg-detail-title"><c:out value="${skCollab.label}"/></span>
              <span class="sg-detail-branch">Adventurer</span>
            </div>
            <div class="sg-detail-stats">
              <span class="sg-detail-rank"><c:out value="${skCollab.points}"/>/6 (<c:out value="${skCollab.rank}"/>)</span>
              <div class="dnd-pips" role="progressbar" aria-label="<c:out value='${skCollab.label}'/>" aria-valuemin="0" aria-valuemax="6" aria-valuenow="${skCollab.points > 6 ? 6 : skCollab.points}">
                <c:forEach begin="1" end="6" var="step"><span class="dnd-pip ${skCollab.points >= step ? 'on' : ''}"></span></c:forEach>
              </div>
            </div>
          </div>
          <p class="sg-detail-hint">Novice 1-2, Apprentice 3-5, Adept 6+.</p>
        </div>
      </div>
    </div>
  </section>

  <section class="dnd-panel">
    <div class="dnd-panel-head">
      <h2 class="dnd-panel-title">Achievement</h2>
      <span class="dnd-panel-meta"><c:out value="${earned.size()}"/> / 4</span>
    </div>
    <hr class="dnd-rule dnd-rule-sm">

    <div class="seal-grid">
      <c:forEach items="${achievementCodes}" var="code">
        <article class="seal-card ${earned.contains(code) ? 'earned' : ''}">
          <svg class="seal-icon" viewBox="0 0 48 48" aria-hidden="true">
            <path class="seal-outer" d="M24 3l4.2 3.2 5.2-.6 2.6 4.6 5.1 1.3.7 5.2 4.2 3.3-1.4 5 2.4 4.7-3.4 4 .3 5.2-4.8 2.2-1.8 4.9-5.2-.2-3.7 3.7-4.7-2.4-5 .9-3.1-4.2-5.2-1.1-.8-5.2-4.2-3.2 1.4-5-2.4-4.7 3.4-4-.3-5.2 4.8-2.2 1.8-4.9 5.2.2z"
                  fill="currentColor" stroke-width="1.4"/>
            <circle class="seal-ring" cx="24" cy="24" r="13.5" fill="none" stroke-width="1.4"/>
            <c:choose>
              <c:when test="${earned.contains(code)}">
                <path class="seal-check" d="M18.5 24.5l3.8 3.8 7.6-8.2" fill="none" stroke-width="2.8" stroke-linecap="round" stroke-linejoin="round"/>
              </c:when>
              <c:otherwise>
                <polygon class="seal-lock" points="24,16 30,24 24,32 18,24" fill="none" stroke-width="1.6"/>
              </c:otherwise>
            </c:choose>
          </svg>
          <div class="seal-body">
            <div class="seal-head">
              <span class="seal-title"><c:out value="${code.label}"/></span>
              <span class="seal-state">${earned.contains(code) ? 'Diperoleh' : 'Terkunci'}</span>
            </div>
            <p class="seal-desc"><c:out value="${code.description}"/></p>
          </div>
        </article>
      </c:forEach>
    </div>
  </section>
</div>

<%@ include file="footer.jspf" %>
