package kotakbaz.rain.render.state;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

public class ScissorStack {
    public ScissorRect current;
    private final Deque<ScissorRect> stack = new ArrayDeque();

    public void push(ScissorRect var1) {
        ScissorRect var2 = var1;
        if (this.current != null) {
            var2 =
                    (ScissorRect)
                            Objects.requireNonNullElse(
                                    var1.intersection(this.current),
                                    new ScissorRect(0.0F, 0.0F, 0.0F, 0.0F));
        }

        this.stack.addLast(var2);
        this.current = var2;
    }

    public void pop() {
        if (this.stack.isEmpty()) {
            throw new IllegalStateException("Scissor stack underflow");
        }

        this.stack.removeLast();
        this.current = (ScissorRect) this.stack.peekLast();
    }
}
