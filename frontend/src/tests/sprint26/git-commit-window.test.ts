import { checkGitCommitWindow } from '../../modules/sprint26/git-commit-window';

describe('checkGitCommitWindow', () => {
  it('passes valid git_commit_window_val readings within [1, 48] hours', () => {
    const res = checkGitCommitWindow({ targetId: 'hackathon-26-a', reading: 24.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 48 and validates bounds', () => {
    expect(checkGitCommitWindow({ targetId: 'hackathon-26-b', reading: 59.75 }).passed).toBe(false);
    expect(() => checkGitCommitWindow({ targetId: '', reading: 24.5 })).toThrow('targetId');
    expect(() => checkGitCommitWindow({ targetId: 'hackathon-26-c', reading: -2 })).toThrow('git_commit_window_val');
  });
});
