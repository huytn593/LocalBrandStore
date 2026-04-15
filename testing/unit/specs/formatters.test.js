import { describe, expect, it } from 'vitest';

import {
  displayVNPrice,
  formatPriceInput,
  parsePriceInput,
} from '../../../frontend/src/utils/priceFormatter.js';
import { formatDate, formatPrice } from '../../../frontend/src/utils/formatters.js';

describe('priceFormatter utilities', () => {
  it('formats numeric input for admin price fields', () => {
    expect(formatPriceInput(1200000)).toBe('1.200.000');
    expect(formatPriceInput('00045000')).toBe('45.000');
  });

  it('parses formatted strings back to raw numbers', () => {
    expect(parsePriceInput('1.200.000')).toBe(1200000);
    expect(parsePriceInput('')).toBe(0);
  });

  it('renders Vietnamese currency labels', () => {
    expect(displayVNPrice(199000)).toContain('199.000');
  });
});

describe('shared formatters', () => {
  it('formats empty prices safely', () => {
    expect(formatPrice(null)).toContain('0');
  });

  it('formats dates for vi-VN locale', () => {
    expect(formatDate('2026-04-14T10:30:00Z')).toMatch(/\d{2}\/\d{2}\/\d{4}/);
  });
});
