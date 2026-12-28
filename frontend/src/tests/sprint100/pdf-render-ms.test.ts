import { verifyPdfRenderMs } from '../../modules/sprint100/pdf-render-ms';

describe('verifyPdfRenderMs', () => {
  it('passes valid pdf_render_ms_val inside [20, 600] ms', () => {
    const res = verifyPdfRenderMs({ subjectId: 'certificates-100-a', measured: 310.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 600 and invalid inputs', () => {
    expect(verifyPdfRenderMs({ subjectId: 'certificates-100-b', measured: 745.0 }).passed).toBe(false);
    expect(() => verifyPdfRenderMs({ subjectId: '', measured: 310.0 })).toThrow('subjectId');
    expect(() => verifyPdfRenderMs({ subjectId: 'certificates-100-c', measured: -3 })).toThrow('pdf_render_ms_val');
  });
});
