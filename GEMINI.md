# Gemini Project Context: AlphaReviewer

This project is a web-based utility for generating, sanitizing, and packaging code diffs from GitHub and GitLab repositories. It uses a stateful workflow orchestration engine (LangGraph) to manage the processing pipeline.

## Project Overview
- **Purpose**: Automates the extraction of changed files from a GitHub/GitLab repository, scrubs sensitive data (IPs, secrets), and provides a downloadable ZIP archive.
- **Backend**: FastAPI (Python 3.11+) with LangGraph for state management.
- **Frontend**: React (Vite + TypeScript) with a modern, responsive UI.
- **Workflow Engine**: LangGraph handles sequential processing nodes:
    - `DiffGenie`: Generates the diff via GitHub/GitLab API.
    - `CodeHarvester`: Downloads changed source files.
    - `ScaleSentinel`: Validates file size limits (default 10MB).
    - `PrivacyPurifier`: Sanitizes sensitive patterns (IPs, passwords, API keys).
    - `VaultPacker`: Bundles results into a compressed ZIP.

## Architecture
- **Stateless API**: FastAPI manages asynchronous jobs and provides endpoints for status polling and file downloads.
- **Stateful Workflow**: LangGraph maintains a `WorkflowState` across multiple processing steps.
- **Security**: Designed for OpenShift with non-root Docker execution and regex-based data redaction.

## Building and Running

### Prerequisites
- Node.js (v18+) & npm
- Python 3.11+
- GitHub Personal Access Token (PAT)
- GitLab Personal Access Token (PAT)

### Backend
1.  Navigate to `backend/`.
2.  Install dependencies: `pip install -r requirements.txt`.
3.  Set environment variable in `.env` file (see `.env.example`).
4.  Start server: `uvicorn main:app --reload`.

### Frontend
1.  Navigate to `frontend/`.
2.  Install dependencies: `npm install`.
3.  Start dev server: `npm run dev`.

### Testing
- TODO: Implement unit tests for `PrivacyPurifier` nodes and API integration tests.

## Development Conventions
- **Naming**: Nodes in LangGraph follow "Trendy" naming conventions (e.g., `DiffGenie`, `ScaleSentinel`).
- **State Management**: The `WorkflowState` (TypedDict) is the single source of truth for the processing lifecycle.
- **Security**: Always ensure `PrivacyPurifier` regex patterns are updated to reflect internal security policies.
- **Deployment**: The `backend/Dockerfile` is optimized for OpenShift (UID 1001).

## Release History

### Release 4 (Current)
- **GitHub & GitLab Support**: Unified orchestration across both major git providers, including self-hosted GitLab instances.
- **Graceful LLM Failover**: If `CortexCognition` fails (e.g., token limits, API errors), the workflow continues to `VaultPacker`. The UI shows a warning, and the user can download the ZIP to run the prompt manually.
- **Enhanced Logging**: Every node now provides real-time, high-signal console logs. `CortexCognition` includes a verbose mode for prompt/response auditing.
- **Brain Interaction Logs**: All LLM conversations are captured in `brain_interaction_log.txt` within the final ZIP.
- **Interactive About Page**: A new view in the frontend describing the mission of each node in the pipeline.
- **User Instructions Field**: New optional field for providing specific context (overriding defaults like Java 1.8 or COTS product type).
- **Mandatory Output Enforcement**: Strict prompt mandates to ensure the AI always generates the iterative `previous_review_context.txt` file.

### Release 3
- **Multi-SHA Support**: `DiffGenie` and `CodeHarvester` support comma-separated commit SHAs, sorted chronologically.
- **Modular Architecture**: Backend nodes refactored into a class-based package structure.
- **LLM Integration**: Initial integration with Groq for automated code reviews.
