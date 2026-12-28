<%@ include file="header.jspf" %>

<div class="dnd-page-head">
  <div class="dnd-page-title-wrap">
    <h1 class="dnd-page-title">Penilaian</h1>
    <hr class="dnd-rule">
  </div>
</div>

<section class="dnd-panel">
  <div class="dnd-panel-head">
    <h2 class="dnd-panel-title">Tugas Masuk</h2>
    <span class="dnd-panel-meta"><c:out value="${submissions.size()}"/> tugas</span>
  </div>
  <hr class="dnd-rule dnd-rule-sm">

  <c:choose>
    <c:when test="${empty submissions}">
      <div class="dnd-empty">Belum ada tugas masuk.</div>
    </c:when>
    <c:otherwise>
      <div class="dnd-quest-list">
        <c:forEach items="${submissions}" var="p">
          <div class="dnd-quest-card">
            <div class="dnd-card-top">
              <div class="dnd-card-title-group">
                <span class="dnd-card-title"><c:out value="${p.quest.title}"/></span>
              </div>
              <div class="dnd-card-right">
                <span class="dnd-status ${p.graded ? 'status-COMPLETED' : 'status-SUBMITTED'}">
                  ${p.graded ? 'Sudah dinilai' : 'Belum dinilai'}
                </span>
              </div>
            </div>

            <div class="dnd-specs dnd-specs-3">
              <div class="dnd-spec">
                <span class="dnd-spec-label">Mahasiswa</span>
                <span class="dnd-spec-val"><c:out value="${p.student.username}"/> (<c:out value="${p.student.nim}"/>)</span>
              </div>
              <div class="dnd-spec">
                <span class="dnd-spec-label">Waktu Kumpul</span>
                <span class="dnd-spec-val dnd-spec-mono"><c:out value="${p.submittedLabel}"/></span>
              </div>
              <div class="dnd-spec">
                <span class="dnd-spec-label">Ketepatan</span>
                <span class="dnd-spec-val">${p.onTime ? 'Tepat waktu' : 'Terlambat'}</span>
              </div>
            </div>

            <div class="dnd-sub-actions">
              <a class="dnd-btn dnd-btn-sm" href="<c:out value='${p.driveUrl}'/>" target="_blank" rel="noopener noreferrer">Buka link Drive</a>
              <form method="post" action="${ctx}/grade" class="dnd-inline-form">
                <input type="hidden" name="_csrf" value="${sessionScope.csrf}">
                <input type="hidden" name="questId" value="${p.quest.id}">
                <input type="hidden" name="studentId" value="${p.student.id}">
                <input class="dnd-input dnd-score-input" type="number" name="score" min="0" max="100" step="1"
                       value="${p.assessment.score}" aria-label="Nilai" required>
                <button type="submit" class="dnd-btn dnd-btn-sm dnd-btn-primary">
                  ${p.graded ? 'Update nilai' : 'Beri nilai'}
                </button>
              </form>
            </div>
          </div>
        </c:forEach>
      </div>
    </c:otherwise>
  </c:choose>
</section>

<%@ include file="footer.jspf" %>
