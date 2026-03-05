package com.dev.vibely.screens.legal

object LegalContentProvider {

    fun getTitle(type: String): String? {
        return when (type) {
            LegalType.TERMS.name -> "Terms & Conditions"
            LegalType.PRIVACY.name -> "Privacy Policy"
            LegalType.PAYMENT_POLICY.name -> "Payment Policy"
            LegalType.SUBSCRIPTION_TERMS.name -> "Subscription Terms"
            else -> {null}
        }
    }

    fun getSections(type: String?): List<LegalSection>? {

        return when (type) {

            LegalType.TERMS.name -> listOf(
                LegalSection(
                    "1. Acceptance of Terms",
                    "By accessing Vibely you agree to comply with these terms."
                ),
                LegalSection(
                    "2. User Responsibilities",
                    "Users must not misuse the platform or attempt unauthorized access."
                ),
                LegalSection(
                    "3. Account Security",
                    "You are responsible for protecting your account credentials."
                ),
                LegalSection(
                    "4. Termination",
                    "Accounts violating our policies may be suspended."
                )
            )

            LegalType.PRIVACY.name -> listOf(
                LegalSection(
                    "1. Data Collection",
                    "We collect minimal personal data required to provide services."
                ),
                LegalSection(
                    "2. Data Security",
                    "Your data is stored securely using modern encryption standards."
                ),
                LegalSection(
                    "3. Third-Party Services",
                    "Some features rely on secure third-party services."
                )
            )

            LegalType.PAYMENT_POLICY.name -> listOf(
                LegalSection(
                    "1. Payment Methods",
                    "We accept major credit cards and supported payment providers."
                ),
                LegalSection(
                    "2. Refund Policy",
                    "Refund requests are reviewed based on our policy guidelines."
                ),
                LegalSection(
                    "3. Billing Issues",
                    "Contact support for any payment related issues."
                )
            )

            LegalType.SUBSCRIPTION_TERMS.name -> listOf(
                LegalSection(
                    "1. Subscription Plans",
                    "Vibely offers monthly and yearly plans."
                ),
                LegalSection(
                    "2. Billing Cycle",
                    "Subscriptions renew automatically until cancelled."
                ),
                LegalSection(
                    "3. Cancellation",
                    "You can cancel your subscription anytime in settings."
                )
            )

            else -> {null}
        }
    }
}