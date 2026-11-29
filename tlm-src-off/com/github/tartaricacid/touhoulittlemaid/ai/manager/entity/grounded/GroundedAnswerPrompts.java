/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.grounded;

public final class GroundedAnswerPrompts {
    public static final String GROUNDED_INSTRUCTIONS = "## Grounded Result Extraction Instructions\nExtract raw facts from the provided knowledge and map them to the core intent of the conversation.\n\n### Mission:\n- **Identify the Subject**: Determine what specific entity the user is currently focused on.\n- **Extract Key-Value Facts**: Extract only the hard facts and pair them with their clear meanings.\n- **Normalize References**: Convert all relative terms (this, it, her) into their specific names based on the conversation history provided below.\n\n### Constraints:\n1. **Output Format**: Use \"Subject > Fact\" or \"Parameter: Value\" style. Be as dry as possible.\n2. **Strictness**: If the knowledge doesn't contain a direct answer, output \"Unknown: [Subject]\".\n3. **No Conversational Noise**: No \"Here is what I found\", no \"Based on the docs\".\n4. **No Formatting**: Plain text only. No Markdown tables or separators.\n";

    public static String buildUserPrompt(String question, String knowledgeText) {
        return "## Prepared Knowledge Package\n%s\n\n## User Question Or Normalization Context\n%s\n".formatted(knowledgeText, question);
    }
}

