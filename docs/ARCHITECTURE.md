# Architecture

NewsVisualLab uses a small layered architecture:

- `domain/`: immutable feed models and UI states.
- `data/`: `NewsDataSource`, `NewsRepository`, and deterministic fixture data source.
- `presentation/`: feed route and scenario/view-model state.
- `ui/`: theme, reusable components, and feed screen.
- `src/test/`: fixture tests and Paparazzi component/screen snapshots.

The UI consumes `NewsRepository`, while tests use fixed fixture implementations.
No test-only rendering component is used for screenshots. Paparazzi renders the
same composables invoked by `NewsFeedScreen` and `MainActivity`.

Editorial illustrations are local Canvas drawing. No network, clock, random
value, remote image, or production API participates in snapshot execution.
