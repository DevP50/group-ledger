<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <meta name="description" content="Make group project contributions visible with clear tasks, evidence-based reviews, and fairer assessment.">
  <title>GroupLedger | Fairer group project assessment</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="home-nav">
  <a class="home-brand" href="${pageContext.request.contextPath}/" aria-label="GroupLedger home">
    <span class="brand-mark" aria-hidden="true">G</span>
    <span>GroupLedger</span>
  </a>
  <nav class="home-nav-links" aria-label="Main navigation">
    <a href="#features">Features</a>
    <a href="#how-it-works">How it works</a>
    <c:choose>
      <c:when test="${not empty sessionScope.role}">
        <a class="btn" href="${pageContext.request.contextPath}/${sessionScope.role}/home">My dashboard</a>
      </c:when>
      <c:otherwise>
        <a class="btn" href="${pageContext.request.contextPath}/login">Log in</a>
      </c:otherwise>
    </c:choose>
  </nav>
</header>

<main>
  <section class="home-hero">
    <div class="hero-copy">
      <p class="eyebrow"><span></span> Better teamwork starts with visibility</p>
      <h1>Make every contribution <span>count.</span></h1>
      <p class="hero-description">
        Group projects work better when everyone’s effort is visible.
        GroupLedger brings tasks, evidence, and reviews together so teams can
        work with clarity and lecturers can assess with confidence.
      </p>
      <div class="hero-actions">
        <c:choose>
          <c:when test="${not empty sessionScope.role}">
            <a class="btn" href="${pageContext.request.contextPath}/${sessionScope.role}/home">Go to my dashboard <span aria-hidden="true">→</span></a>
          </c:when>
          <c:otherwise>
            <a class="btn" href="${pageContext.request.contextPath}/register">Get started <span aria-hidden="true">→</span></a>
          </c:otherwise>
        </c:choose>
        <a class="text-link" href="#how-it-works">See how it works <span aria-hidden="true">↓</span></a>
      </div>
      <p class="hero-note">A clearer record of the work behind every group project.</p>
    </div>

    <div class="hero-visual" aria-label="An overview of tasks, submissions, and reviewed contributions">
      <div class="visual-orbit orbit-one"></div>
      <div class="visual-orbit orbit-two"></div>
      <div class="overview-card">
        <div class="overview-heading">
          <div>
            <span class="overview-label">PROJECT OVERVIEW</span>
            <h2>Team progress</h2>
          </div>
          <span class="overview-dots" aria-hidden="true">•••</span>
        </div>
        <div class="progress-summary">
          <span class="progress-icon" aria-hidden="true">✓</span>
          <div><strong>Work, accounted for.</strong><span>Tasks and submissions in one place</span></div>
        </div>
        <div class="overview-divider"></div>
        <div class="overview-row">
          <span class="member-avatar avatar-blue">A</span>
          <span class="member-name">Assigned tasks</span>
          <span class="status-pill">Tracked</span>
        </div>
        <div class="overview-row">
          <span class="member-avatar avatar-green">E</span>
          <span class="member-name">Work evidence</span>
          <span class="status-pill">Recorded</span>
        </div>
        <div class="overview-row">
          <span class="member-avatar avatar-violet">R</span>
          <span class="member-name">Team reviews</span>
          <span class="status-pill">Reviewed</span>
        </div>
        <div class="overview-footer"><span></span> Clear records. Fairer outcomes.</div>
      </div>
      <div class="floating-note"><span aria-hidden="true">✦</span> Every effort, visible</div>
    </div>
  </section>

  <section class="home-benefits" id="features">
    <div class="section-heading">
      <p class="eyebrow">BUILT FOR BETTER GROUP WORK</p>
      <h2>Less guesswork. More clarity.</h2>
      <p>Give every role the tools to keep group projects moving and make contributions easier to understand.</p>
    </div>
    <div class="feature-grid">
      <article class="feature-card">
        <span class="feature-icon feature-icon-blue" aria-hidden="true">01</span>
        <h3>Know who’s doing what</h3>
        <p>Break assignments into clear tasks so responsibilities and progress are easy for the whole group to follow.</p>
      </article>
      <article class="feature-card">
        <span class="feature-icon feature-icon-green" aria-hidden="true">02</span>
        <h3>Keep work connected</h3>
        <p>Link submissions and evidence to the tasks they support, creating a useful record of work as it happens.</p>
      </article>
      <article class="feature-card">
        <span class="feature-icon feature-icon-violet" aria-hidden="true">03</span>
        <h3>Review with confidence</h3>
        <p>Leaders and lecturers can review submitted work with context instead of relying on last-minute recollections.</p>
      </article>
    </div>
  </section>

  <section class="home-process" id="how-it-works">
    <div class="process-intro">
      <p class="eyebrow">A SIMPLE WORKFLOW</p>
      <h2>From first task to final review.</h2>
      <p>Keep the project journey clear for students, group leaders, and lecturers.</p>
      <c:choose>
        <c:when test="${not empty sessionScope.role}">
          <a class="text-link" href="${pageContext.request.contextPath}/${sessionScope.role}/home">Open your dashboard <span aria-hidden="true">→</span></a>
        </c:when>
        <c:otherwise>
          <a class="text-link" href="${pageContext.request.contextPath}/register">Sign up for GroupLedger <span aria-hidden="true">→</span></a>
        </c:otherwise>
      </c:choose>
    </div>
    <ol class="process-list">
      <li><span>1</span><div><h3>Organize the work</h3><p>Lecturers set up assignments and groups; teams see what needs to be done.</p></div></li>
      <li><span>2</span><div><h3>Record progress</h3><p>Students submit task updates and evidence as they complete their work.</p></div></li>
      <li><span>3</span><div><h3>Review contributions</h3><p>Leaders and lecturers review the work with a clearer picture of each contribution.</p></div></li>
    </ol>
  </section>
</main>

<footer class="home-footer">
  <a class="home-brand" href="${pageContext.request.contextPath}/">
    <span class="brand-mark" aria-hidden="true">G</span>
    <span>GroupLedger</span>
  </a>
  <p>Clearer teamwork. Fairer assessment.</p>
</footer>
</body>
</html>