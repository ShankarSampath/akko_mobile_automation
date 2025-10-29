package test

enum class ExpectedOutcome { SUCCESS, FAIL_VALIDATION, FAIL_AUTH }
data class CredCase(val name: String, val phone: String, val pass: String, val outcome: ExpectedOutcome)
