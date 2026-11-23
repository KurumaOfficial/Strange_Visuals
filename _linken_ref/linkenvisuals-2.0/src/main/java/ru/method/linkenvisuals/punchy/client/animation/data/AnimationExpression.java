package ru.method.linkenvisuals.punchy.client.animation.data;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AnimationExpression {
  private final AnimationExpression.Node root;

  private AnimationExpression(AnimationExpression.Node root) {
    this.root = root;
  }

  public static AnimationExpression compile(String source) {
    if (source == null) {
      return null;
    } else {
      String trimmed = source.trim();
      if (trimmed.isEmpty()) {
        return null;
      } else {
        try {
          AnimationExpression.Parser parser = new AnimationExpression.Parser(trimmed);
          AnimationExpression.Node node = parser.parse();
          return node == null ? null : new AnimationExpression(node);
        } catch (Exception var4) {
          return null;
        }
      }
    }
  }

  public double evaluate(double animTimeSeconds) {
    return this.root.eval(animTimeSeconds);
  }

  public static AnimationExpression negated(AnimationExpression base) {
    return base == null ? null : new AnimationExpression(animTimeSeconds -> -base.evaluate(animTimeSeconds));
  }

  private record BinaryNode(char op, AnimationExpression.Node left, AnimationExpression.Node right) implements AnimationExpression.Node {
    @Override
    public double eval(double animTimeSeconds) {
      double a = this.left.eval(animTimeSeconds);
      double b = this.right.eval(animTimeSeconds);

      return switch (this.op) {
        case '*' -> a * b;
        case '+' -> a + b;
        default -> 0.0;
        case '-' -> a - b;
        case '/' -> b == 0.0 ? 0.0 : a / b;
      };
    }
  }

  private record ConstantNode(double value) implements AnimationExpression.Node {
    @Override
    public double eval(double animTimeSeconds) {
      return this.value;
    }
  }

  private record FunctionNode(String name, List<AnimationExpression.Node> args) implements AnimationExpression.Node {
    @Override
    public double eval(double animTimeSeconds) {
      List<Double> values = new ArrayList<>(this.args.size());

      for (AnimationExpression.Node arg : this.args) {
        values.add(arg.eval(animTimeSeconds));
      }

      String var9 = this.name;

      return switch (var9) {
        case "sin" -> values.isEmpty() ? 0.0 : Math.sin(Math.toRadians(values.get(0)));
        case "cos" -> values.isEmpty() ? 0.0 : Math.cos(Math.toRadians(values.get(0)));
        case "tan" -> values.isEmpty() ? 0.0 : Math.tan(Math.toRadians(values.get(0)));
        case "abs" -> values.isEmpty() ? 0.0 : Math.abs(values.get(0));
        case "sqrt" -> values.isEmpty() ? 0.0 : Math.sqrt(Math.max(0.0, values.get(0)));
        case "floor" -> values.isEmpty() ? 0.0 : Math.floor(values.get(0));
        case "ceil" -> values.isEmpty() ? 0.0 : Math.ceil(values.get(0));
        case "round" -> values.isEmpty() ? 0.0 : Math.rint(values.get(0));
        case "min" -> {
          if (values.isEmpty()) {
            yield 0.0;
          } else {
            double out = values.get(0);

            for (int i = 1; i < values.size(); i++) {
              out = Math.min(out, values.get(i));
            }

            yield out;
          }
        }
        case "max" -> {
          if (values.isEmpty()) {
            yield 0.0;
          } else {
            double out = values.get(0);

            for (int i = 1; i < values.size(); i++) {
              out = Math.max(out, values.get(i));
            }

            yield out;
          }
        }
        case "clamp" -> values.size() < 3 ? (values.isEmpty() ? 0.0 : values.get(0)) : Math.max(values.get(1), Math.min(values.get(2), values.get(0)));
        default -> 0.0;
      };
    }
  }

  private interface Node {
    double eval(double var1);
  }

  private static final class Parser {
    private final String src;
    private int pos;

    private Parser(String src) {
      this.src = src;
    }

    private AnimationExpression.Node parse() {
      AnimationExpression.Node n = this.parseExpression();
      this.skipWs();
      return this.pos == this.src.length() ? n : null;
    }

    private AnimationExpression.Node parseExpression() {
      AnimationExpression.Node left = this.parseTerm();

      while (true) {
        this.skipWs();
        if (this.match('+')) {
          left = new AnimationExpression.BinaryNode('+', left, this.parseTerm());
        } else {
          if (!this.match('-')) {
            return left;
          }

          left = new AnimationExpression.BinaryNode('-', left, this.parseTerm());
        }
      }
    }

    private AnimationExpression.Node parseTerm() {
      AnimationExpression.Node left = this.parseUnary();

      while (true) {
        this.skipWs();
        if (this.match('*')) {
          left = new AnimationExpression.BinaryNode('*', left, this.parseUnary());
        } else {
          if (!this.match('/')) {
            return left;
          }

          left = new AnimationExpression.BinaryNode('/', left, this.parseUnary());
        }
      }
    }

    private AnimationExpression.Node parseUnary() {
      this.skipWs();
      if (this.match('+')) {
        return new AnimationExpression.UnaryNode('+', this.parseUnary());
      } else {
        return (AnimationExpression.Node)(this.match('-') ? new AnimationExpression.UnaryNode('-', this.parseUnary()) : this.parsePrimary());
      }
    }

    private AnimationExpression.Node parsePrimary() {
      this.skipWs();
      if (this.match('(')) {
        AnimationExpression.Node inner = this.parseExpression();
        this.expect(')');
        return (AnimationExpression.Node)(inner == null ? new AnimationExpression.ConstantNode(0.0) : inner);
      } else if (this.peekNumberStart()) {
        return new AnimationExpression.ConstantNode(this.parseNumber());
      } else {
        String id = this.parseIdentifier();
        if (id != null && !id.isEmpty()) {
          String normalized = this.normalizeIdentifier(id);
          this.skipWs();
          if (this.match('(')) {
            List<AnimationExpression.Node> args = new ArrayList<>();
            this.skipWs();
            if (!this.peek(')')) {
              while (true) {
                args.add(this.parseExpression());
                this.skipWs();
                if (this.match(',')) {
                  continue;
                }
              }
            }

            this.expect(')');
            return new AnimationExpression.FunctionNode(normalized, args);
          } else if ("query.anim_time".equals(normalized) || "query.animtime".equals(normalized)) {
            return AnimationExpression.VariableNode.ANIM_TIME;
          } else if ("pi".equals(normalized) || "math.pi".equals(normalized)) {
            return new AnimationExpression.ConstantNode(3.141592653589793);
          } else {
            return !"e".equals(normalized) && !"math.e".equals(normalized)
              ? new AnimationExpression.ConstantNode(0.0)
              : new AnimationExpression.ConstantNode(2.718281828459045);
          }
        } else {
          return new AnimationExpression.ConstantNode(0.0);
        }
      }
    }

    private String normalizeIdentifier(String id) {
      String out = id.trim().toLowerCase(Locale.ROOT);
      if (out.startsWith("math.")) {
        String fn = out.substring("math.".length());
        if (!fn.isBlank()) {
          return fn;
        }
      }

      return out;
    }

    private boolean peekNumberStart() {
      if (this.pos >= this.src.length()) {
        return false;
      } else {
        char c = this.src.charAt(this.pos);
        return Character.isDigit(c) || c == '.';
      }
    }

    private double parseNumber() {
      int start = this.pos;

      while (this.pos < this.src.length()) {
        char c = this.src.charAt(this.pos);
        if (!Character.isDigit(c) && c != '.') {
          if (c != 'e' && c != 'E' || this.pos + 1 >= this.src.length()) {
            break;
          }

          this.pos++;
          if (this.src.charAt(this.pos) == '+' || this.src.charAt(this.pos) == '-') {
            this.pos++;
          }
        } else {
          this.pos++;
        }
      }

      try {
        return Double.parseDouble(this.src.substring(start, this.pos));
      } catch (Exception var3) {
        return 0.0;
      }
    }

    private String parseIdentifier() {
      this.skipWs();
      if (this.pos >= this.src.length()) {
        return null;
      } else {
        int start = this.pos;
        char first = this.src.charAt(this.pos);
        if (!Character.isLetter(first) && first != '_') {
          return null;
        } else {
          this.pos++;

          while (this.pos < this.src.length()) {
            char c = this.src.charAt(this.pos);
            if (!Character.isLetterOrDigit(c) && c != '_' && c != '.') {
              break;
            }

            this.pos++;
          }

          return this.src.substring(start, this.pos);
        }
      }
    }

    private void skipWs() {
      while (this.pos < this.src.length() && Character.isWhitespace(this.src.charAt(this.pos))) {
        this.pos++;
      }
    }

    private boolean match(char c) {
      if (this.peek(c)) {
        this.pos++;
        return true;
      } else {
        return false;
      }
    }

    private boolean peek(char c) {
      this.skipWs();
      return this.pos < this.src.length() && this.src.charAt(this.pos) == c;
    }

    private void expect(char c) {
      this.skipWs();
      if (this.pos < this.src.length() && this.src.charAt(this.pos) == c) {
        this.pos++;
      }
    }
  }

  private record UnaryNode(char op, AnimationExpression.Node operand) implements AnimationExpression.Node {
    @Override
    public double eval(double animTimeSeconds) {
      double v = this.operand.eval(animTimeSeconds);
      return this.op == '-' ? -v : v;
    }
  }

  private static enum VariableNode implements AnimationExpression.Node {
    ANIM_TIME;

    private VariableNode() {
    }

    @Override
    public double eval(double animTimeSeconds) {
      return animTimeSeconds;
    }
  }
}
