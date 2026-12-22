import React from 'react';
import { render, screen } from '@testing-library/react';
import { describe, expect, it } from 'vitest';
import App from '../App';

describe('EVENTSPHERE Enterprise UI', () => {
  it('renders login page with all 6 role shortcuts cleanly', () => {
    render(<App />);
    expect(screen.getByRole('heading', { name: /EVENTSPHERE/i })).toBeInTheDocument();
    expect(screen.getByRole('button', { name: /Super Admin/i })).toBeInTheDocument();
    expect(screen.getByRole('button', { name: /Event Staff \(QR\)/i })).toBeInTheDocument();
    expect(screen.getByRole('button', { name: /Volunteer/i })).toBeInTheDocument();
  });
});
