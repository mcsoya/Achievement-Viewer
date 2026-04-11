import React, { useState } from "react";

export default function Sidebar({ categories, bigCategory, setBigCategory, selectedCategoryName, setSelectedCategoryName, setSearchResult, completedIds }) {
  const [keyword, setKeyword] = useState("");

  const toggleCategory = (id) => {
    setBigCategory(bigCategory === id ? null : id);
  };

  const searchKeyword = () => {
    const temp = [];

    const searchTitle = keyword.toLowerCase().trim();
    setKeyword("");

    categories.forEach(big => {
        big.smallCategories?.forEach(small => {
            small.itemCategories?.forEach(item => {
                if (item.title.toLowerCase().includes(searchTitle)) {
                    temp.push(item);
                }
            });
        });
    });

    setBigCategory(null);
    setSelectedCategoryName(null);
    setSearchResult(temp);
  };

  const handleKeyDown = (e) => {
    // 엔터를 입력하고, 검색란이 비어있지 않다면 실행
    if (e.key === "Enter" && keyword.trim()) {
        if (!keyword.trim()) setSearchResult([]);
        else searchKeyword();
    }
  };

  const processedCategories = (categories ?? []).map(cat => {
    let total = 0;
    let done = 0;

    cat.smallCategories.forEach(small => {
        total += small.itemCategories.length;
        done += small.itemCategories.filter(item => completedIds.includes(item.id)).length;
    });

    return (
        <div key={cat.name} className="category-wrapper">
            <div className="category-item" onClick={() => toggleCategory(cat.name)} style={{ cursor: "pointer" }}>
                <img src="/images/trophy.png" alt={cat.name} className="category-icon" />
                <span className="category-title">{cat.name}</span>
                <span className="category-title">{`(${Math.ceil(done / total * 100)}%)`}</span>
            </div>

            {bigCategory === cat.name && (
                <div className="subcategory-list">
                    {(cat.smallCategories ?? []).map(small => {
                        const combineKey = `${cat.name}-${small.name}`;

                        const smallTotal = small.itemCategories.length;
                        const smallDone = small.itemCategories.filter(item => completedIds.includes(item.id)).length;

                        return (
                          <div
                            key={combineKey}
                            className={`subcategory-item ${selectedCategoryName === combineKey ? "active" : ""}`}
                            onClick={() => {
                              setSearchResult([]);
                              setSelectedCategoryName(combineKey);
                            }}
                          >
                            <span>{small.name}</span>
                            <span>{`${smallDone} / ${smallTotal}`}</span>
                          </div>
                        );
                    })}
                </div>
              )}
        </div>
    );
  });

  return (
    <aside className="sidebar">
      <input
        type="text"
        id="categorySearch"
        placeholder="업적 이름을 입력하세요"
        value={keyword}
        onChange={(e) => setKeyword(e.target.value)}
        onKeyDown={handleKeyDown}
      />

      {processedCategories}
    </aside>
  );
}