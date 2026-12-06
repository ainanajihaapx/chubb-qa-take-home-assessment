\# Test Strategy – Claims Management Application



\## 1. Application Assessment



The application consists of a frontend, Backend-for-Frontend (BFF), Claims Service and supporting infrastructure, including Kafka and WebSocket for real-time updates.



The main business flow selected for testing was claim management, particularly claim submission, claim data handling and claim status transitions.



The supplied frontend project uses Next.js and React, while the backend uses Java and Spring Boot.



\## 2. Highest-Risk Areas



| Area | Risk | Reason |

|---|---|---|

| Claim submission | High | Incorrect handling may result in claims not being created or submitted correctly. |

| Input validation | High | Invalid incident details or claim amounts may lead to incorrect claim records. |

| API communication | High | Communication failures between frontend, BFF and Claims Service may interrupt claim submission. |

| Claim status transitions | High | Invalid status changes may affect claim processing and business workflows. |

| Authentication and authorisation | Medium | Incorrect access control may allow unauthorised access. |

| Real-time updates | Medium | WebSocket issues may prevent users from receiving updated claim information. |



\## 3. Testing Scope and Prioritisation



\### In Scope

\- Frontend connection status component behaviour.

\- Claim store state management, including fetching, loading, error handling and updates.

\- Backend claim domain validation and business rules.

\- Claim status transition behaviour.

\- Basic investigation of claim submission and real-time connection issues.



\### Out of Scope

\- Full end-to-end testing across every application layer.

\- Exhaustive testing of all screens and user journeys.

\- Full Kafka infrastructure and messaging validation.

\- Performance and load testing.

\- Visual regression testing.



These areas were deprioritised due to the assessment time constraint.



\## 4. Tests Implemented



| Test Layer | Coverage | Result |

|---|---|---:|

| Frontend component tests | ConnectionStatusIndicator | 4 passed |

| Frontend store tests | Claims store behaviour | 8 passed |

| Backend tests | Existing backend test suite | 14 passed |

| Domain-level integration tests | Claim creation and status transition behaviour | 4 passed |

| \*\*Total\*\* | | \*\*30 passed\*\* |



The ClaimDomainIntegrationTest verifies interactions between claim domain behaviour and status transitions. It does not represent a full UI-to-backend integration test.



\## 5. Issues and Observations



\- Claim submission encountered a connection reset when sending a POST request to the BFF endpoint.

\- WebSocket connection attempts repeatedly failed during application testing.

\- The root cause of these connection issues was not confirmed and requires further investigation.

\- The assessment brief describes an Angular frontend, whereas the supplied frontend project uses Next.js and React.



\## 6. Further Testing Recommendations



If more time were available, the next priorities would be:



1\. Investigate and verify the claim submission connection issue.

2\. Implement an end-to-end claim submission test across the frontend, BFF and Claims Service.

3\. Verify authentication and role-based access control.

4\. Test Kafka event publishing and real-time WebSocket updates.

5\. Expand regression coverage across the main claimant and administrator workflows.

6\. Consider performance and visual regression testing.



\## 7. Conclusion



Testing was prioritised around frontend behaviour, claim state management and backend business rules.



A total of 30 tests passed across the implemented test suites. However, full end-to-end integration coverage remains outstanding, particularly around claim submission and real-time updates.

