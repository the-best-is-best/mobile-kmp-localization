import './Greeting.css';

import { useState } from 'react';
import { JSLogo } from '../JSLogo/JSLogo.tsx';
import { Greeting as KotlinGreeting, getCurrentLanguage, changeLanguage } from 'sharedLogic';
import type { AnimationEvent } from 'react';

export function Greeting() {
  const [isVisible, setIsVisible] = useState<boolean>(false);
  const [isAnimating, setIsAnimating] = useState<boolean>(false);
  const [currentLanguage, setCurrentLanguage] = useState<string>(() => getCurrentLanguage());
  const [greetingText, setGreetingText] = useState<string>(() => new KotlinGreeting().greet());

  const handleClick = () => {
    if (isVisible) {
      setIsAnimating(true);
    } else {
      setIsVisible(true);
    }
  };

  const handleLanguageToggle = () => {
    const baseLang = currentLanguage.substring(0, 2).toLowerCase();
    const nextLang = baseLang === 'en' ? 'fr' : 'en';
    changeLanguage(nextLang);
    setCurrentLanguage(getCurrentLanguage());
    setGreetingText(new KotlinGreeting().greet());
  };

  const handleAnimationEnd = (event: AnimationEvent<HTMLDivElement>) => {
    if (event.animationName === 'fadeOut') {
      setIsVisible(false);
      setIsAnimating(false);
    }
  };

  return (
    <div className="greeting-container">
      <button onClick={handleClick} className="greeting-button">
        Click me!
      </button>

      {isVisible && (
        <div className={isAnimating ? 'greeting-content fade-out' : 'greeting-content'} onAnimationEnd={handleAnimationEnd}>
          <JSLogo />
          <div>React: {greetingText}</div>
          <button onClick={handleLanguageToggle} className="language-button" style={{ marginTop: '10px', padding: '8px 16px', cursor: 'pointer' }}>
            Current language is {currentLanguage}
          </button>
        </div>
      )}
    </div>
  );
}
