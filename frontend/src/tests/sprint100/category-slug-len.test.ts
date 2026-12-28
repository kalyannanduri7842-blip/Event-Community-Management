import { verifyCategorySlugLen } from '../../modules/sprint100/category-slug-len';

describe('verifyCategorySlugLen', () => {
  it('passes valid category_slug_len_val inside [3, 40] chars', () => {
    const res = verifyCategorySlugLen({ subjectId: 'admin-100-a', measured: 21.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 40 and invalid inputs', () => {
    expect(verifyCategorySlugLen({ subjectId: 'admin-100-b', measured: 49.25 }).passed).toBe(false);
    expect(() => verifyCategorySlugLen({ subjectId: '', measured: 21.5 })).toThrow('subjectId');
    expect(() => verifyCategorySlugLen({ subjectId: 'admin-100-c', measured: -3 })).toThrow('category_slug_len_val');
  });
});
