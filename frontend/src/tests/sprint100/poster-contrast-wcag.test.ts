import { verifyPosterContrastWcag } from '../../modules/sprint100/poster-contrast-wcag';

describe('verifyPosterContrastWcag', () => {
  it('passes valid poster_contrast_wcag_val inside [4.5, 21] contrast_x', () => {
    const res = verifyPosterContrastWcag({ subjectId: 'events-100-a', measured: 12.75 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 21 and invalid inputs', () => {
    expect(verifyPosterContrastWcag({ subjectId: 'events-100-b', measured: 25.12 }).passed).toBe(false);
    expect(() => verifyPosterContrastWcag({ subjectId: '', measured: 12.75 })).toThrow('subjectId');
    expect(() => verifyPosterContrastWcag({ subjectId: 'events-100-c', measured: -3 })).toThrow('poster_contrast_wcag_val');
  });
});
