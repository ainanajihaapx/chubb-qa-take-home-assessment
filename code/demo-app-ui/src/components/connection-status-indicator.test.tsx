
 // @vitest-environment jsdom
import { describe, it, expect, beforeEach, vi } from 'vitest';
import { render, screen, cleanup } from '@testing-library/react';
import '@testing-library/jest-dom/vitest';

vi.mock('../features/claims/stores/use-realtime-store', () => ({
  useRealtimeStore: vi.fn(),
}));

import { useRealtimeStore } from '../features/claims/stores/use-realtime-store';
import { ConnectionStatusIndicator } from './connection-status-indicator';

const mockState = {
  connectionState: 'disconnected',
  connectionError: null as string | null,
};

describe('ConnectionStatusIndicator', () => {
  beforeEach(() => {
    cleanup();

    mockState.connectionState = 'disconnected';
    mockState.connectionError = null;

    vi.clearAllMocks();

    vi.mocked(useRealtimeStore).mockImplementation(
      (selector: any) => selector(mockState),
    );
  });

  it('should display Offline when not connected', () => {
    render(<ConnectionStatusIndicator />);

    expect(screen.getByRole('status')).toHaveAttribute(
      'aria-label',
      'Connection status: Offline',
    );
    expect(screen.getByText('Offline')).toBeInTheDocument();
  });

  it('should display Live when connected', () => {
    mockState.connectionState = 'connected';

    render(<ConnectionStatusIndicator />);

    expect(screen.getByText('Live')).toBeInTheDocument();
    expect(screen.getByRole('status')).toHaveAttribute(
      'title',
      'Connected to real-time updates',
    );
  });

  it('should display Reconnecting when reconnecting', () => {
    mockState.connectionState = 'reconnecting';

    render(<ConnectionStatusIndicator />);

    expect(screen.getByText('Reconnecting...')).toBeInTheDocument();
  });

  it('should display Offline when connection error exists', () => {
    mockState.connectionState = 'connected';
    mockState.connectionError = 'Connection failed';

    render(<ConnectionStatusIndicator />);

    const offlineStatus = screen.getByRole('status');

    expect(offlineStatus).toHaveTextContent('Offline');
    expect(offlineStatus).toHaveAttribute(
      'title',
      'Real-time updates unavailable. Max reconnection attempts reached.',
    );
  });
});
