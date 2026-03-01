package com.dev.vibely.screens.faqs

object FaqRepository {

    fun getFaqs(): List<FaqItem> {

        return listOf(

            FaqItem(
                question = "I didn’t receive the verification email",
                answer = "Check your spam folder. If not found, tap resend verification code."
            ),

            FaqItem(
                question = "How do I change my email address?",
                answer = "Go to Profile → Settings → Account → Change Email."
            ),

            FaqItem(
                question = "Why can't I send messages?",
                answer = "Check your internet connection and ensure your account is verified."
            ),

            FaqItem(
                question = "How do I reset my password?",
                answer = "Use the Forgot Password option on login screen."
            ),

            FaqItem(
                question = "Is my data secure?",
                answer = "Yes. Vibely uses end-to-end encryption for messages."
            )
        )
    }
}