import React, { useState } from "react";
import ProgressBar from "./ProgressBar";
import ToggleSwitch from "./ToggleSwitch";

export default function AchievementList({ achievements, updateAchievement, completedIds, selectedSmallCategory, searchResult }) {
  const [showIncompleteOnly, setShowIncompleteOnly] = useState(false);
  const [showHiddenOnly, setHiddenOnly] = useState(false);

  // 선택된 소메뉴가 없으면 안내 문구만 표시
  if (searchResult.length === 0 && (!achievements || achievements.length === 0)) {
    return (
      <main className="content">
        <h2>업적을 선택하세요</h2>
      </main>
    );
  }

  // 완료한 업적 필터
  const isCompleted = (id) => completedIds.includes(id);

  const filteredAchievements = () => {
    if (searchResult.length > 0) {
        if (showHiddenOnly) {
            return showIncompleteOnly ? searchResult.filter(a => !isCompleted(a.id) && a.isHidden()) : searchResult.filter(a => a.hidden);
        }
        else return showIncompleteOnly ? searchResult.filter(a => !isCompleted(a.id)) : searchResult;
    }
    else {
        if (showHiddenOnly) {
            return showIncompleteOnly ? achievements.filter(a => !isCompleted(a.id) && a.hidden) : achievements.filter(a => a.hidden);
        }
        else return showIncompleteOnly ? achievements.filter(a => !isCompleted(a.id)) : achievements;
    }
  }

  // 제목 가져오기
  const getCategoryTitle = () => {
    if ((searchResult || []).length > 0) return "검색 결과";
    else return `${selectedSmallCategory.split("-")[0]}  「${selectedSmallCategory.split("-")[1]}」` || "선택된 업적"
  }

  // 진행도 계산
  const completedCount = filteredAchievements().filter(a => isCompleted(a.id)).length;
  const total = filteredAchievements().length;
  const percent = (total > 0) ? (completedCount / total) * 100 : 0;

  return (
    <main className="content">
      {<h2 className="selected-subcategory">
        {getCategoryTitle()}
      </h2>}

      {/* 진행도 */}
      <p>진행도: {completedCount} / {total} ({Math.round(percent)}%)</p>
      <ProgressBar progress={percent} />

      {/* 완료한 업적 토글 */}
      <div className="toggle-container">
        <span>전체</span>
        <ToggleSwitch
          checked={showIncompleteOnly}
          onChange={() => setShowIncompleteOnly(!showIncompleteOnly)}
        />
        <span>미완료 업적만 보기</span>
      </div>

      {/* 히든 업적 토글 */}
      <div className="toggle-container">
        <span>전체</span>
        <ToggleSwitch
          checked={showHiddenOnly}
          onChange={() => setHiddenOnly(!showHiddenOnly)}
        />
        <span>히든 업적만 보기</span>
      </div>

      {/* 업적 출력 */}
      {filteredAchievements().map(a => (
        <div key={a.id} className={"achievement-card " + (isCompleted(a.id) ? "completed" : "")}>
          {/* 좌측 */}
          <div className="achievement-left">
            <img src="/Images/test.png" alt={a.title} className="achievement-icon" />
          </div>

          {/* 중앙 */}
          <div className="achievement-center">
            <h3 className="achievement-title">{a.title}</h3>
            <p className="achievement-description">{a.description}</p>
          </div>

          {/* 우측 */}
          <div className="achievement-right">
            <div className="reward-group">
              <img src="/Images/Reward.png" alt="보상" className="reward-icon" />
              <span className="reward-count">{a.reward}</span>
            </div>
            <button
              className={isCompleted(a.id) ? "complete-btn" : "pending-btn"}
              onClick={() => updateAchievement(a.id)}
            >
              {isCompleted(a.id) ? "완료 ✓" : "미완료"}
            </button>
          </div>
        </div>
      ))}
    </main>
  );
}