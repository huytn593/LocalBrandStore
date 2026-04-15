import { describe, expect, it } from 'vitest';

import { buildPaymentMockUrl } from '../../../frontend/src/utils/payment.js';

describe('payment utilities', () => {
  it('builds a mock payment URL using the API origin', () => {
    const url = buildPaymentMockUrl('order-123');

    expect(url).toContain('/payment/mock-success');
    expect(url).toContain('orderId=order-123');
    expect(url.startsWith('http://localhost:8080/api')).toBe(true);
  });
});
