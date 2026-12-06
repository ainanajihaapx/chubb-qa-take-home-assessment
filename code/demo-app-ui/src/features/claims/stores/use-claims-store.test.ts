
import { describe, it, expect, beforeEach, vi } from 'vitest';
import { useClaimsStore } from './use-claims-store';
import { claimsApi } from '../../../lib/api/bff-client';
import { ResponseError } from '../../../lib/api/generated/runtime';
import type {
  ClaimSummaryResponse,
  ClaimStatus,
} from '../../../lib/api/bff-client';

vi.mock('../../../lib/api/bff-client', () => ({
  claimsApi: {
    listClaims: vi.fn(),
  },
}));

const mockClaim = (
  claimId: string,
  createdAt: Date,
  status: ClaimStatus = 'SUBMITTED' as ClaimStatus,
) =>
  ({
    claimId,
    createdAt,
    status,
  }) as ClaimSummaryResponse;

describe('useClaimsStore', () => {
  beforeEach(() => {
    vi.clearAllMocks();

    useClaimsStore.setState({
      claims: [],
      isLoading: false,
      error: null,
    });
  });

  it('should initialise with an empty claims list', () => {
    const state = useClaimsStore.getState();

    expect(state.claims).toEqual([]);
    expect(state.isLoading).toBe(false);
    expect(state.error).toBeNull();
  });

  it('should fetch claims and sort them by newest first', async () => {
    const olderClaim = mockClaim(
      'CLAIM-001',
      new Date('2026-01-01'),
    );

    const newerClaim = mockClaim(
      'CLAIM-002',
      new Date('2026-02-01'),
    );

    vi.mocked(claimsApi.listClaims).mockResolvedValue([
      olderClaim,
      newerClaim,
    ]);

    await useClaimsStore.getState().fetchClaims();

    const state = useClaimsStore.getState();

    expect(state.claims).toEqual([newerClaim, olderClaim]);
    expect(state.isLoading).toBe(false);
    expect(state.error).toBeNull();
  });

  it('should set loading state while fetching claims', async () => {
    let resolveRequest!: (value: ClaimSummaryResponse[]) => void;

    vi.mocked(claimsApi.listClaims).mockReturnValue(
      new Promise((resolve) => {
        resolveRequest = resolve;
      }),
    );

    const fetchPromise = useClaimsStore.getState().fetchClaims();

    expect(useClaimsStore.getState().isLoading).toBe(true);

    resolveRequest([]);
    await fetchPromise;

    expect(useClaimsStore.getState().isLoading).toBe(false);
  });

  it('should handle unauthorized response', async () => {
    const response = new Response(null, { status: 401 });

    vi.mocked(claimsApi.listClaims).mockRejectedValue(
      new ResponseError(response),
    );

    await useClaimsStore.getState().fetchClaims();

    const state = useClaimsStore.getState();

    expect(state.isLoading).toBe(false);
    expect(state.error).toBe('UNAUTHORIZED');
  });

  it('should handle general API failure', async () => {
    vi.mocked(claimsApi.listClaims).mockRejectedValue(
      new Error('Network error'),
    );

    await useClaimsStore.getState().fetchClaims();

    const state = useClaimsStore.getState();

    expect(state.isLoading).toBe(false);
    expect(state.error).toBe('Failed to fetch claims');
  });

  it('should add a new claim to the beginning of the list', () => {
    const existingClaim = mockClaim(
      'CLAIM-001',
      new Date('2026-01-01'),
    );

    const newClaim = mockClaim(
      'CLAIM-002',
      new Date('2026-02-01'),
    );

    useClaimsStore.setState({ claims: [existingClaim] });

    useClaimsStore.getState().addClaim(newClaim);

    expect(useClaimsStore.getState().claims).toEqual([
      newClaim,
      existingClaim,
    ]);
  });

  it('should update the status of the matching claim only', () => {
    const firstClaim = mockClaim('CLAIM-001', new Date('2026-01-01'));
    const secondClaim = mockClaim('CLAIM-002', new Date('2026-02-01'));

    useClaimsStore.setState({
      claims: [firstClaim, secondClaim],
    });

    useClaimsStore.getState().updateClaimStatus(
      'CLAIM-001',
      'APPROVED' as ClaimStatus,
    );

    const claims = useClaimsStore.getState().claims;

    expect(claims[0].status).toBe('APPROVED');
    expect(claims[1].status).toBe(secondClaim.status);
  });

  it('should clear the current error', () => {
    useClaimsStore.setState({
      error: 'Failed to fetch claims',
    });

    useClaimsStore.getState().clearError();

    expect(useClaimsStore.getState().error).toBeNull();
  });
});
