<%@ include file="header.jspf" %>

<div class="dnd-page-head">
  <div class="dnd-page-title-wrap">
    <h1 class="dnd-page-title">Mahasiswa</h1>
    <hr class="dnd-rule">
  </div>
</div>

<section class="dnd-panel">
  <div class="dnd-panel-head">
    <h2 class="dnd-panel-title">Daftar Mahasiswa</h2>
    <span class="dnd-panel-meta"><c:out value="${students.size()}"/> orang</span>
  </div>
  <hr class="dnd-rule dnd-rule-sm">

  <c:choose>
    <c:when test="${empty students}">
      <div class="dnd-empty">Belum ada mahasiswa terdaftar.</div>
    </c:when>
    <c:otherwise>
      <div class="dnd-table-wrap">
        <table class="dnd-table">
          <thead>
            <tr>
              <th>Username</th>
              <th>NIM</th>
              <th>Progres</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach items="${students}" var="student">
              <tr>
                <td data-label="Username"><c:out value="${student.username}"/></td>
                <td data-label="NIM" class="dnd-spec-mono"><c:out value="${student.nim}"/></td>
                <td data-label="Progres"><a href="${ctx}/progress?studentId=${student.id}">Lihat progres</a></td>
              </tr>
            </c:forEach>
          </tbody>
        </table>
      </div>
    </c:otherwise>
  </c:choose>
</section>

<%@ include file="footer.jspf" %>
