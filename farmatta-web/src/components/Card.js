import React from 'react';

const Card = ({ children, className = '', padding = 'md', shadow = 'md', border = true }) => {
  const baseClasses = 'bg-white rounded-lg';
  
  const paddings = {
    none: '',
    sm: 'p-4',
    md: 'p-6',
    lg: 'p-8'
  };
  
  const shadows = {
    none: '',
    sm: 'shadow-sm',
    md: 'shadow-md',
    lg: 'shadow-lg',
    xl: 'shadow-xl'
  };
  
  const borderClasses = border ? 'border border-gray-200' : '';
  
  const classes = `${baseClasses} ${paddings[padding]} ${shadows[shadow]} ${borderClasses} ${className}`;

  return <div className={classes}>{children}</div>;
};

export default Card;
