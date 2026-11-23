package kotakbaz.rain.render.shader;

public class ShaderException extends RuntimeException {
    protected final String[] solutions;
    protected final String details;
    protected final String[] reasons;
    protected final String description;

    public String getDetails() {
        return this.details;
    }

    public String[] getSolutions() {
        return this.solutions;
    }

    public String getDescription() {
        return this.description;
    }

    public ShaderException(String var1, String var2, String[] var3, String[] var4) {
        this.description = var1;
        this.details = var2;
        this.reasons = var3;
        this.solutions = var4;
    }

    public String[] getReasons() {
        return this.reasons;
    }
}
