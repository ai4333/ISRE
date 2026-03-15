package rules;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KnowledgeBase implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<Rule> rules = new ArrayList<Rule>();

    public KnowledgeBase() {
        rules.add(new Rule(
            "R1",
            "If accuracy < 50 and attempts >= 3 then revise topic",
            3,
            50.0,
            "Revise {topic} fundamentals and retry easy problems."
        ));
        rules.add(new Rule(
            "R2",
            "If accuracy < 70 and attempts >= 2 then guided practice",
            2,
            70.0,
            "Practice intermediate {topic} questions with step-by-step solutions."
        ));
        rules.add(new Rule(
            "R3",
            "If accuracy < 85 and attempts >= 1 then reinforce",
            1,
            85.0,
            "Do one focused revision session for {topic} and take a short quiz again."
        ));
    }

    public List<Rule> getRules() {
        return Collections.unmodifiableList(rules);
    }
}
