import { checkPinBannerSlots } from '../../modules/sprint26/pin-banner-slots';

describe('checkPinBannerSlots', () => {
  it('passes valid pin_banner_slots_val readings within [1, 3] pins', () => {
    const res = checkPinBannerSlots({ targetId: 'messaging-26-a', reading: 2.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 3 and validates bounds', () => {
    expect(checkPinBannerSlots({ targetId: 'messaging-26-b', reading: 7.0 }).passed).toBe(false);
    expect(() => checkPinBannerSlots({ targetId: '', reading: 2.0 })).toThrow('targetId');
    expect(() => checkPinBannerSlots({ targetId: 'messaging-26-c', reading: -2 })).toThrow('pin_banner_slots_val');
  });
});
