import React, { useState, useEffect } from "react";
import Sidebar from "./SideBar";
import AchievementList from "./AchievementList";
//import { categoriesData } from "./achievements";
import "./css/styles.css";
import axios from 'axios';

export default function Main() {
  const [categories, setCategories] = useState([]);         // 전체 업적 불러오기
  const [bigCategory, setBigCategory] = useState(null);
  const [selectedSmallCategory, setSelectedSmallCategory] = useState(null);
  const [completedIds, setCompletedIds] = useState([]);     // 완료한 업적을 보관하는 로컬스토리지
  const [searchResult, setSearchResult] = useState([]);

  useEffect(() => {
    // 1. 로컬 스토리지 데이터 가져오기
    const localStorageSaved = localStorage.getItem("completedAchievements");
    setCompletedIds(localStorageSaved ? JSON.parse(localStorageSaved) : []);

    // 2. DB 데이터 가져오기
    axios.get('/api/achievements').then(response => {
                setCategories(response.data);
                console.log(response.data);
    }).catch(error => {console.error('에러 발생:', error);});
  }, []);

  // 업적 완료 상태 토글
  const updateAchievement = (achievementId) => {
    let newCompleted;

    if (completedIds.includes(achievementId)) newCompleted = completedIds.filter(id => id !== achievementId);
    else newCompleted = [...completedIds, achievementId];
    newCompleted.sort((a, b) => a - b);

    setCompletedIds(newCompleted);
    localStorage.setItem("completedAchievements", JSON.stringify(newCompleted));
  };

  // 선택된 소메뉴의 업적 리스트
  let currentAchievements = [];

  for (const cat of categories) {
    const small = cat.smallCategories?.find(
      s => `${cat.name}-${s.name}` === selectedSmallCategory
    );

    if (small) {
      currentAchievements = small.itemCategories;
      break;
    }
  }

  // 총 진행도 계산
  const totalAchievements = categories.reduce((sum, cat) => sum + cat.smallCategories.reduce(
        (s, sub) => s + sub.itemCategories.length, 0), 0);

  const totalCompleted = categories.reduce((sum, cat) => sum + cat.smallCategories.reduce(
        (s, sub) => s + sub.itemCategories.filter(a => completedIds.includes(a.id)).length, 0), 0);

  const totalPercent = (totalAchievements > 0) ? (totalCompleted / totalAchievements) * 100 : 0;

  return (
    <div className="app">
      <header className="header">
        <div
          className="header-title"
          onClick={() => {
            setBigCategory(null);
            setSelectedSmallCategory(null);
          }}
          style={{ cursor: "pointer" }}
        >
          <img src="/Images/controller.png" alt="Logo" className="header-icon" />
          <span className="header-text">Game Achievement</span>
        </div>
        <div className="header-right">
          <div>총 진행도: {totalCompleted} / {totalAchievements} ({Math.round(totalPercent)}%)</div>
        </div>
      </header>

      <div className="container">
        <Sidebar
          categories={categories}
          bigCategory={bigCategory}
          setBigCategory={setBigCategory}
          selectedCategoryName={selectedSmallCategory}
          setSelectedCategoryName={setSelectedSmallCategory}
          setSearchResult={setSearchResult}
          completedIds={completedIds}
        />
        <AchievementList
          achievements={currentAchievements}
          updateAchievement={updateAchievement}
          completedIds={completedIds}
          selectedSmallCategory={selectedSmallCategory}
          searchResult={searchResult}
        />
      </div>
    </div>
  );
}