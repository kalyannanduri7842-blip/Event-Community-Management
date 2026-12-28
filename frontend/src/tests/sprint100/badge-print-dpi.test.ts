import { verifyBadgePrintDpi } from '../../modules/sprint100/badge-print-dpi';

describe('verifyBadgePrintDpi', () => {
  it('passes valid badge_print_dpi_val inside [300, 1200] dpi', () => {
    const res = verifyBadgePrintDpi({ subjectId: 'volunteers-100-a', measured: 750.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 1200 and invalid inputs', () => {
    expect(verifyBadgePrintDpi({ subjectId: 'volunteers-100-b', measured: 1425.0 }).passed).toBe(false);
    expect(() => verifyBadgePrintDpi({ subjectId: '', measured: 750.0 })).toThrow('subjectId');
    expect(() => verifyBadgePrintDpi({ subjectId: 'volunteers-100-c', measured: -3 })).toThrow('badge_print_dpi_val');
  });
});
