import { useEffect, useState } from 'react';

function App() {
  const [districts, setDistricts] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetch('/api/public-housing/districts?page=1&size=10')
      .then((response) => {
        if (!response.ok) {
          throw new Error('데이터를 불러오는 중 오류가 발생했습니다.');
        }
        return response.text();
      })
      .then((text) => {
        setDistricts(text);
        setLoading(false);
      })
      .catch((err) => {
        setError(err.message);
        setLoading(false);
      });
  }, []);

  return (
    <div className="app-shell">
      <header>
        <h1>공공주택 단지 정보</h1>
        <p>Spring Boot + React + MySQL 기반 기본 목업</p>
      </header>

      <main>
        {loading && <p>로딩 중...</p>}
        {error && <p className="error">{error}</p>}
        {districts && (
          <section className="data-card">
            <h2>공공데이터 응답 미리보기</h2>
            <pre>{districts}</pre>
          </section>
        )}
      </main>
    </div>
  );
}

export default App;
