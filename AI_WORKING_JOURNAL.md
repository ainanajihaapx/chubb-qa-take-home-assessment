\# AI Working Journal – Claims Management Application



\## 1. Purpose



This journal documents how AI was used during the QA assessment, including suggestions that were accepted, challenged, or overridden. The objective was to use AI to accelerate test development while retaining human review and decision-making.



\## 2. AI Collaboration Log



| Activity | AI Contribution | Decision | Reasoning |

|---|---|---|---|

| Test strategy | Identified claim submission, input validation, authentication and real-time updates as high-risk areas. | Accepted | These areas involve important business flows and multiple system components. |

| Frontend component testing | Suggested tests for ConnectionStatusIndicator using React Testing Library and Vitest. | Accepted | Tests verify connection status from the user's perspective. |

| Frontend store testing | Suggested tests for claim store behaviour, including loading, errors, fetching and updating claims. | Accepted | These scenarios cover important state management behaviour. |

| Backend testing | Suggested testing claim domain validation and business rules. | Accepted | Claim validation and status transitions are important business rules. |

| Duplicate test creation | AI suggested creating ClaimTest.java again, although the test had already been created and executed. | Challenged | Existing work should be reused instead of creating duplicate tests. |

| Test execution | AI suggested running integration tests using Maven. | Accepted with correction | The initial command execution encountered terminal and directory issues, which were corrected before successful execution. |

| Integration test scope | AI initially described ClaimDomainIntegrationTest as an integration test. | Qualified | The test verifies domain-level interactions between Claim and ClaimStatus. It does not cover the complete UI-to-backend integration flow. |



\## 3. Test Results



| Test Area | Tests Passed |

|---|---:|

| Frontend component and store tests | 12 |

| Backend tests | 14 |

| Claim domain integration tests | 4 |

| \*\*Total\*\* | \*\*30\*\* |



All reported tests passed with zero failures and zero errors.



\## 4. Issues Observed During Assessment



\- Claim submission encountered a connection reset when sending a POST request to the BFF endpoint.

\- WebSocket connection attempts repeatedly failed during application testing.

\- The root cause of the connection issue was not confirmed and requires further investigation.

\- The assessment brief describes an Angular frontend, whereas the supplied frontend project uses Next.js and React.



\## 5. Limitations and Decisions



Due to the assessment time constraint, testing was prioritised around frontend behaviour, claim state management and backend claim business rules.



The current ClaimDomainIntegrationTest does not replace a full integration test covering the UI, BFF, Claims Service and database.



Further testing would focus on:

\- End-to-end claim submission.

\- API integration between the frontend, BFF and Claims Service.

\- Authentication and role-based access.

\- Kafka event publishing and real-time updates.

\- Regression testing across the main user journeys.



\## 6. Reflection



AI helped accelerate test development and identify useful test scenarios. However, suggestions were reviewed before implementation.



Duplicate work, test scope and command execution issues were challenged and corrected. Final test coverage and implementation decisions remain subject to manual review and verification.

